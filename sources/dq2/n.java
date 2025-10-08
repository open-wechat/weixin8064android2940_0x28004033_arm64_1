package dq2;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import com.tencent.mm.plugin.fingerprint.FingerPrintAuth;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import cq2.d1;
import cq2.l0;
import cq2.n0;
import java.util.Map;
import rd5.t0;
import rg0.j1;
import vn.v1;
import vn.w0;

/* loaded from: classes10.dex */
public class n extends a {

    /* renamed from: d */
    public bb.e f215489d;

    /* JADX WARN: Can't wrap try/catch for region: R(8:217|311|218|(9:283|219|(2:220|(1:222)(1:313))|223|285|224|287|228|232)|308|250|(1:252)(1:253)|307) */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x01c1, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x01c2, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FingerPrintUtil", "chmod wechat ta file Exception " + r0.getMessage(), null);
     */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x0232: MOVE (r2 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]), block:B:276:0x0232 */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x01b5 A[Catch: Exception -> 0x01c1, TryCatch #17 {Exception -> 0x01c1, blocks: (B:250:0x0196, B:252:0x01b5, B:253:0x01bb), top: B:308:0x0196 }] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x01bb A[Catch: Exception -> 0x01c1, TRY_LEAVE, TryCatch #17 {Exception -> 0x01c1, blocks: (B:250:0x0196, B:252:0x01b5, B:253:0x01bb), top: B:308:0x0196 }] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x01fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x01dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0237 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:314:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:318:? A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:256:0x01c2 -> B:307:0x021c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(dq2.n r17, android.content.Context r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 579
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dq2.n.b(dq2.n, android.content.Context):void");
    }

    @Override // dq2.o
    public boolean E0() {
        m2.j("MicroMsg.HuaweiBiometricPayManagerImpl", "isSupportFaceId", null);
        return false;
    }

    @Override // dq2.a, dq2.o
    public boolean H7() {
        m2.j("MicroMsg.HuaweiBiometricPayManagerImpl", "canUse: %s, %s", Boolean.valueOf(n0.d()), Boolean.valueOf(n0.f205341a));
        return q9() && n0.d() && n0.f205341a;
    }

    @Override // dq2.o
    public fq2.d L0() {
        return new d1();
    }

    @Override // dq2.o
    public void P0(Object... objArr) {
        if (objArr == null || objArr.length < 1) {
            m2.e("MicroMsg.HuaweiBiometricPayManagerImpl", "hy: param incorrect", null);
            return;
        }
        String strB = n0.b();
        if (n0.c()) {
            FingerPrintAuth.clearData(n0.a(a3.f181960a), strB, ((Integer) objArr[0]).intValue());
        } else {
            m2.e("MicroMsg.HuaweiBiometricPayManagerImpl", "device is not support FingerPrintAuth", null);
        }
        m2.j("MicroMsg.HuaweiBiometricPayManagerImpl", "clear fingerprint data id:" + strB + " clear_rsa_key_level:" + objArr[0], null);
    }

    @Override // dq2.o
    public void S4(Context context, f fVar, d dVar) {
        m2.j("MicroMsg.HuaweiBiometricPayManagerImpl", "request fingerprint authorize for pay", null);
        if (dVar == null) {
            return;
        }
        k8(context, fVar, new k(this, dVar));
    }

    @Override // dq2.o
    public boolean T4() {
        int[] iArrD;
        c();
        bb.e eVar = this.f215489d;
        boolean z16 = false;
        if (eVar == null) {
            return false;
        }
        try {
            iArrD = ((bb.h) eVar.f13959a).d(eVar.f13960b);
        } catch (RemoteException unused) {
            iArrD = new int[0];
        }
        if (iArrD == null || iArrD.length <= 0) {
            m2.e("MicroMsg.HuaweiBiometricPayManagerImpl", "ids is null", null);
        }
        try {
            this.f215489d.b();
        } catch (Exception unused2) {
        }
        this.f215489d = null;
        if (iArrD != null && iArrD.length > 0) {
            z16 = true;
        }
        ((t0) t0.f344539d).g(new j(this, z16));
        m2.j("MicroMsg.HuaweiBiometricPayManagerImpl", "isDeviceHasFingerPrint:%s", Boolean.valueOf(z16));
        return z16;
    }

    @Override // dq2.o
    public boolean T7() {
        return true;
    }

    @Override // dq2.o
    public int W7() {
        return 1;
    }

    public final bb.e c() {
        bb.j jVarA = bb.e.a();
        bb.e eVar = null;
        if (jVarA != null) {
            try {
                eVar = new bb.e(jVarA, Looper.getMainLooper(), 1);
            } catch (Exception unused) {
            }
        }
        this.f215489d = eVar;
        return eVar;
    }

    @Override // dq2.o
    public void cancel() {
        bb.e eVar = this.f215489d;
        if (eVar != null) {
            try {
                bb.c cVar = eVar.f13961c;
                if (cVar != null) {
                    cVar.removeMessages(8);
                }
                try {
                    ((bb.h) eVar.f13959a).c(eVar.f13960b);
                } catch (RemoteException unused) {
                }
                this.f215489d.b();
            } catch (Exception unused2) {
            }
        }
    }

    @Override // dq2.o
    public boolean f1() {
        return false;
    }

    @Override // dq2.o
    public boolean g8(Context context) {
        m2.j("MicroMsg.HuaweiBiometricPayManagerImpl", "isSupportFaceId", null);
        return false;
    }

    @Override // dq2.o
    public void k8(Context context, f fVar, b bVar) {
        m2.j("MicroMsg.HuaweiBiometricPayManagerImpl", "request fingerprint authorize: %s", fVar.f215477c);
        if (this.f215489d == null) {
            c();
        }
        x3.i(new m(this, bVar, fVar), 300L);
    }

    @Override // dq2.o
    public void prepare() {
        if (((fq2.a) j1.s(fq2.a.class)).type() != 1) {
            m2.j("MicroMsg.HuaweiBiometricPayManagerImpl", "set soter manager", null);
            l0 l0Var = new l0();
            l0Var.c(this);
            j1.q(fq2.a.class, l0Var);
        }
        if (w0.q()) {
            m2.j("MicroMsg.HuaweiBiometricPayManagerImpl", "not support 64bit", null);
        } else {
            ot4.d.b(new i(this), n.class.getName());
        }
    }

    @Override // dq2.o
    public boolean q9() {
        int[] iArrCreateIntArray;
        boolean z16;
        boolean z17 = v1.f384938f.f384979a == 1;
        boolean z18 = v1.f384940h.f384922a;
        bb.j jVarA = bb.e.a();
        if (jVarA == null) {
            iArrCreateIntArray = new int[0];
        } else {
            try {
                bb.h hVar = (bb.h) jVarA;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.huawei.securitymgr.IAuthenticationService");
                    hVar.f13965d.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    iArrCreateIntArray = parcelObtain2.createIntArray();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th6) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th6;
                }
            } catch (RemoteException unused) {
                iArrCreateIntArray = new int[0];
            }
        }
        if (iArrCreateIntArray == null) {
            z16 = false;
        } else {
            for (int i16 : iArrCreateIntArray) {
                if (1 == i16) {
                    z16 = true;
                    break;
                }
            }
            z16 = false;
        }
        boolean zA = ze4.a.a("MMKV_KEY_SUPPORT_FINGER", z16);
        m2.j("MicroMsg.HuaweiBiometricPayManagerImpl", "is support: %s, %s, %s", Boolean.valueOf(z17), Boolean.valueOf(zA), Boolean.valueOf(z18));
        return z17 && zA && !z18;
    }

    @Override // dq2.o
    public Map t() {
        return null;
    }

    @Override // dq2.o
    public boolean u() {
        return false;
    }

    @Override // dq2.o
    public boolean u8(Context context) {
        boolean zH7 = H7();
        m2.j("MicroMsg.HuaweiBiometricPayManagerImpl", "isSupportFingerprint:%s", Boolean.valueOf(zH7));
        return zH7;
    }

    @Override // dq2.o
    public void w8(boolean z16, boolean z17, boolean z18, Bundle bundle) {
    }

    @Override // dq2.o
    public void z5(Context context, f fVar, b bVar) {
    }
}
