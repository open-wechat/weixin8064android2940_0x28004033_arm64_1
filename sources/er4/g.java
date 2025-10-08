package er4;

import android.os.RemoteException;
import android.util.SparseArray;
import com.tencent.mars.mm.MMLogic;
import com.tencent.mars.stn.StnLogic;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import hr4.u;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import tq4.zf;

/* loaded from: classes11.dex */
public final class g {

    /* renamed from: b */
    public static final g f223301b = new g();

    /* renamed from: c */
    public static final e f223302c = new e(0, -1);

    /* renamed from: a */
    public final SparseArray f223303a = new SparseArray(50);

    public int a(int i16, byte[] bArr, int[] iArr, int[] iArr2, int i17) {
        synchronized (this.f223303a) {
            f fVar = (f) this.f223303a.get(i16);
            if (fVar == null) {
                return -1;
            }
            int i18 = StnLogic.RESP_FAIL_HANDLE_DEFAULT;
            try {
                byte[] bArrE6 = fVar.f223296a.getReqObj().e6();
                long eCDHEngine = fVar.f223296a.getReqObj().getECDHEngine();
                zf respObj = fVar.f223296a.getRespObj();
                boolean zYc = respObj.yc(fVar.f223296a.getType(), bArr, bArrE6, eCDHEngine);
                if (fVar.f223296a.getReqObj().k7()) {
                    u.b("MicroMsg.MarsNetTasks", "axauth cgi is axcgi", new Object[0]);
                } else {
                    u.b("MicroMsg.MarsNetTasks", "axauth cgi is not axcgi", new Object[0]);
                }
                if (zYc) {
                    int iSa = respObj.Sa();
                    iArr2[0] = 0;
                    respObj.z7();
                    if ((iSa & 2) == 0) {
                        iArr2[0] = iArr2[0] | 2;
                    }
                    if ((iSa & 4) == 0) {
                        iArr2[0] = iArr2[0] | 4;
                    }
                    if (respObj.n() != null && -13 == respObj.z7() && fVar.f223296a.getReqObj().k7()) {
                        u.d("MicroMsg.MarsNetTasks", "axsession cgi sessionkey timeout", new Object[0]);
                    }
                    if (-13 == respObj.z7()) {
                        i18 = StnLogic.RESP_FAIL_HANDLE_SESSION_TIMEOUT;
                        iArr[0] = respObj.z7();
                    } else if (-3002 == respObj.z7() || -3003 == respObj.z7() || -3006 == respObj.z7()) {
                        i18 = StnLogic.RESP_FAIL_HANDLE_TASK_END;
                        iArr[0] = respObj.z7();
                    } else if (-3001 == respObj.z7()) {
                        i18 = StnLogic.RESP_FAIL_HANDLE_SESSION_TIMEOUT;
                        iArr[0] = respObj.z7();
                    } else {
                        i18 = StnLogic.RESP_FAIL_HANDLE_NORMAL;
                    }
                    String uri = fVar.f223296a.getUri();
                    if (respObj.z7() == -3800 && fVar.f223296a.getReqObj().H2()) {
                        u.d("MicroMsg.MarsNetTasks", "ecdh decode failed 3800, " + uri, new Object[0]);
                        MMLogic.clearMMtlsForbidenHostAndPsk();
                        i18 = StnLogic.RESP_FAIL_HANDLE_ECDH_VERSON_MISMATCH;
                        iArr[0] = respObj.z7();
                    }
                } else {
                    u.d("MicroMsg.MarsNetTasks", "buf to resp failed, change server and try again", new Object[0]);
                }
            } catch (RemoteException e16) {
                boolean z16 = x8.f182599a;
                u.d("MicroMsg.MarsNetTasks", "exception:%s", c4.c(e16));
            } catch (Exception e17) {
                boolean z17 = x8.f182599a;
                u.d("MicroMsg.MarsNetTasks", "exception:%s", c4.c(e17));
            }
            return i18;
        }
    }

    public int b(int i16) {
        synchronized (this.f223303a) {
            f fVar = (f) this.f223303a.get(i16);
            if (fVar == null) {
                return 0;
            }
            try {
                return fVar.f223296a.getRespObj().z7();
            } catch (Exception e16) {
                boolean z16 = x8.f182599a;
                u.d("MicroMsg.MarsNetTasks", "exception:%s", c4.c(e16));
                return 0;
            }
        }
    }

    public final boolean c(int i16) {
        return i16 == 1000 || i16 == 502 || i16 == 930 || i16 == 503 || i16 == 654 || i16 == 755 || i16 == 931 || i16 == 733 || i16 == 784 || i16 == 722 || i16 == 627 || i16 == 12106;
    }

    public boolean d(int i16, ByteArrayOutputStream byteArrayOutputStream, int[] iArr, int i17, String str) {
        boolean zN2;
        int i18;
        byte[] bArrN;
        byte[] bArr;
        u.b("MicroMsg.MarsNetTasks", "req2Buf.", new Object[0]);
        synchronized (this.f223303a) {
            f fVar = (f) this.f223303a.get(i16);
            if (fVar == null) {
                return false;
            }
            try {
                try {
                    boolean zT = fVar.f223298c.t(str);
                    int I = fVar.f223298c.I(str);
                    if (zT) {
                        I = fVar.f223298c.J0(str);
                    }
                    if (r4.G().getBoolean("SM4GCM_SWITCH", true) && I == 14) {
                        fVar.f223296a.setSingleSession(false);
                        fVar.f223296a.getReqObj().sa(fVar.f223298c.p(2));
                    }
                    if (fVar.f223296a.isSingleSession()) {
                        i18 = 1;
                    } else {
                        fVar.f223296a.getReqObj().Z7(fVar.f223298c.p(3));
                        u.b("MicroMsg.MarsNetTasks", "summerauths isSingleSession false type:[%s]", Integer.valueOf(fVar.f223296a.getType()));
                        i18 = 2;
                    }
                    if (zT) {
                        u.b("MicroMsg.MarsNetTasks", "set axauth sessionkey " + str, new Object[0]);
                        fVar.f223296a.getReqObj().Z7(fVar.f223298c.z0(str));
                        byte[] bArrQ0 = fVar.f223298c.Q0(str);
                        bArrN = fVar.f223298c.V(str);
                        fVar.f223296a.getReqObj().Dg(true);
                        if (bArrQ0 != null) {
                            u.b("MicroMsg.MarsNetTasks", "axauth sessionkey length[%d]", Integer.valueOf(bArrQ0.length));
                        } else {
                            u.d("MicroMsg.MarsNetTasks", "axauth axsessionkey is null", new Object[0]);
                        }
                        if (bArrN != null) {
                            u.b("MicroMsg.MarsNetTasks", "axauth cookie length[%d]", Integer.valueOf(bArrN.length));
                        } else {
                            u.d("MicroMsg.MarsNetTasks", "axauth cookie is null", new Object[0]);
                        }
                        bArr = bArrQ0;
                        i18 = 2;
                    } else {
                        byte[] bArrP = fVar.f223298c.p(i18);
                        bArrN = fVar.f223298c.n();
                        bArr = bArrP;
                    }
                    byte[] bArr2 = bArrN;
                    fVar.f223296a.getReqObj().sa(bArr);
                    if (i18 == 1 && !c(fVar.f223296a.getType())) {
                        fVar.f223296a.getReqObj().Z7(null);
                    }
                    if (fVar.f223296a.getNewExtFlags() != 0) {
                        fVar.f223296a.getReqObj().C2(fVar.f223296a.getNewExtFlags());
                        fVar.f223296a.getReqObj().d6(fVar.f223296a.getTransHeader());
                    }
                    fVar.f223296a.getReqObj().a(fVar.f223298c.getUin());
                    if (i18 != 2) {
                        I = 0;
                    } else if (I != 0) {
                        u.b("MicroMsg.MarsNetTasks", "summerauths sm4gcm seesionKeyType=%d, hostAlgo=%d, encryptType=%d", Integer.valueOf(i18), Integer.valueOf(I), Integer.valueOf(I));
                    } else {
                        I = 13;
                    }
                    fVar.f223296a.setReqHost(str);
                    fVar.f223296a.setEncryptAlgo(I);
                    zN2 = fVar.f223296a.getReqObj().n2(fVar.f223296a.getType(), bArr, I, bArr2, fVar.f223298c.q(), 0, fVar.f223298c.isForeground());
                    u.b("MicroMsg.MarsNetTasks", "link: %d req2Buf somr isfg:%b  cookie: %s, type:%d, host:%s, encryptAlgo:%s, cgi:%s", Integer.valueOf(i17), Boolean.valueOf(fVar.f223298c.isForeground()), x8.G1(x8.l(fVar.f223298c.n())), Integer.valueOf(fVar.f223296a.getType()), str, Integer.valueOf(I), fVar.f223296a.getUri());
                    if (zN2) {
                        byteArrayOutputStream.write(fVar.f223296a.getReqObj().q9());
                    } else {
                        iArr[0] = 0;
                        u.d("MicroMsg.MarsNetTasks", "request to buffer using jni failed", new Object[0]);
                    }
                } catch (IOException e16) {
                    iArr[0] = 2;
                    u.d("MicroMsg.MarsNetTasks", "IOException:%s", x8.M1(e16));
                    zN2 = false;
                    u.b("MicroMsg.MarsNetTasks", "req2Buf bOk: %b", Boolean.valueOf(zN2));
                    return zN2;
                } catch (Exception e17) {
                    iArr[0] = 3;
                    u.d("MicroMsg.MarsNetTasks", "Exception:%s", x8.M1(e17));
                    zN2 = false;
                    u.b("MicroMsg.MarsNetTasks", "req2Buf bOk: %b", Boolean.valueOf(zN2));
                    return zN2;
                }
            } catch (RemoteException e18) {
                iArr[0] = 1;
                u.d("MicroMsg.MarsNetTasks", "RemoteException:%s", x8.M1(e18));
                zN2 = false;
                u.b("MicroMsg.MarsNetTasks", "req2Buf bOk: %b", Boolean.valueOf(zN2));
                return zN2;
            }
            u.b("MicroMsg.MarsNetTasks", "req2Buf bOk: %b", Boolean.valueOf(zN2));
            return zN2;
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
    }
}
