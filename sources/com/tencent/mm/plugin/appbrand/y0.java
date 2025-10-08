package com.tencent.mm.plugin.appbrand;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class y0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public long f86894d;

    /* renamed from: e, reason: collision with root package name */
    public int f86895e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b1 f86896f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(b1 b1Var, Continuation continuation) {
        super(2, continuation);
        this.f86896f = b1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y0(this.f86896f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00bc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ce  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r12.f86895e
            oh5.f0 r2 = oh5.f0.f319900a
            r3 = 3
            r4 = 2
            r5 = 1
            com.tencent.mm.plugin.appbrand.b1 r6 = r12.f86896f
            if (r1 == 0) goto L2b
            if (r1 == r5) goto L25
            if (r1 == r4) goto L20
            if (r1 != r3) goto L18
            kotlin.ResultKt.throwOnFailure(r13)
            goto Lbd
        L18:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L20:
            kotlin.ResultKt.throwOnFailure(r13)
            goto Laf
        L25:
            long r7 = r12.f86894d
            kotlin.ResultKt.throwOnFailure(r13)
            goto L46
        L2b:
            kotlin.ResultKt.throwOnFailure(r13)
            java.util.concurrent.TimeUnit r13 = java.util.concurrent.TimeUnit.SECONDS
            com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig r1 = com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig.b()
            int r1 = r1.f72779J
            long r7 = (long) r1
            long r7 = r13.toMillis(r7)
            r12.f86894d = r7
            r12.f86895e = r5
            java.lang.Object r13 = kotlinx.coroutines.j1.b(r7, r12)
            if (r13 != r0) goto L46
            return r0
        L46:
            com.tencent.mm.plugin.appbrand.ui.b9 r13 = r6.f72344b
            android.view.View r13 = r13.getView()
            java.util.WeakHashMap r1 = g4.o1.f235921a
            boolean r13 = g4.a1.b(r13)
            if (r13 == 0) goto Le3
            com.tencent.mm.plugin.appbrand.k6 r13 = r6.f72343a
            boolean r13 = r13.f79156d2
            if (r13 != 0) goto L5c
            goto Le3
        L5c:
            r13 = 2131756495(0x7f1005cf, float:1.91439E38)
            com.tencent.mm.plugin.appbrand.ui.b9 r1 = r6.f72344b
            r1.S(r13)
            android.widget.TextView r13 = r1.D     // Catch: java.lang.Exception -> L9d
            android.view.ViewGroup$LayoutParams r13 = r13.getLayoutParams()     // Catch: java.lang.Exception -> L9d
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r13 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r13     // Catch: java.lang.Exception -> L9d
            r5 = 2131297428(0x7f090494, float:1.82128E38)
            r13.f6570i = r5     // Catch: java.lang.Exception -> L9d
            r5 = -1
            r13.f6574k = r5     // Catch: java.lang.Exception -> L9d
            android.widget.TextView r13 = r1.D     // Catch: java.lang.Exception -> L9d
            int r5 = r13.getPaddingLeft()     // Catch: java.lang.Exception -> L9d
            android.content.Context r9 = r1.getContext()     // Catch: java.lang.Exception -> L9d
            android.content.res.Resources r9 = r9.getResources()     // Catch: java.lang.Exception -> L9d
            r10 = 2131165475(0x7f070123, float:1.7945168E38)
            int r9 = r9.getDimensionPixelSize(r10)     // Catch: java.lang.Exception -> L9d
            android.widget.TextView r10 = r1.D     // Catch: java.lang.Exception -> L9d
            int r10 = r10.getPaddingRight()     // Catch: java.lang.Exception -> L9d
            android.widget.TextView r11 = r1.D     // Catch: java.lang.Exception -> L9d
            int r11 = r11.getPaddingBottom()     // Catch: java.lang.Exception -> L9d
            r13.setPadding(r5, r9, r10, r11)     // Catch: java.lang.Exception -> L9d
            android.widget.TextView r13 = r1.D     // Catch: java.lang.Exception -> L9d
            r13.requestLayout()     // Catch: java.lang.Exception -> L9d
        L9d:
            long r9 = r6.f72345c
            long r9 = r9 - r7
            r7 = 0
            long r7 = java.lang.Math.max(r7, r9)
            r12.f86895e = r4
            java.lang.Object r13 = kotlinx.coroutines.j1.b(r7, r12)
            if (r13 != r0) goto Laf
            return r0
        Laf:
            r6.getClass()
            r12.f86895e = r3
            long r3 = r6.f72346d
            java.lang.Object r13 = kotlinx.coroutines.j1.b(r3, r12)
            if (r13 != r0) goto Lbd
            return r0
        Lbd:
            r6.getClass()
            r13 = 2131297631(0x7f09055f, float:1.8213212E38)
            com.tencent.mm.plugin.appbrand.ui.b9 r0 = r6.f72344b
            android.view.View r13 = r0.findViewById(r13)
            android.view.ViewStub r13 = (android.view.ViewStub) r13
            if (r13 != 0) goto Lce
            goto Le3
        Lce:
            android.view.View r13 = r13.inflate()
            if (r13 != 0) goto Ld5
            goto Le3
        Ld5:
            com.tencent.mm.plugin.appbrand.ui.p9 r1 = new com.tencent.mm.plugin.appbrand.ui.p9
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r3 = r0.f84346x
            com.tencent.mm.plugin.appbrand.ui.l9 r4 = new com.tencent.mm.plugin.appbrand.ui.l9
            r4.<init>(r3)
            r1.<init>(r4, r13)
            r0.f84345J = r1
        Le3:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.y0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
