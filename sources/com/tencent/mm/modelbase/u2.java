package com.tencent.mm.modelbase;

import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.protocal.MMProtocalJni;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import tq4.bg;
import tq4.bi;
import tq4.dg;
import tq4.hg;
import tq4.mg;
import tq4.og;
import tq4.qh;
import tq4.vf;

/* loaded from: classes11.dex */
public class u2 extends vf {

    /* renamed from: o */
    public static co4.s f66714o;

    /* renamed from: g */
    public final og f66717g;

    /* renamed from: h */
    public final int f66718h;

    /* renamed from: i */
    public byte[] f66719i;

    /* renamed from: n */
    public int f66721n = 0;

    /* renamed from: e */
    public int f66715e = 0;

    /* renamed from: m */
    public int f66720m = 0;

    /* renamed from: f */
    public byte[] f66716f = null;

    public u2(og ogVar, int i16) {
        this.f66717g = ogVar;
        this.f66718h = i16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public static boolean c(byte[] bArr, int i16, byte[] bArr2, byte[] bArr3, og ogVar, ByteArrayOutputStream byteArrayOutputStream, boolean z16) throws IOException {
        int i17;
        String str;
        if (x8.M0(bArr)) {
            Object[] objArr = new Object[1];
            objArr[0] = Integer.valueOf(bArr == null ? -1 : bArr.length);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemoteReq", "reqToBufNoRSA session is null :%d", objArr);
            return false;
        }
        PByteArray pByteArray = new PByteArray();
        try {
            mg mgVar = (mg) ogVar;
            byte[] protoBuf = mgVar.toProtoBuf();
            if (protoBuf == null) {
                return false;
            }
            if (mgVar.isRawData()) {
                byteArrayOutputStream.write(protoBuf);
                return true;
            }
            bi biVarD = bi.d();
            str = "MicroMsg.RemoteReq";
            try {
                if (!MMProtocalJni.pack(protoBuf, pByteArray, bArr, i16, bArr2, ogVar.getDeviceID(), ogVar.getUin(), mgVar.getFuncId(), biVarD.f366586c, biVarD.f366584a.getBytes(), biVarD.f366585b.getBytes(), (x8.M0(bArr3) || x8.M0(protoBuf)) ? 0 : MMProtocalJni.genSignature(ogVar.getUin(), bArr3, protoBuf), z16 ? 7 : 6, mgVar.getRouteInfo(), 0, 0, 0, 0)) {
                    return false;
                }
                int length = pByteArray.value.length;
                byteArrayOutputStream.write(pByteArray.value);
                return true;
            } catch (Exception e16) {
                e = e16;
                i17 = 0;
                String str2 = str;
                com.tencent.mm.sdk.platformtools.m2.e(str2, "protobuf build exception, check now! :" + e.getMessage(), null);
                com.tencent.mm.sdk.platformtools.m2.n(str2, e, "", new Object[i17]);
                return i17;
            }
        } catch (Exception e17) {
            e = e17;
            i17 = 0;
            str = "MicroMsg.RemoteReq";
        }
    }

    public static byte[][] e(long j16, com.tencent.mm.protobuf.f fVar, com.tencent.mm.protobuf.f fVar2) {
        byte[] byteArray;
        byte[] byteArray2;
        if (j16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RemoteReq", "summerauth toRsaAesByteArray autoauth uin is invalid!", null);
        }
        try {
            byteArray = fVar.toByteArray();
        } catch (IOException e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemoteReq", "summerauth toRsaAesByteArray reqToBuf rsaReqData toProtoBuf exception:%s", c4.c(e16));
            byteArray = null;
        }
        if (x8.M0(byteArray)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemoteReq", "summerauth toRsaAesByteArray reqToBuf rsaReqDataBuf is null and ret false", null);
            return null;
        }
        try {
            byteArray2 = fVar2.toByteArray();
        } catch (IOException e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemoteReq", "summerauth toRsaAesByteArray reqToBuf aesReqData toProtoBuf exception:%s", c4.c(e17));
            byteArray2 = null;
        }
        if (!x8.M0(byteArray2)) {
            return new byte[][]{byteArray, byteArray2};
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemoteReq", "summerauth toRsaAesByteArray reqToBuf aesReqDataBuf is null and ret false", null);
        return null;
    }

    @Override // tq4.wf
    public void C2(int i16) {
        if (i16 == 1 || i16 == 2) {
            this.f66715e = i16;
        } else {
            this.f66715e = 0;
        }
    }

    @Override // tq4.wf
    public void Dg(boolean z16) {
        this.f66717g.setUseAxsession(z16);
    }

    @Override // tq4.wf
    public boolean H2() {
        return this.f66717g.useECDH();
    }

    @Override // tq4.wf
    public void Z7(byte[] bArr) {
        this.f66717g.setPassKey(bArr);
    }

    @Override // tq4.wf
    public void a(int i16) {
        this.f66717g.setUin(i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(int r3) {
        /*
            r2 = this;
            boolean r0 = rl3.a.f346852a
            if (r0 == 0) goto L18
            r0 = 996(0x3e4, float:1.396E-42)
            int r1 = r2.f66718h
            if (r1 == r0) goto L12
            r0 = 997(0x3e5, float:1.397E-42)
            if (r1 == r0) goto L12
            switch(r1) {
                case 986: goto L12;
                case 987: goto L12;
                case 988: goto L12;
                case 989: goto L12;
                default: goto L11;
            }
        L11:
            goto L15
        L12:
            r0 = 0
            r2.f66721n = r0
        L15:
            r2.f66721n = r3
            goto L1a
        L18:
            r2.f66721n = r3
        L1a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelbase.u2.d(int):void");
    }

    @Override // tq4.wf
    public void d6(byte[] bArr) {
        this.f66716f = bArr;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ad A[RETURN] */
    @Override // tq4.wf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] e6() {
        /*
            Method dump skipped, instructions count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelbase.u2.e6():byte[]");
    }

    @Override // tq4.wf
    public long getECDHEngine() {
        return this.f66717g.getECDHEngine();
    }

    @Override // tq4.wf
    public String getUserName() {
        og ogVar = this.f66717g;
        int i16 = this.f66718h;
        if (i16 != 126) {
            if (i16 != 252) {
                if (i16 != 763) {
                    if (i16 != 877) {
                        if (i16 == 3941) {
                            return ((dg) ogVar).f366592b;
                        }
                        if (i16 != 701) {
                            if (i16 != 702) {
                                return "";
                            }
                        }
                    }
                }
                return ((bg) ogVar).f366582c;
            }
            return ((hg) ogVar).f366603b.f409664d.f410534f;
        }
        return ((qh) ogVar).f366657a.f404158d;
    }

    @Override // tq4.wf
    public boolean isAxAuth() {
        return this.f66717g.isAxAuth();
    }

    @Override // tq4.wf
    public boolean k7() {
        return this.f66717g.useAxSession();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:378:0x00f0 A[Catch: Exception -> 0x06bb, TryCatch #16 {Exception -> 0x06bb, blocks: (B:357:0x009f, B:361:0x00b7, B:372:0x00df, B:376:0x00e9, B:378:0x00f0, B:380:0x00f5, B:397:0x013f, B:399:0x0145, B:407:0x015e, B:409:0x0164, B:438:0x027c, B:442:0x0284, B:446:0x029a, B:445:0x0297, B:441:0x0283), top: B:637:0x0079 }] */
    /* JADX WARN: Removed duplicated region for block: B:379:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x0555 A[Catch: Exception -> 0x06b3, TryCatch #9 {Exception -> 0x06b3, blocks: (B:523:0x04ee, B:525:0x04f4, B:534:0x0543, B:531:0x0508, B:533:0x053e, B:537:0x0555, B:542:0x0565, B:544:0x0582), top: B:625:0x049e }] */
    /* JADX WARN: Removed duplicated region for block: B:609:0x04a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:622:0x0107 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v23 */
    @Override // tq4.wf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean n2(int r58, byte[] r59, int r60, byte[] r61, byte[] r62, int r63, boolean r64) {
        /*
            Method dump skipped, instructions count: 1767
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelbase.u2.n2(int, byte[], int, byte[], byte[], int, boolean):boolean");
    }

    @Override // tq4.wf
    public byte[] q9() {
        return this.f66719i;
    }

    @Override // tq4.wf
    public void sa(byte[] bArr) {
        this.f66717g.setSessionKey(bArr);
    }
}
