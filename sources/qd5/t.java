package qd5;

import com.tencent.mapsdk.internal.rv;
import java.nio.charset.Charset;
import java.security.Signature;
import java.security.SignatureException;

/* loaded from: classes15.dex */
public class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x f335786d;

    public t(x xVar) {
        this.f335786d = xVar;
    }

    @Override // java.lang.Runnable
    public void run() throws SignatureException {
        byte[] bArrA;
        x xVar = this.f335786d;
        y yVar = xVar.f335798c;
        Signature signature = xVar.f335796a;
        if (gd5.l.b(yVar.f335801e)) {
            gd5.h.b("Soter.TaskAuthentication", "soter: challenge is null. should not happen here", new Object[0]);
            xVar.b(-1000, "challenge is null");
            return;
        }
        int iG = dd5.a.g();
        y yVar2 = xVar.f335798c;
        if (iG != 1) {
            try {
                signature.update(yVar2.f335801e.getBytes(Charset.forName(rv.f32703b)));
            } catch (SignatureException e16) {
                gd5.h.b("Soter.TaskAuthentication", "soter: exception in update", new Object[0]);
                gd5.h.d("Soter.TaskAuthentication", e16, "soter: exception in update");
                gd5.i.b(200, "TaskAuthentication, update signature fail: onAuthenticationSucceeded().", e16);
                gd5.h.b("Soter.TaskAuthentication", "soter: remove the auth key: %s", yVar2.f335800d);
                dd5.a.s(yVar2.f335800d, false);
                yVar2.b(new ld5.a(1027, "update signature failed. authkey removed after this failure, please check"));
            }
            try {
                y.h(yVar2, signature);
                return;
            } catch (Exception e17) {
                gd5.h.b("Soter.TaskAuthentication", "soter: exception in executeWhenAuthenticated method", new Object[0]);
                gd5.h.d("Soter.TaskAuthentication", e17, "soter: exception when execute");
                xVar.b(-1000, "execute failed");
                return;
            }
        }
        long j16 = xVar.f335797b;
        yVar2.getClass();
        try {
            hd5.b bVar = dd5.a.f210295c;
            if (bVar == null) {
                gd5.h.b("Soter.SoterCore", "soter: finishSign IMPL is null, not support soter", new Object[0]);
                bArrA = new byte[0];
            } else {
                bArrA = bVar.a(j16);
            }
            yVar2.f335805i = dd5.a.a(bArrA);
            gd5.h.c("Soter.TaskAuthentication", "soter: no upload wrapper, return directly", new Object[0]);
            yVar2.b(new ld5.a(0, yVar2.f335805i));
        } catch (Exception e18) {
            gd5.h.b("Soter.TaskAuthentication", "soter: finish sign failed due to exception: %s", e18.getMessage());
            gd5.h.d("Soter.TaskAuthentication", e18, "soter: sign failed due to exception");
            gd5.i.b(200, "TaskAuthentication, sign fail: executeWhenAuthenticatedWithSession().", e18);
            yVar2.b(new ld5.a(1018, "sign failed even after user authenticated the key."));
        }
    }
}
