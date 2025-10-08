package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class o00 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ MMActivity f102746d;

    /* renamed from: e */
    public final /* synthetic */ u00 f102747e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o00(MMActivity mMActivity, u00 u00Var) {
        super(1);
        this.f102746d = mMActivity;
        this.f102747e = u00Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x00c2  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r10) {
        /*
            r9 = this;
            android.view.MotionEvent r10 = (android.view.MotionEvent) r10
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.o.g(r10, r0)
            com.tencent.mm.ui.MMActivity r0 = r9.f102746d
            java.lang.String r1 = "activity"
            kotlin.jvm.internal.o.g(r0, r1)
            d05.z r1 = d05.z.f207384a
            d05.v r0 = r1.a(r0)
            java.lang.Class<qi2.l> r1 = qi2.l.class
            androidx.lifecycle.c1 r0 = r0.a(r1)
            qi2.l r0 = (qi2.l) r0
            android.view.View r0 = r0.C3()
            r1 = 2131316007(0x7f094d27, float:1.8250483E38)
            android.view.View r0 = r0.findViewById(r1)
            com.google.android.material.appbar.AppBarLayout r0 = (com.google.android.material.appbar.AppBarLayout) r0
            r1 = 0
            if (r0 == 0) goto L31
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            goto L32
        L31:
            r0 = r1
        L32:
            androidx.coordinatorlayout.widget.c r0 = (androidx.coordinatorlayout.widget.c) r0
            if (r0 == 0) goto L39
            androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior r0 = r0.f6681a
            goto L3a
        L39:
            r0 = r1
        L3a:
            com.google.android.material.appbar.AppBarLayout$Behavior r0 = (com.google.android.material.appbar.AppBarLayout.Behavior) r0
            com.tencent.mm.plugin.finder.feed.u00 r2 = r9.f102747e
            com.tencent.mm.plugin.finder.feed.r0 r3 = r2.f101373g
            if (r3 == 0) goto L46
            androidx.recyclerview.widget.RecyclerView r1 = r3.getRecyclerView()
        L46:
            java.lang.String r3 = "null cannot be cast to non-null type com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView"
            kotlin.jvm.internal.o.e(r1, r3)
            com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView r1 = (com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView) r1
            androidx.recyclerview.widget.RecyclerView$LayoutManager r3 = r1.getLayoutManager()
            java.lang.String r4 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager"
            kotlin.jvm.internal.o.e(r3, r4)
            androidx.recyclerview.widget.LinearLayoutManager r3 = (androidx.recyclerview.widget.LinearLayoutManager) r3
            com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader r4 = r2.f101244s
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L7b
            boolean r7 = r4 instanceof com.tencent.mm.plugin.finder.feed.FinderTopicTimelineUIContract$Loader
            if (r7 == 0) goto L7b
            int r7 = r3.t()
            r8 = -1
            if (r7 == r8) goto L7b
            com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer r4 = r4.getDataListJustForAdapter()
            int r7 = r3.t()
            java.lang.Object r4 = r4.get(r7)
            boolean r4 = r4 instanceof qi2.a
            if (r4 == 0) goto L7b
            r4 = r5
            goto L7c
        L7b:
            r4 = r6
        L7c:
            int r7 = r10.getAction()
            if (r7 != 0) goto L84
            if (r4 != 0) goto L88
        L84:
            boolean r4 = r2.E
            if (r4 == 0) goto Ld9
        L88:
            float r4 = r10.getY()
            float r7 = r2.F
            float r4 = r4 - r7
            float r7 = r10.getY()
            r2.F = r7
            int r10 = r10.getAction()
            if (r10 == 0) goto Ld3
            if (r10 == r5) goto Lc2
            r7 = 2
            if (r10 == r7) goto La7
            r0 = 3
            if (r10 == r0) goto Lc2
            r1.requestDisallowInterceptTouchEvent(r6)
            goto Ldc
        La7:
            r10 = 0
            int r10 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r10 >= 0) goto Lb0
            r1.requestDisallowInterceptTouchEvent(r5)
            goto Ldc
        Lb0:
            if (r0 == 0) goto Lb7
            int r10 = r0.w()
            goto Lb8
        Lb7:
            r10 = r6
        Lb8:
            if (r10 >= 0) goto Lbe
            r1.requestDisallowInterceptTouchEvent(r5)
            goto Ldc
        Lbe:
            r1.requestDisallowInterceptTouchEvent(r6)
            goto Ldc
        Lc2:
            r1.requestDisallowInterceptTouchEvent(r6)
            r1.e1()
            com.tencent.mm.plugin.finder.feed.n00 r10 = new com.tencent.mm.plugin.finder.feed.n00
            r10.<init>(r1, r3)
            r1.post(r10)
            r2.E = r6
            goto Ldc
        Ld3:
            r2.E = r5
            r1.requestDisallowInterceptTouchEvent(r5)
            goto Ldc
        Ld9:
            r1.requestDisallowInterceptTouchEvent(r6)
        Ldc:
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.o00.invoke(java.lang.Object):java.lang.Object");
    }
}
