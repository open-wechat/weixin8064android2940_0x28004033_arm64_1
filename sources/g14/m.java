package g14;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.a0;
import com.tencent.mm.ui.widget.dialog.g0;
import i14.c0;
import i14.d0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes15.dex */
public class m extends o {

    /* renamed from: j, reason: collision with root package name */
    public boolean f235125j;

    /* renamed from: k, reason: collision with root package name */
    public nd5.c f235126k;

    /* renamed from: l, reason: collision with root package name */
    public g0 f235127l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f235128m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f235129n;

    /* renamed from: o, reason: collision with root package name */
    public Animation f235130o;

    /* renamed from: p, reason: collision with root package name */
    public Animation f235131p;

    /* renamed from: q, reason: collision with root package name */
    public final Handler f235132q;

    /* renamed from: r, reason: collision with root package name */
    public final Runnable f235133r;

    public m(WeakReference weakReference, c0 c0Var, d0 d0Var, Handler handler) {
        super(weakReference, c0Var, d0Var, handler);
        this.f235125j = false;
        this.f235126k = null;
        this.f235127l = null;
        this.f235128m = null;
        this.f235129n = null;
        this.f235130o = null;
        this.f235131p = null;
        this.f235132q = new Handler(Looper.getMainLooper());
        this.f235133r = new l(this);
        this.f235137d = handler;
    }

    public static void h(m mVar, boolean z16) {
        g0 g0Var = mVar.f235127l;
        if (g0Var == null || !g0Var.isShowing()) {
            WeakReference weakReference = mVar.f235136c;
            if (weakReference == null || weakReference.get() == null) {
                m2.e("MicroMsg.SoterControllerFingerprint", "hy: ui released.", null);
                d0 d0Var = mVar.f235135b;
                d0Var.f266243a = 90007;
                d0Var.f266244b = "internal error occurred: ui released";
                mVar.c();
            } else {
                c0 c0Var = mVar.f235134a;
                if (!c0Var.f266239d.booleanValue()) {
                    if (mVar.f235127l == null) {
                        Activity activity = (Activity) weakReference.get();
                        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
                        View viewInflate = activity.getLayoutInflater().inflate(R.layout.bag, (ViewGroup) null, false);
                        mVar.f235128m = (ImageView) viewInflate.findViewById(R.id.g5z);
                        mVar.f235129n = (TextView) viewInflate.findViewById(R.id.f41494g64);
                        ((TextView) viewInflate.findViewById(R.id.g5y)).setText(c0Var.f266238c);
                        aVar.L = viewInflate;
                        aVar.A = true;
                        aVar.f198339w = c05.b.a(activity).getString(R.string.jic);
                        aVar.F = new i(mVar);
                        aVar.G = new j(mVar);
                        g0 g0Var2 = new g0(activity, R.style.f50314wd);
                        g0Var2.e(aVar);
                        a0 a0Var = aVar.f198329m;
                        if (a0Var != null) {
                            a0Var.a(g0Var2.f198412r);
                        }
                        mVar.f235127l = g0Var2;
                        g0Var2.setOnShowListener(new h(mVar));
                        g0 g0Var3 = mVar.f235127l;
                        if (g0Var3 == null) {
                            m2.e("MicroMsg.SoterMpBaseController", "hy: dialog is null.", null);
                        } else if (mVar.f235137d != null) {
                            mVar.b();
                            mVar.f235137d.obtainMessage(6, g0Var3).sendToTarget();
                        } else {
                            m2.e("MicroMsg.SoterMpBaseController", "hy: handler not bind", null);
                        }
                        mVar.f235127l.setCanceledOnTouchOutside(false);
                    }
                    if (!mVar.f235127l.isShowing() && weakReference.get() != null && !((Activity) weakReference.get()).isFinishing() && !((Activity) weakReference.get()).isDestroyed()) {
                        mVar.f235127l.show();
                    }
                }
            }
        }
        if (z16) {
            m2.j("MicroMsg.SoterControllerFingerprint", "hy: req restart after fail, but no need", null);
            return;
        }
        if (mVar.f235126k == null) {
            mVar.k();
            return;
        }
        m2.e("MicroMsg.SoterControllerFingerprint", "mFingerprintCanceller not null, cancel and start auth by delaying 500ms.", null);
        nd5.c cVar = mVar.f235126k;
        cVar.getClass();
        gd5.h.e("Soter.SoterFingerprintCanceller", "soter: publishing cancellation. should publish: %b", Boolean.TRUE);
        if (cVar.f310509a.isCanceled()) {
            gd5.h.c("Soter.SoterFingerprintCanceller", "soter: cancellation signal already expired.", new Object[0]);
        } else {
            qd5.n.a().c(new nd5.a(cVar));
            qd5.n nVarA = qd5.n.a();
            nVarA.f335767b.postDelayed(new nd5.b(cVar), 350L);
        }
        mVar.f235132q.postDelayed(new c(mVar), 500L);
    }

    public static Animation i(Context context, long j16) throws Resources.NotFoundException {
        if (context == null) {
            m2.e("MicroMsg.SoterControllerFingerprint", "hy: context is null.", null);
            return null;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.f34572o);
        if (j16 > 0) {
            animationLoadAnimation.setDuration(j16);
        }
        animationLoadAnimation.setInterpolator(new DecelerateInterpolator());
        return animationLoadAnimation;
    }

    @Override // g14.o
    public void d(Bundle bundle) {
        if (!dd5.a.p(a3.f181960a)) {
            d0 d0Var = this.f235135b;
            d0Var.f266243a = 90011;
            d0Var.f266244b = "no fingerprint enrolled";
            c();
        }
        try {
            if (a3.f181960a.checkSelfPermission("android.permission.USE_FINGERPRINT") != 0) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                arrayList.add(new String[]{"android.permission.USE_FINGERPRINT"});
                Collections.reverse(arrayList);
                ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/soter/controller/SoterControllerFingerprint", "onPostCreate", "(Landroid/os/Bundle;)V", "Undefined", "requestPermissions", "([Ljava/lang/String;I)V");
                g((String[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
                ie0.a.f(this, "com/tencent/mm/plugin/soter/controller/SoterControllerFingerprint", "onPostCreate", "(Landroid/os/Bundle;)V", "Undefined", "requestPermissions", "([Ljava/lang/String;I)V");
            } else {
                this.f235125j = true;
            }
        } catch (NoSuchMethodError unused) {
            m2.j("MicroMsg.SoterControllerFingerprint", "hy: not implements the checkSelfPermission. permission already given", null);
            this.f235125j = true;
        }
    }

    @Override // g14.o
    public void e(Bundle bundle) {
        if (!dd5.a.p(a3.f181960a)) {
            d0 d0Var = this.f235135b;
            d0Var.f266243a = 90011;
            d0Var.f266244b = "no fingerprint enrolled, inform fail and return";
            c();
            return;
        }
        try {
            if (a3.f181960a.checkSelfPermission("android.permission.USE_FINGERPRINT") != 0) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                arrayList.add(new String[]{"android.permission.USE_FINGERPRINT"});
                Collections.reverse(arrayList);
                ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/soter/controller/SoterControllerFingerprint", "onPostCreateAndAutoStartVerify", "(Landroid/os/Bundle;)V", "Undefined", "requestPermissions", "([Ljava/lang/String;I)V");
                g((String[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
                ie0.a.f(this, "com/tencent/mm/plugin/soter/controller/SoterControllerFingerprint", "onPostCreateAndAutoStartVerify", "(Landroid/os/Bundle;)V", "Undefined", "requestPermissions", "([Ljava/lang/String;I)V");
            } else {
                this.f235125j = true;
            }
        } catch (NoSuchMethodError unused) {
            m2.j("MicroMsg.SoterControllerFingerprint", "hy: not implements the checkSelfPermission. permission already given", null);
            this.f235125j = true;
        }
        if (this.f235125j) {
            m2.j("MicroMsg.SoterControllerFingerprint", "mIsRequestingFingerprintAuthen true, start prepareAuthKey", null);
            j();
        }
    }

    @Override // g14.o
    public void f(int i16, String[] strArr, int[] iArr) {
        if (i16 == 0) {
            if (strArr.length >= 1 && iArr.length >= 1 && "android.permission.USE_FINGERPRINT".equals(strArr[0]) && iArr[0] == 0) {
                m2.j("MicroMsg.SoterControllerFingerprint", "hy: permission granted", null);
                j();
                this.f235125j = true;
            } else {
                m2.s("MicroMsg.SoterControllerFingerprint", "hy: permission not granted", null);
                d0 d0Var = this.f235135b;
                d0Var.f266243a = 90002;
                d0Var.f266244b = "user not grant to use fingerprint";
                c();
            }
        }
    }

    public final boolean j() {
        Handler handler = this.f235137d;
        if (handler != null) {
            handler.obtainMessage(4).sendToTarget();
        } else {
            m2.e("MicroMsg.SoterMpBaseController", "hy: handler not bind", null);
        }
        m2.j("MicroMsg.SoterControllerFingerprint", "hy: auth key not valid or auth key not valid", null);
        b bVar = new b(this);
        m2.j("MicroMsg.SoterControllerFingerprint", "hy:mscene:" + this.f235141h, null);
        jd5.b.e(bVar, false, true, this.f235141h, this.f235139f, this.f235140g);
        return false;
    }

    public final void k() {
        this.f235138e = false;
        this.f235126k = new nd5.c();
        e eVar = new e(this);
        g gVar = new g(this);
        qd5.c cVar = new qd5.c(null);
        cVar.f335703a = this.f235141h;
        cVar.f335705c = a3.f181960a;
        cVar.f335712j = this.f235126k;
        cVar.f335704b = this.f235134a.f266237b;
        cVar.f335713k = gVar;
        jd5.b.g(eVar, cVar);
    }
}
