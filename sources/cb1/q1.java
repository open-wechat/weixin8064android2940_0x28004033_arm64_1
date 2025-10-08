package cb1;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class q1 implements g2 {

    /* renamed from: h */
    public static final oh5.g f21646h;

    /* renamed from: d */
    public final AppBrandRuntime f21647d;

    /* renamed from: e */
    public final oh5.g f21648e;

    /* renamed from: f */
    public final f2 f21649f;

    /* renamed from: g */
    public final oh5.g f21650g;

    static {
        new c1(null);
        f21646h = oh5.h.a(b1.f21505d);
    }

    public q1(AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f21647d = runtime;
        this.f21648e = oh5.h.a(new p1(this));
        this.f21649f = new f2(0, null, 2, null);
        this.f21650g = oh5.h.a(o1.f21637d);
    }

    public static final void b(q1 q1Var) {
        q1Var.getClass();
        new i2().x(q1Var.f21647d.g0());
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x015c A[RETURN] */
    @Override // cb1.g2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(cb1.f2 r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cb1.q1.a(cb1.f2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(boolean z16, boolean z17) throws Resources.NotFoundException {
        int marginEnd;
        if ((this.f21649f.f21535a > 0) == true) {
            AnimatorSet animatorSet = null;
            ValueAnimator valueAnimatorOfInt = null;
            if (!z17) {
                Animator animatorG = g(true, null);
                if (animatorG != null) {
                    d(animatorG);
                    animatorG.start();
                    return;
                }
                return;
            }
            AppBrandRuntime runtime = this.f21647d;
            kotlin.jvm.internal.o.g(runtime, "runtime");
            View viewA = runtime.f70493y.a(R.id.db2);
            LinearLayout linearLayout = viewA instanceof LinearLayout ? (LinearLayout) viewA : null;
            if (linearLayout != null) {
                ArrayList arrayList = new ArrayList();
                int width = runtime.f70493y.d().getWidth() - com.tencent.mm.sdk.platformtools.a3.f181964e.getDimensionPixelSize(R.dimen.dv);
                if (linearLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                    kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    marginEnd = ((ViewGroup.MarginLayoutParams) layoutParams).getMarginEnd();
                } else {
                    marginEnd = width;
                }
                if (marginEnd != width) {
                    valueAnimatorOfInt = ValueAnimator.ofInt(0, width);
                    valueAnimatorOfInt.addUpdateListener(new a3(linearLayout));
                }
                if (valueAnimatorOfInt != null) {
                    arrayList.add(valueAnimatorOfInt);
                }
                if (!z16) {
                    ImageView buttonImage = runtime.f70493y.d().getButtonImage();
                    kotlin.jvm.internal.o.f(buttonImage, "getButtonImage(...)");
                    arrayList.add(c3.a(buttonImage, 300L));
                }
                animatorSet = new AnimatorSet();
                animatorSet.playSequentially(ph5.n0.Q0(arrayList));
            }
            if (animatorSet != null) {
                d(animatorSet);
                animatorSet.start();
            }
        }
    }

    public final Animator d(Animator animator) {
        AppBrandRuntime appBrandRuntime = this.f21647d;
        j1 j1Var = new j1(animator);
        kotlin.jvm.internal.o.g(appBrandRuntime, "<this>");
        String str = appBrandRuntime.f70470m;
        kotlin.jvm.internal.o.f(str, "getAppId(...)");
        je.k kVar = new je.k(str);
        j1Var.invoke(kVar);
        appBrandRuntime.M.a(kVar);
        return animator;
    }

    public final r1 e(f2 state) {
        Object obj;
        kotlin.jvm.internal.o.g(state, "state");
        j0 j0Var = (j0) state.f21536b;
        if (j0Var == null || (obj = j0Var.f21571g) == null || !(obj instanceof r1)) {
            return null;
        }
        return (r1) obj;
    }

    public final f2 f() {
        return (f2) ((oh5.n) this.f21650g).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.animation.Animator g(boolean r6, cb1.r1 r7) {
        /*
            r5 = this;
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r0 = r5.f21647d
            java.lang.String r1 = "runtime"
            kotlin.jvm.internal.o.g(r0, r1)
            cb1.z0 r1 = cb1.z0.f21722e
            cb1.z0 r2 = cb1.a1.d(r0)
            r3 = 0
            if (r1 == r2) goto L12
            r1 = 1
            goto L13
        L12:
            r1 = r3
        L13:
            r2 = 0
            if (r1 == 0) goto L19
            if (r7 == 0) goto L19
            return r2
        L19:
            cb1.v r7 = r0.f70493y
            com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandOptionButton r7 = r7.d()
            android.widget.ImageView r7 = r7.getButtonImage()
            r1 = 0
            r7.setAlpha(r1)
            cb1.v r7 = r0.f70493y
            r1 = 2131296559(0x7f09012f, float:1.8211038E38)
            android.view.View r7 = r7.a(r1)
            boolean r1 = r7 instanceof android.widget.LinearLayout
            if (r1 == 0) goto L37
            android.widget.LinearLayout r7 = (android.widget.LinearLayout) r7
            goto L38
        L37:
            r7 = r2
        L38:
            if (r7 != 0) goto L3b
            return r2
        L3b:
            cb1.v r0 = r0.f70493y
            com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandOptionButton r0 = r0.d()
            int r0 = r0.getWidth()
            android.content.res.Resources r1 = com.tencent.mm.sdk.platformtools.a3.f181964e
            r4 = 2131165506(0x7f070142, float:1.7945231E38)
            int r1 = r1.getDimensionPixelSize(r4)
            int r0 = r0 - r1
            if (r6 == 0) goto L6e
            android.view.ViewGroup$LayoutParams r6 = r7.getLayoutParams()
            boolean r6 = r6 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r6 == 0) goto L69
            android.view.ViewGroup$LayoutParams r6 = r7.getLayoutParams()
            java.lang.String r1 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            kotlin.jvm.internal.o.e(r6, r1)
            android.view.ViewGroup$MarginLayoutParams r6 = (android.view.ViewGroup.MarginLayoutParams) r6
            int r6 = r6.getMarginEnd()
            goto L6a
        L69:
            r6 = r3
        L6a:
            if (r6 != 0) goto L6e
            r6 = r2
            goto L7e
        L6e:
            int[] r6 = new int[]{r0, r3}
            android.animation.ValueAnimator r6 = android.animation.ValueAnimator.ofInt(r6)
            cb1.a3 r0 = new cb1.a3
            r0.<init>(r7)
            r6.addUpdateListener(r0)
        L7e:
            if (r6 == 0) goto L89
            cb1.n1 r7 = new cb1.n1
            r7.<init>(r5)
            r6.addListener(r7)
            r2 = r6
        L89:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: cb1.q1.g(boolean, cb1.r1):android.animation.Animator");
    }

    @Override // cb1.g2
    /* renamed from: getCurrentState */
    public f2 getF85791m() {
        return this.f21649f;
    }
}
