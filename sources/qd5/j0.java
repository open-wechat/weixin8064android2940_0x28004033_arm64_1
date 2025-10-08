package qd5;

import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.soter.core.biometric.BiometricManagerCompat;
import com.tencent.soter.soterserver.SoterSessionResult;
import java.lang.ref.WeakReference;
import java.security.Signature;
import java.security.SignatureException;

/* loaded from: classes15.dex */
public class j0 extends f implements a {

    /* renamed from: c, reason: collision with root package name */
    public final int f335737c;

    /* renamed from: e, reason: collision with root package name */
    public String f335739e;

    /* renamed from: f, reason: collision with root package name */
    public final int f335740f;

    /* renamed from: g, reason: collision with root package name */
    public final WeakReference f335741g;

    /* renamed from: h, reason: collision with root package name */
    public kd5.c f335742h;

    /* renamed from: i, reason: collision with root package name */
    public final kd5.d f335743i;

    /* renamed from: j, reason: collision with root package name */
    public final String f335744j;

    /* renamed from: k, reason: collision with root package name */
    public final String f335745k;

    /* renamed from: l, reason: collision with root package name */
    public final String f335746l;

    /* renamed from: m, reason: collision with root package name */
    public final String f335747m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f335748n;

    /* renamed from: d, reason: collision with root package name */
    public String f335738d = null;

    /* renamed from: o, reason: collision with root package name */
    public gd5.s f335749o = null;

    /* renamed from: p, reason: collision with root package name */
    public i0 f335750p = null;

    /* renamed from: q, reason: collision with root package name */
    public boolean f335751q = false;

    public j0(c cVar) {
        this.f335737c = -1;
        this.f335739e = null;
        this.f335741g = null;
        this.f335742h = null;
        this.f335743i = null;
        if (cVar == null) {
            throw new IllegalArgumentException("param is null!");
        }
        this.f335737c = cVar.f335703a;
        this.f335741g = new WeakReference(cVar.f335705c);
        this.f335743i = cVar.f335715m;
        this.f335742h = cVar.f335714l;
        this.f335740f = cVar.f335706d;
        this.f335739e = cVar.f335704b;
        this.f335744j = cVar.f335707e;
        this.f335745k = cVar.f335708f;
        this.f335746l = cVar.f335709g;
        this.f335747m = cVar.f335710h;
        this.f335748n = cVar.f335711i;
    }

    public static void h(j0 j0Var, Signature signature) {
        j0Var.getClass();
        try {
            j0Var.f335749o = dd5.a.a(signature.sign());
            gd5.h.c("Soter.TaskBiometricAuthentication", "soter: no upload wrapper, return directly", new Object[0]);
            j0Var.b(new ld5.a(0, j0Var.f335749o));
        } catch (SignatureException e16) {
            gd5.h.b("Soter.TaskBiometricAuthentication", "soter: sign failed due to exception: %s", e16.getMessage());
            gd5.h.d("Soter.TaskBiometricAuthentication", e16, "soter: sign failed due to exception");
            gd5.i.b(200, "TaskBiometric, sign failed: executeWhenAuthenticated().", e16);
            j0Var.b(new ld5.a(1018, "sign failed even after user authenticated the key."));
        }
    }

    @Override // qd5.a
    public void a() {
        gd5.h.c("Soter.TaskBiometricAuthentication", "soter: called from cancellation signal", new Object[0]);
        i0 i0Var = this.f335750p;
        if (i0Var != null) {
            i0Var.onAuthenticationCancelled();
        }
    }

    @Override // qd5.f
    public void c() {
        SoterSessionResult soterSessionResultI;
        if (gd5.l.b(this.f335739e)) {
            gd5.h.c("Soter.TaskBiometricAuthentication", "soter: not provide the challenge. we will do the job", new Object[0]);
            throw null;
        }
        gd5.h.c("Soter.TaskBiometricAuthentication", "soter: already provided the challenge. directly authenticate", new Object[0]);
        if (dd5.a.g() != 1) {
            Signature signatureD = dd5.a.d(this.f335738d);
            if (signatureD == null) {
                gd5.h.f("Soter.TaskBiometricAuthentication", "soter: error occurred when init sign", new Object[0]);
                b(new ld5.a(1007));
                return;
            } else {
                this.f335750p = new i0(this, signatureD, null);
                i(signatureD);
                n.a().b(new b0(this));
                return;
            }
        }
        String str = this.f335738d;
        String str2 = this.f335739e;
        hd5.b bVar = dd5.a.f210295c;
        if (bVar == null) {
            gd5.h.b("Soter.SoterCore", "soter: initSigh IMPL is null, not support soter", new Object[0]);
            soterSessionResultI = null;
        } else {
            soterSessionResultI = bVar.i(str, str2);
        }
        if (soterSessionResultI == null) {
            gd5.h.f("Soter.TaskBiometricAuthentication", "soter: error occurred when init sign soterSessionResult is null", new Object[0]);
            b(new ld5.a(1007));
            return;
        }
        if (soterSessionResultI.f201942e != 0) {
            gd5.h.f("Soter.TaskBiometricAuthentication", "soter: error occurred when init sign resultCode error", new Object[0]);
            b(new ld5.a(1007));
            return;
        }
        long j16 = soterSessionResultI.f201941d;
        gd5.h.a("Soter.TaskBiometricAuthentication", "soter: session is %d", Long.valueOf(j16));
        i0 i0Var = new i0(this, null, null);
        this.f335750p = i0Var;
        i0Var.f335734b = j16;
        i(null);
        n.a().b(new a0(this));
    }

    @Override // qd5.f
    public boolean d() {
        return true;
    }

    @Override // qd5.f
    public void e(ld5.e eVar) {
        int i16 = eVar.f237616a;
        if ((i16 == 1018 || i16 == 1007 || i16 == 1015) && md5.c.a(j0.class, eVar)) {
            gd5.h.c("Soter.TaskBiometricAuthentication", "soter: same error happen too much, delete ask", new Object[0]);
            jd5.b.a();
        }
    }

    @Override // qd5.f
    public void f() {
        kd5.c cVar = this.f335742h;
        if (cVar != null) {
            cVar.a(true);
        }
    }

    @Override // qd5.f
    public boolean g() {
        if (!md5.d.b().d()) {
            gd5.h.f("Soter.TaskBiometricAuthentication", "soter: not initialized yet", new Object[0]);
            b(new ld5.a(1008));
            return true;
        }
        if (!md5.d.b().e()) {
            gd5.h.f("Soter.TaskBiometricAuthentication", "soter: not support soter", new Object[0]);
            b(new ld5.a(2));
            return true;
        }
        SparseArray sparseArrayA = md5.d.b().a();
        int i16 = this.f335737c;
        String str = (String) sparseArrayA.get(i16, "");
        this.f335738d = str;
        if (gd5.l.b(str)) {
            gd5.h.f("Soter.TaskBiometricAuthentication", "soter: request prepare auth key scene: %d, but key name is not registered. Please make sure you register the scene in init", new Object[0]);
            b(new ld5.a(1009, String.format("auth scene %d not initialized in map", Integer.valueOf(i16))));
            return true;
        }
        if (!dd5.a.i(this.f335738d)) {
            gd5.h.f("Soter.TaskBiometricAuthentication", "soter: auth key %s not exists. need re-generate", this.f335738d);
            b(new ld5.a(1006, String.format("the auth key to scene %d not exists. it may because you haven't prepare it, or user removed them already in system settings. please prepare the key again", Integer.valueOf(i16))));
            return true;
        }
        if (gd5.l.b(this.f335739e)) {
            gd5.h.f("Soter.TaskBiometricAuthentication", "soter: challenge wrapper is null!", new Object[0]);
            b(new ld5.a(1010, "neither get challenge wrapper nor challenge str is found in request parameter"));
            return true;
        }
        Context context = (Context) this.f335741g.get();
        if (context == null) {
            gd5.h.f("Soter.TaskBiometricAuthentication", "soter: context instance released in preExecute", new Object[0]);
            b(new ld5.a(1011));
            return true;
        }
        int i17 = this.f335740f;
        if (!BiometricManagerCompat.from(context, Integer.valueOf(i17)).hasEnrolledBiometric()) {
            gd5.h.f("Soter.TaskBiometricAuthentication", "soter: user has not enrolled any biometric in system.", new Object[0]);
            b(new ld5.a(1013));
            return true;
        }
        if (dd5.a.k(context, i17)) {
            gd5.h.f("Soter.TaskBiometricAuthentication", "soter: biometric sensor frozen", new Object[0]);
            b(new ld5.a(TXLiveConstants.PUSH_EVT_ROOM_NEED_REENTER, "Too many failed times"));
            return true;
        }
        if (this.f335742h != null) {
            gd5.h.f("Soter.TaskBiometricAuthentication", "hy: we strongly recommend you to check the final authentication data in server! Please make sure you upload and check later", new Object[0]);
            return false;
        }
        gd5.h.f("Soter.TaskBiometricAuthentication", "soter: did not pass cancellation obj. We suggest you pass one", new Object[0]);
        this.f335742h = new kd5.c();
        return false;
    }

    public final void i(Signature signature) {
        if (this.f335723b) {
            gd5.h.f("Soter.TaskBiometricAuthentication", "soter: already finished. can not authenticate", new Object[0]);
            return;
        }
        Context context = (Context) this.f335741g.get();
        if (context == null) {
            gd5.h.f("Soter.TaskBiometricAuthentication", "soter: context instance released in startAuthenticate", new Object[0]);
            b(new ld5.a(1011));
            return;
        }
        try {
            gd5.h.e("Soter.TaskBiometricAuthentication", "soter: performing start", new Object[0]);
            Bundle bundle = new Bundle();
            bundle.putString("prompt_title", this.f335744j);
            bundle.putString("prompt_subtitle", this.f335745k);
            bundle.putString("prompt_description", this.f335746l);
            bundle.putString("prompt_button", this.f335747m);
            bundle.putBoolean("use_biometric_prompt", this.f335748n);
            BiometricManagerCompat biometricManagerCompatFrom = BiometricManagerCompat.from(context, Integer.valueOf(this.f335740f));
            BiometricManagerCompat.CryptoObject cryptoObject = new BiometricManagerCompat.CryptoObject(signature);
            kd5.c cVar = this.f335742h;
            biometricManagerCompatFrom.authenticate(cryptoObject, 0, cVar != null ? cVar.f288552a : null, this.f335750p, null, bundle);
        } catch (Exception e16) {
            String message = e16.getMessage();
            gd5.h.b("Soter.TaskBiometricAuthentication", "soter: caused exception when authenticating: %s", message);
            gd5.h.d("Soter.TaskBiometricAuthentication", e16, "soter: caused exception when authenticating");
            gd5.i.b(200, "TaskBiometric, start authentication failed: performStartBiometricLogic().", e16);
            b(new ld5.a(1015, String.format("start authentication failed due to %s", message)));
        }
    }

    @Override // qd5.a
    public boolean isCancelled() {
        return this.f335751q;
    }
}
