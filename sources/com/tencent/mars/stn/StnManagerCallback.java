package com.tencent.mars.stn;

import bv4.n0;
import co4.q;
import com.tencent.mars.comm.WakerLock;
import com.tencent.mars.mm.MMLogic;
import com.tencent.mars.stn.StnLogic;
import com.tencent.mars.stn.StnManager;
import com.tencent.mm.feature.performance.o3;
import com.tencent.mm.feature.performance.r4;
import com.tencent.mm.network.g1;
import com.tencent.mm.network.r2;
import com.tencent.mm.network.u2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.concurrent.atomic.AtomicInteger;
import lf3.h;
import nu0.b;
import rd5.t0;
import rj.u;
import ti1.q0;
import tq4.vh;

/* loaded from: classes11.dex */
public class StnManagerCallback implements StnManager.CallBack {
    private static int NEWSYNCCHECK_CMDID_REQ = 205;
    private static int NEWSYNCCHECK_CMDID_RESP = 1000000205;
    private static final String TAG = "StnManagerCallback";
    private static WakerLock wLock;
    private byte[] cacheKeyBuf;
    private byte[] cacheMd5Buf;
    private final long mWakelockTimeMs = g1.M();

    private String exception2String(Exception exc) {
        StringWriter stringWriter = new StringWriter();
        exc.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    @Override // com.tencent.mars.stn.StnManager.CallBack
    public int buf2Resp(int i16, Object obj, String str, byte[] bArr, int[] iArr, int[] iArr2, int i17, int[] iArr3) {
        if (u2.h() == null) {
            m2.e(TAG, "mars2 buf2Resp NetTaskAdapter is empty.", null);
            return -1;
        }
        int i18 = iArr[0];
        int i19 = iArr3[0];
        try {
            return u2.h().a(i16, obj, bArr, iArr, iArr2, i17, iArr3);
        } catch (Exception e16) {
            m2.e(TAG, exception2String(e16), null);
            return -1;
        }
    }

    @Override // com.tencent.mars.stn.StnManager.CallBack
    public int getLongLinkIdentifyCheckBuffer(String str, ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2, int[] iArr) {
        iArr[0] = NEWSYNCCHECK_CMDID_REQ;
        iArr[1] = NEWSYNCCHECK_CMDID_RESP;
        return (getSyncCheckInfo(byteArrayOutputStream, byteArrayOutputStream2) == 0 || byteArrayOutputStream.size() == 0 || byteArrayOutputStream2.size() == 0) ? StnLogic.ECHECK_NEXT : StnLogic.ECHECK_NOW;
    }

    public int getSyncCheckInfo(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) throws IOException {
        if (u2.c() == null) {
            return 0;
        }
        try {
            byte[] bArrP = u2.c().P();
            if (bArrP != null) {
                byteArrayOutputStream.write(bArrP);
                this.cacheKeyBuf = bArrP;
            }
            byte[] bArr = u2.c().f67871x;
            if (bArr != null) {
                byteArrayOutputStream2.write(bArr);
                this.cacheMd5Buf = bArr;
            }
            return u2.c().f67861n.f67779n;
        } catch (Exception e16) {
            m2.e(TAG, exception2String(e16), null);
            byte[] bArr2 = this.cacheKeyBuf;
            if (bArr2 != null && this.cacheMd5Buf != null) {
                try {
                    byteArrayOutputStream.write(bArr2);
                    byteArrayOutputStream2.write(this.cacheMd5Buf);
                } catch (IOException unused) {
                }
            }
            return 0;
        }
    }

    @Override // com.tencent.mars.stn.StnManager.CallBack
    public boolean makesureAuthed(String str, String str2) {
        if (u2.c() == null) {
            return false;
        }
        try {
            return u2.c().R(str);
        } catch (Exception e16) {
            m2.e(TAG, exception2String(e16), null);
            return false;
        }
    }

    @Override // com.tencent.mars.stn.StnManager.CallBack
    public void networkAnalysisCallBack(int i16, int i17, boolean z16, String str) {
        m2.j(TAG, "networkAnalysisCallBack: status:%d, stage:%d, isDetectEnd:%b, kvInfo:%s", Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(z16), str);
        try {
            u2.c().f67872y.networkAnalysisCallBack(i16, i17, z16, str);
        } catch (Exception e16) {
            m2.n(TAG, e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mars.stn.StnManager.CallBack
    public boolean onLongLinkIdentifyResponse(String str, byte[] bArr, byte[] bArr2) throws IOException {
        if (bArr == null || bArr2 == null) {
            return true;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(bArr);
            byteArrayOutputStream.write(bArr2);
        } catch (IOException unused) {
        }
        onPush(str, NEWSYNCCHECK_CMDID_RESP, 0, byteArrayOutputStream.toByteArray(), new byte[0]);
        saveSyncCheckInfo(byteArrayOutputStream.toByteArray());
        return true;
    }

    @Override // com.tencent.mars.stn.StnManager.CallBack
    public void onLongLinkNetworkError(ErrCmdType errCmdType, int i16, String str, int i17) {
    }

    @Override // com.tencent.mars.stn.StnManager.CallBack
    public void onLongLinkStatusChange(int i16) {
    }

    @Override // com.tencent.mars.stn.StnManager.CallBack
    public String[] onNewDns(String str, boolean z16) {
        return new String[0];
    }

    @Override // com.tencent.mars.stn.StnManager.CallBack
    public void onPush(String str, final int i16, int i17, final byte[] bArr, byte[] bArr2) {
        if (u2.f() == null) {
            return;
        }
        try {
            if (wLock == null) {
                wLock = new WakerLock(u2.d(), TAG);
            }
            wLock.lock(this.mWakelockTimeMs, "StnLogic.onNotify");
            u2.e().post(new Runnable() { // from class: com.tencent.mars.stn.StnManagerCallback.1
                @Override // java.lang.Runnable
                public void run() {
                    u2.f().a(i16, bArr);
                }
            });
        } catch (Exception e16) {
            m2.e(TAG, exception2String(e16), null);
        }
    }

    @Override // com.tencent.mars.stn.StnManager.CallBack
    public void onShortLinkNetworkError(ErrCmdType errCmdType, int i16, String str, String str2, int i17) {
    }

    @Override // com.tencent.mars.stn.StnManager.CallBack
    public int onTaskEnd(final int i16, final Object obj, final int i17, final int i18, final StnLogic.CgiProfile cgiProfile) {
        int iD = 0;
        if (u2.h() == null) {
            return 0;
        }
        long j16 = cgiProfile.startConnectTime;
        try {
            iD = u2.h().d(i16);
            u2.e().post(new Runnable() { // from class: com.tencent.mars.stn.StnManagerCallback.2
                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:102:0x01f8 A[Catch: Exception -> 0x022a, TRY_LEAVE, TryCatch #2 {Exception -> 0x022a, blocks: (B:100:0x01e4, B:102:0x01f8), top: B:119:0x01e4 }] */
                /* JADX WARN: Removed duplicated region for block: B:106:0x0213 A[Catch: Exception -> 0x0228, TRY_LEAVE, TryCatch #9 {Exception -> 0x0228, blocks: (B:105:0x020f, B:106:0x0213), top: B:128:0x01f6 }] */
                /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
                /* JADX WARN: Removed duplicated region for block: B:88:0x0195  */
                /* JADX WARN: Removed duplicated region for block: B:91:0x01ca  */
                /* JADX WARN: Type inference failed for: r2v0, types: [com.tencent.mm.network.n2, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r2v1 */
                /* JADX WARN: Type inference failed for: r2v2, types: [int] */
                /* JADX WARN: Type inference failed for: r2v5 */
                /* JADX WARN: Type inference failed for: r2v6 */
                /* JADX WARN: Type inference failed for: r2v7 */
                /* JADX WARN: Type inference failed for: r2v8 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void run() {
                    /*
                        Method dump skipped, instructions count: 622
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tencent.mars.stn.StnManagerCallback.AnonymousClass2.run():void");
                }
            });
            return iD;
        } catch (Exception e16) {
            m2.e(TAG, exception2String(e16), null);
            return iD;
        }
    }

    @Override // com.tencent.mars.stn.StnManager.CallBack
    public void reportConnectStatus(int i16, int i17) {
        try {
            ((q0) ((q) n0.c(q.class))).getClass();
            ((r4) ((h) n0.c(h.class))).getClass();
            if (a3.s()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                ((t0) t0.f344539d).h(new o3(i17, jCurrentTimeMillis), "MicroMsg.proc.FeatureService#disPatchMarsStatus");
            }
            u2.i().c(i16);
            b.f314682b.f314717d = i16;
            if (i17 == 2) {
                ((t0) t0.f344539d).j(new Runnable() { // from class: com.tencent.mars.stn.StnManagerCallback.3
                    @Override // java.lang.Runnable
                    public void run() {
                        AtomicInteger atomicInteger = r2.f67993a;
                        ((r2) r2.f67994b.getValue()).a("longlink connect fail");
                    }
                }, 500L);
            }
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e(TAG, "reportConnectInfo :%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mars.stn.StnManager.CallBack
    public void reportTaskProfile(String str) {
    }

    @Override // com.tencent.mars.stn.StnManager.CallBack
    public boolean req2Buf(int i16, Object obj, String str, ByteArrayOutputStream byteArrayOutputStream, int[] iArr, int i17, String str2, int i18) {
        if (u2.h() == null) {
            m2.e(TAG, "mars2 req2Buf NetTaskAdapter is empty.", null);
            return false;
        }
        int i19 = iArr[0];
        int i26 = iArr[1];
        try {
            return u2.h().h(i16, obj, byteArrayOutputStream, iArr, i17, str2, i18);
        } catch (Exception e16) {
            m2.e(TAG, exception2String(e16), null);
            return false;
        }
    }

    @Override // com.tencent.mars.stn.StnManager.CallBack
    public String[] requestNetCheckShortLinkHosts() {
        return new String[0];
    }

    @Override // com.tencent.mars.stn.StnManager.CallBack
    public void requestSync() {
        if (u2.f() == null) {
            return;
        }
        try {
            u2.e().post(new Runnable() { // from class: com.tencent.mars.stn.StnManagerCallback.4
                @Override // java.lang.Runnable
                public void run() {
                    u2.f().a(24, u.d(7));
                }
            });
        } catch (Exception e16) {
            m2.e(TAG, exception2String(e16), null);
        }
    }

    public void saveSyncCheckInfo(byte[] bArr) {
        u2.c().getClass();
        if (bArr == null || bArr.length == 0) {
            m2.s("MicroMsg.MMAutoAuth", "synccheck response is empty", null);
            return;
        }
        vh vhVar = new vh();
        try {
            vhVar.fromProtoBuf(bArr);
            byte[] bArr2 = vhVar.f366688f;
            if (bArr2 != null) {
                byte[] bArr3 = vhVar.f366689g;
                boolean z16 = false;
                if (bArr2[0] == 0 && bArr2[10] == 0 && bArr2[20] == 0 && bArr2[30] == 0) {
                    z16 = true;
                }
                m2.j("MicroMsg.MMAutoAuth", "networkid " + bArr2.length, null);
                if (bArr3 != null) {
                    m2.j("MicroMsg.MMAutoAuth", "ctx " + bArr3.length, null);
                } else {
                    m2.j("MicroMsg.MMAutoAuth", "ctx is null", null);
                }
                MMLogic.setNetworkId("synccheck", z16 ? "empty" : new String(bArr2), new String(bArr3), vhVar.f366687e);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.MMAutoAuth", "newsync parse failed " + e16.getLocalizedMessage(), null);
        }
    }

    @Override // com.tencent.mars.stn.StnManager.CallBack
    public void trafficData(int i16, int i17) {
    }
}
