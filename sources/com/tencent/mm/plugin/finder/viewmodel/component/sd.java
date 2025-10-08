package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;

/* loaded from: classes2.dex */
public final class sd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vd f127763d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f127764e;

    public sd(vd vdVar, c75.s0 s0Var) {
        this.f127763d = vdVar;
        this.f127764e = s0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006b  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onClick(android.view.View r19) {
        /*
            r18 = this;
            r6 = r18
            java.lang.String r0 = "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedMusicFollowPatUIC$onBindView$1"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r9 = r19
            r4.add(r9)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r18
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            kotlin.jvm.internal.o.d(r19)
            com.tencent.mm.plugin.finder.viewmodel.component.vd r0 = r6.f127763d
            r0.getClass()
            c75.s0 r1 = r6.f127764e
            java.lang.Object r2 = r1.f20435i
            boolean r3 = r2 instanceof com.tencent.mm.plugin.finder.model.BaseFinderFeed
            if (r3 == 0) goto L33
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r2 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r2
            goto L34
        L33:
            r2 = 0
        L34:
            if (r2 != 0) goto L37
            goto L9b
        L37:
            oh5.g r3 = r0.f128100f
            oh5.n r3 = (oh5.n) r3
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L6b
            com.tencent.mm.autogen.events.FinderMusicFollowPatPostEvent r3 = new com.tencent.mm.autogen.events.FinderMusicFollowPatPostEvent
            r3.<init>()
            androidx.appcompat.app.AppCompatActivity r4 = r0.getActivity()
            android.content.Intent r4 = r4.getIntent()
            java.lang.String r5 = "key_source_feed_id"
            long r7 = r2.getItemId()
            r4.putExtra(r5, r7)
            dl.mc r4 = r3.f51653g
            androidx.appcompat.app.AppCompatActivity r5 = r0.getActivity()
            r4.f213584a = r5
            boolean r3 = r3.e()
            if (r3 != 0) goto L9b
        L6b:
            y42.l0 r2 = r0.P3(r2)
            if (r2 != 0) goto L72
            goto L9b
        L72:
            y42.t2 r10 = y42.t2.f429717a
            java.lang.String r3 = "getContext(...)"
            android.content.Context r11 = r1.f20431e
            kotlin.jvm.internal.o.f(r11, r3)
            r13 = 0
            r14 = 0
            r15 = 12
            r1 = 0
            r16 = 0
            r12 = r2
            y42.t2.g(r10, r11, r12, r13, r14, r15, r16)
            y42.n r7 = y42.n.f429654a
            android.app.Activity r8 = r0.getContext()
            r11 = 0
            java.lang.String r12 = "feed_jump_carousel"
            r15 = 0
            r16 = 232(0xe8, float:3.25E-43)
            r17 = 0
            r9 = r19
            r10 = r2
            r13 = r1
            y42.n.b(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
        L9b:
            java.lang.String r0 = "onClick"
            java.lang.String r1 = "(Landroid/view/View;)V"
            java.lang.String r2 = "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedMusicFollowPatUIC$onBindView$1"
            java.lang.String r3 = "android/view/View$OnClickListener"
            ie0.a.h(r6, r2, r3, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.sd.onClick(android.view.View):void");
    }
}
