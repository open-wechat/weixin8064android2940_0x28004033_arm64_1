package qd5;

import com.tencent.mapsdk.internal.rv;
import java.nio.charset.Charset;
import java.security.Signature;
import java.security.SignatureException;

/* loaded from: classes15.dex */
public class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f335724d;

    public f0(i0 i0Var) {
        this.f335724d = i0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws SignatureException {
        byte[] bArrA;
        i0 i0Var = this.f335724d;
        j0 j0Var = i0Var.f335735c;
        Signature signature = i0Var.f335733a;
        if (gd5.l.b(j0Var.f335739e)) {
            gd5.h.b("Soter.TaskBiometricAuthentication", "soter: challenge is null. should not happen here", new Object[0]);
            i0Var.onAuthenticationError(-1000, "challenge is null");
            return;
        }
        int iG = dd5.a.g();
        j0 j0Var2 = i0Var.f335735c;
        if (iG != 1) {
            try {
                signature.update(j0Var2.f335739e.getBytes(Charset.forName(rv.f32703b)));
            } catch (Exception e16) {
                gd5.h.b("Soter.TaskBiometricAuthentication", "soter: exception in update", new Object[0]);
                gd5.h.d("Soter.TaskBiometricAuthentication", e16, "soter: exception in update");
                gd5.i.b(200, "TaskBiometric, update signature failed: onAuthenticationSucceeded().", e16);
                gd5.h.b("Soter.TaskBiometricAuthentication", "soter: remove the auth key: %s", j0Var2.f335738d);
                dd5.a.s(j0Var2.f335738d, false);
                j0Var2.b(new ld5.a(1027, "update signature failed. authkey removed after this failure, please check"));
            }
            try {
                j0.h(j0Var2, signature);
                return;
            } catch (Exception e17) {
                gd5.h.b("Soter.TaskBiometricAuthentication", "soter: exception in executeWhenAuthenticated method", new Object[0]);
                gd5.h.d("Soter.TaskBiometricAuthentication", e17, "soter: exception when execute");
                i0Var.onAuthenticationError(-1000, "execute failed");
                return;
            }
        }
        long j16 = i0Var.f335734b;
        j0Var2.getClass();
        try {
            hd5.b bVar = dd5.a.f210295c;
            if (bVar == null) {
                gd5.h.b("Soter.SoterCore", "soter: finishSign IMPL is null, not support soter", new Object[0]);
                bArrA = new byte[0];
            } else {
                bArrA = bVar.a(j16);
            }
            j0Var2.f335749o = dd5.a.a(bArrA);
            gd5.h.c("Soter.TaskBiometricAuthentication", "soter: no upload wrapper, return directly", new Object[0]);
            j0Var2.b(new ld5.a(0, j0Var2.f335749o));
        } catch (Exception e18) {
            gd5.h.b("Soter.TaskBiometricAuthentication", "soter: finish sign failed due to exception: %s", e18.getMessage());
            gd5.h.d("Soter.TaskBiometricAuthentication", e18, "soter: sign failed due to exception");
            gd5.i.b(200, "TaskBiometric, sign failed: executeWhenAuthenticatedWithSession().", e18);
            j0Var2.b(new ld5.a(1018, "sign failed even after user authenticated the key."));
        }
    }
}
