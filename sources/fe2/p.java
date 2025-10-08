package fe2;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f228263d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l5 f228264e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d62.q f228265f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Bundle bundle, l5 l5Var, d62.q qVar) {
        super(0);
        this.f228263d = bundle;
        this.f228264e = l5Var;
        this.f228265f = qVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r7 = this;
            r0 = 0
            android.os.Bundle r1 = r7.f228263d
            if (r1 == 0) goto Lf
            java.lang.String r2 = "PARAM_IS_ENTERING_COMMENT"
            boolean r1 = r1.getBoolean(r2)
            r2 = 1
            if (r1 != r2) goto Lf
            goto L10
        Lf:
            r2 = r0
        L10:
            r1 = 2
            r3 = 12
            java.lang.String r4 = "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams"
            fe2.l5 r5 = r7.f228264e
            d62.q r6 = r7.f228265f
            if (r2 == 0) goto L58
            int r0 = r5.f228151a1
            if (r0 != 0) goto L46
            android.view.ViewGroup r0 = r6.f3734d
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            java.lang.String r2 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            kotlin.jvm.internal.o.e(r0, r2)
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            int r0 = r0.bottomMargin
            r5.f228151a1 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "lxltest2 originCommentViewPagerBottomMargin:"
            r0.<init>(r2)
            int r2 = r5.f228151a1
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r2 = 0
            java.lang.String r5 = r5.f228160f
            com.tencent.mm.sdk.platformtools.m2.j(r5, r0, r2)
        L46:
            android.view.ViewGroup r0 = r6.f3734d
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            kotlin.jvm.internal.o.e(r0, r4)
            android.widget.RelativeLayout$LayoutParams r0 = (android.widget.RelativeLayout.LayoutParams) r0
            r0.addRule(r3)
            r0.removeRule(r1)
            goto L7a
        L58:
            android.view.ViewGroup r2 = r6.f3734d
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            kotlin.jvm.internal.o.e(r2, r4)
            android.widget.RelativeLayout$LayoutParams r2 = (android.widget.RelativeLayout.LayoutParams) r2
            r2.removeRule(r3)
            androidx.constraintlayout.widget.ConstraintLayout r3 = r5.f228208v0
            if (r3 == 0) goto L6e
            int r0 = r3.getId()
        L6e:
            r2.addRule(r1, r0)
            int r0 = r5.f228151a1
            r2.bottomMargin = r0
            android.view.ViewGroup r0 = r6.f3734d
            r0.requestLayout()
        L7a:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: fe2.p.invoke():java.lang.Object");
    }
}
