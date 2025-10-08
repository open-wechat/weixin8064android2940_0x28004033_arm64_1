package qd5;

import android.content.Context;
import android.os.CancellationSignal;
import android.util.SparseArray;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.soter.core.biometric.BiometricManagerCompat;
import com.tencent.soter.soterserver.SoterSessionResult;
import java.lang.ref.WeakReference;
import java.security.Signature;
import java.security.SignatureException;

/* loaded from: classes15.dex */
public class y extends f implements a {

    /* renamed from: c */
    public final int f335799c;

    /* renamed from: e */
    public String f335801e;

    /* renamed from: f */
    public final WeakReference f335802f;

    /* renamed from: g */
    public nd5.c f335803g;

    /* renamed from: h */
    public final nd5.d f335804h;

    /* renamed from: d */
    public String f335800d = null;

    /* renamed from: i */
    public gd5.s f335805i = null;

    /* renamed from: j */
    public x f335806j = null;

    /* renamed from: k */
    public boolean f335807k = false;

    public y(c cVar) {
        this.f335799c = -1;
        this.f335801e = null;
        this.f335802f = null;
        this.f335803g = null;
        this.f335804h = null;
        if (cVar == null) {
            throw new IllegalArgumentException("param is null!");
        }
        this.f335799c = cVar.f335703a;
        this.f335802f = new WeakReference(cVar.f335705c);
        this.f335804h = cVar.f335713k;
        this.f335803g = cVar.f335712j;
        this.f335801e = cVar.f335704b;
    }

    public static void h(y yVar, Signature signature) {
        yVar.getClass();
        try {
            yVar.f335805i = dd5.a.a(signature.sign());
            gd5.h.c("Soter.TaskAuthentication", "soter: no upload wrapper, return directly", new Object[0]);
            yVar.b(new ld5.a(0, yVar.f335805i));
        } catch (SignatureException e16) {
            gd5.h.b("Soter.TaskAuthentication", "soter: sign failed due to exception: %s", e16.getMessage());
            gd5.h.d("Soter.TaskAuthentication", e16, "soter: sign failed due to exception");
            gd5.i.b(200, "TaskAuthentication, sign fail: executeWhenAuthenticated().", e16);
            yVar.b(new ld5.a(1018, "sign failed even after user authenticated the key."));
        }
    }

    @Override // qd5.a
    public void a() {
        gd5.h.c("Soter.TaskAuthentication", "soter: called from cancellation signal", new Object[0]);
        x xVar = this.f335806j;
        if (xVar != null) {
            xVar.a();
        }
    }

    @Override // qd5.f
    public void c() {
        SoterSessionResult soterSessionResultI;
        if (gd5.l.b(this.f335801e)) {
            gd5.h.c("Soter.TaskAuthentication", "soter: not provide the challenge. we will do the job", new Object[0]);
            throw null;
        }
        gd5.h.c("Soter.TaskAuthentication", "soter: already provided the challenge. directly authenticate", new Object[0]);
        if (dd5.a.g() != 1) {
            Signature signatureD = dd5.a.d(this.f335800d);
            if (signatureD == null) {
                gd5.h.f("Soter.TaskAuthentication", "soter: error occurred when init sign", new Object[0]);
                b(new ld5.a(1007));
                return;
            } else {
                this.f335806j = new x(this, signatureD, null);
                i(signatureD);
                n.a().b(new q(this));
                return;
            }
        }
        String str = this.f335800d;
        String str2 = this.f335801e;
        hd5.b bVar = dd5.a.f210295c;
        if (bVar == null) {
            gd5.h.b("Soter.SoterCore", "soter: initSigh IMPL is null, not support soter", new Object[0]);
            soterSessionResultI = null;
        } else {
            soterSessionResultI = bVar.i(str, str2);
        }
        if (soterSessionResultI == null) {
            gd5.h.f("Soter.TaskAuthentication", "soter: error occurred when init sign soterSessionResult is null", new Object[0]);
            b(new ld5.a(1007));
            return;
        }
        if (soterSessionResultI.f201942e != 0) {
            gd5.h.f("Soter.TaskAuthentication", "soter: error occurred when init sign resultCode error", new Object[0]);
            b(new ld5.a(1007));
            return;
        }
        long j16 = soterSessionResultI.f201941d;
        gd5.h.a("Soter.TaskAuthentication", "soter: session is %d", Long.valueOf(j16));
        x xVar = new x(this, null, null);
        this.f335806j = xVar;
        xVar.f335797b = j16;
        i(null);
        n.a().b(new p(this));
    }

    @Override // qd5.f
    public boolean d() {
        return true;
    }

    @Override // qd5.f
    public void e(ld5.e eVar) {
        int i16 = eVar.f237616a;
        if ((i16 == 1018 || i16 == 1007 || i16 == 1015) && md5.c.a(y.class, eVar)) {
            gd5.h.c("Soter.TaskAuthentication", "soter: same error happen too much, delete ask", new Object[0]);
            jd5.b.a();
        }
    }

    @Override // qd5.f
    public void f() {
        nd5.c cVar = this.f335803g;
        if (cVar != null) {
            gd5.h.e("Soter.SoterFingerprintCanceller", "soter: publishing cancellation. should publish: %b", Boolean.TRUE);
            if (cVar.f310509a.isCanceled()) {
                gd5.h.c("Soter.SoterFingerprintCanceller", "soter: cancellation signal already expired.", new Object[0]);
                return;
            }
            n.a().c(new nd5.a(cVar));
            n nVarA = n.a();
            nVarA.f335767b.postDelayed(new nd5.b(cVar), 350L);
        }
    }

    @Override // qd5.f
    public boolean g() {
        if (!md5.d.b().d()) {
            gd5.h.f("Soter.TaskAuthentication", "soter: not initialized yet", new Object[0]);
            b(new ld5.a(1008));
            return true;
        }
        if (!md5.d.b().e()) {
            gd5.h.f("Soter.TaskAuthentication", "soter: not support soter", new Object[0]);
            b(new ld5.a(2));
            return true;
        }
        SparseArray sparseArrayA = md5.d.b().a();
        int i16 = this.f335799c;
        String str = (String) sparseArrayA.get(i16, "");
        this.f335800d = str;
        if (gd5.l.b(str)) {
            gd5.h.f("Soter.TaskAuthentication", "soter: request prepare auth key scene: %d, but key name is not registered. Please make sure you register the scene in init", new Object[0]);
            b(new ld5.a(1009, String.format("auth scene %d not initialized in map", Integer.valueOf(i16))));
            return true;
        }
        if (!dd5.a.i(this.f335800d)) {
            gd5.h.f("Soter.TaskAuthentication", "soter: auth key %s not exists. need re-generate", this.f335800d);
            b(new ld5.a(1006, String.format("the auth key to scene %d not exists. it may because you haven't prepare it, or user removed them already in system settings. please prepare the key again", Integer.valueOf(i16))));
            return true;
        }
        if (gd5.l.b(this.f335801e)) {
            gd5.h.f("Soter.TaskAuthentication", "soter: challenge wrapper is null!", new Object[0]);
            b(new ld5.a(1010, "neither get challenge wrapper nor challenge str is found in request parameter"));
            return true;
        }
        Context context = (Context) this.f335802f.get();
        if (context == null) {
            gd5.h.f("Soter.TaskAuthentication", "soter: context instance released in preExecute", new Object[0]);
            b(new ld5.a(1011));
            return true;
        }
        if (!ed5.h.f220569a.b(context)) {
            gd5.h.f("Soter.TaskAuthentication", "soter: user has not enrolled any fingerprint in system.", new Object[0]);
            b(new ld5.a(1012));
            return true;
        }
        if ((BiometricManagerCompat.from(context, 1).isCurrentFailTimeAvailable() || BiometricManagerCompat.from(context, 1).isCurrentTweenTimeAvailable(context)) ? false : true) {
            gd5.h.f("Soter.TaskAuthentication", "soter: fingerprint sensor frozen", new Object[0]);
            b(new ld5.a(TXLiveConstants.PUSH_EVT_ROOM_NEED_REENTER, "Too many failed times"));
            return true;
        }
        if (this.f335803g != null) {
            gd5.h.f("Soter.TaskAuthentication", "hy: we strongly recommend you to check the final authentication data in server! Please make sure you upload and check later", new Object[0]);
            return false;
        }
        gd5.h.f("Soter.TaskAuthentication", "soter: did not pass cancellation obj. We suggest you pass one", new Object[0]);
        this.f335803g = new nd5.c();
        return false;
    }

    public final void i(Signature signature) {
        if (this.f335723b) {
            gd5.h.f("Soter.TaskAuthentication", "soter: already finished. can not authenticate", new Object[0]);
            return;
        }
        Context context = (Context) this.f335802f.get();
        if (context == null) {
            gd5.h.f("Soter.TaskAuthentication", "soter: context instance released in startAuthenticate", new Object[0]);
            b(new ld5.a(1011));
            return;
        }
        try {
            gd5.h.e("Soter.TaskAuthentication", "soter: performing start", new Object[0]);
            ed5.e eVar = new ed5.e(signature);
            nd5.c cVar = this.f335803g;
            CancellationSignal cancellationSignal = cVar != null ? cVar.f310509a : null;
            ed5.h.f220569a.a(context, eVar, 0, cancellationSignal, this.f335806j, null);
        } catch (Exception e16) {
            String message = e16.getMessage();
            gd5.h.b("Soter.TaskAuthentication", "soter: caused exception when authenticating: %s", message);
            gd5.h.d("Soter.TaskAuthentication", e16, "soter: caused exception when authenticating");
            gd5.i.b(200, "TaskAuthentication, start authentication fail: performStartFingerprintLogic().", e16);
            b(new ld5.a(1015, String.format("start authentication failed due to %s", message)));
        }
    }

    @Override // qd5.a
    public boolean isCancelled() {
        return this.f335807k;
    }
}
