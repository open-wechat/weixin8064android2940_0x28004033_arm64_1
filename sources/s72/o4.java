package s72;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationSet;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class o4 extends u42.c {

    /* renamed from: e */
    public final String f353190e;

    /* renamed from: f */
    public final oh5.g f353191f;

    /* renamed from: g */
    public f4 f353192g;

    /* renamed from: h */
    public kotlinx.coroutines.q2 f353193h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f353190e = "LiveConvertToastController";
        this.f353191f = oh5.h.a(new l4(this));
    }

    public static final Object M3(o4 o4Var, boolean z16, Continuation continuation) {
        int iIndexOfChild;
        o4Var.getClass();
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        f4 f4Var = o4Var.f353192g;
        String str = o4Var.f353190e;
        if (f4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "[toastViewOut] curToastView, return", null);
            Result.Companion companion = Result.INSTANCE;
            nVar.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        } else {
            ViewGroup viewGroupN3 = o4Var.N3();
            if (viewGroupN3 != null) {
                f4 f4Var2 = o4Var.f353192g;
                iIndexOfChild = viewGroupN3.indexOfChild(f4Var2 != null ? f4Var2.f352942a : null);
            } else {
                iIndexOfChild = -1;
            }
            if (iIndexOfChild >= 0) {
                f4 f4Var3 = o4Var.f353192g;
                if (f4Var3 != null) {
                    StringBuilder sb6 = new StringBuilder("[toastViewOut] view:");
                    View view = f4Var3.f352942a;
                    sb6.append(view);
                    com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                    AnimationSet animationSet = f4Var3.f352944c;
                    if (animationSet.hasStarted()) {
                        com.tencent.mm.sdk.platformtools.m2.j(str, "[toastViewOut] view:" + view + " has started out anim.", null);
                    } else {
                        animationSet.setAnimationListener(new j4(o4Var, f4Var3, z16, new n4(nVar)));
                        view.startAnimation(animationSet);
                    }
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(str, "[toastViewOut] root not contains, return", null);
                Result.Companion companion2 = Result.INSTANCE;
                nVar.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
            }
        }
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    @Override // u42.c
    public void C3() {
        P3();
    }

    @Override // u42.c
    public void D3() {
        R3();
        Q3();
    }

    @Override // u42.c
    public void I3() {
        R3();
        P3();
    }

    @Override // u42.c
    public void L3() {
        P3();
    }

    public final ViewGroup N3() {
        return (ViewGroup) ((oh5.n) this.f353191f).getValue();
    }

    public final boolean O3(View view) {
        AnimationSet animationSet;
        kotlin.jvm.internal.o.g(view, "view");
        f4 f4Var = this.f353192g;
        if (!kotlin.jvm.internal.o.b(f4Var != null ? f4Var.f352942a : null, view)) {
            return false;
        }
        f4 f4Var2 = this.f353192g;
        return (f4Var2 == null || (animationSet = f4Var2.f352944c) == null) ? false : animationSet.hasStarted();
    }

    public final void P3() {
        ViewGroup viewGroupN3 = N3();
        if (viewGroupN3 != null) {
            viewGroupN3.removeAllViews();
        }
        this.f353192g = null;
        ViewGroup viewGroupN32 = N3();
        if (viewGroupN32 != null) {
            viewGroupN32.setVisibility(8);
        }
        kotlinx.coroutines.q2 q2Var = this.f353193h;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f353193h = null;
    }

    public final void Q3() {
        oh5.f0 f0Var;
        kotlinx.coroutines.q2 q2VarD;
        R3();
        f4 f4Var = this.f353192g;
        String str = this.f353190e;
        if (f4Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "[resumeCountDown] curToastView:" + f4Var.f352942a + ", duration:" + f4Var.f352945d, null);
            kotlinx.coroutines.x0 x0Var = this.f369882d.f369888g;
            if (x0Var != null) {
                kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                q2VarD = kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.internal.b0.f293133a, null, new k4(f4Var, this, null), 2, null);
            } else {
                q2VarD = null;
            }
            this.f353193h = q2VarD;
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "[resumeCountDown] curToastView is null, return", null);
        }
    }

    public final void R3() {
        kotlinx.coroutines.q2 q2Var = this.f353193h;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }

    public final void S3(f4 config) {
        kotlin.jvm.internal.o.g(config, "config");
        kotlinx.coroutines.x0 x0Var = this.f369882d.f369888g;
        if (x0Var != null) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.internal.b0.f293133a, null, new m4(this, config, null), 2, null);
        }
    }
}
