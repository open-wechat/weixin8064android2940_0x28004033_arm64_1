package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;

/* loaded from: classes2.dex */
public final class m8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f117121d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b32.s1 f117122e;

    public m8(lb lbVar, b32.s1 s1Var) {
        this.f117121d = lbVar;
        this.f117122e = s1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0097  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onClick(android.view.View r15) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            r14 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleNickname$1"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r15)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r14
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            fk2.p5 r6 = fk2.p5.f230556a
            com.tencent.mm.plugin.finder.profile.uic.lb r15 = r14.f117121d
            wq4.al2 r7 = r15.getContextObj()
            java.lang.String r8 = "link_halfscreen_profile_avatar_profile"
            r9 = 1
            r10 = 0
            r11 = 0
            r12 = 24
            r13 = 0
            fk2.p5.e(r6, r7, r8, r9, r10, r11, r12, r13)
            com.tencent.mm.plugin.finder.storage.a20 r0 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            oh5.g r0 = com.tencent.mm.plugin.finder.storage.a20.A7
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            o32.g r0 = (o32.g) r0
            java.lang.Object r0 = r0.p()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L9e
            androidx.appcompat.app.AppCompatActivity r0 = r15.getActivity()
            boolean r1 = r0 instanceof com.tencent.mm.ui.vas.VASActivity
            r2 = 0
            if (r1 == 0) goto L53
            com.tencent.mm.ui.vas.VASActivity r0 = (com.tencent.mm.ui.vas.VASActivity) r0
            goto L54
        L53:
            r0 = r2
        L54:
            if (r0 == 0) goto L94
            android.app.Activity r0 = r0.getParentActivity()
            if (r0 == 0) goto L94
            d05.z r1 = d05.z.f207384a
            boolean r3 = r0 instanceof androidx.appcompat.app.AppCompatActivity
            if (r3 == 0) goto L88
            androidx.appcompat.app.AppCompatActivity r0 = (androidx.appcompat.app.AppCompatActivity) r0
            d05.v r0 = r1.a(r0)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.FinderProfileDrawerUIC> r1 = com.tencent.mm.plugin.finder.viewmodel.component.FinderProfileDrawerUIC.class
            d05.b0 r0 = r0.e(r1)
            com.tencent.mm.plugin.finder.viewmodel.component.FinderProfileDrawerUIC r0 = (com.tencent.mm.plugin.finder.viewmodel.component.FinderProfileDrawerUIC) r0
            if (r0 == 0) goto L94
            bo2.q r3 = r0.f125610f
            if (r3 == 0) goto L94
            r4 = 0
            r5 = 0
            r6 = 0
            com.tencent.mm.plugin.finder.profile.uic.l8 r7 = new com.tencent.mm.plugin.finder.profile.uic.l8
            b32.s1 r0 = r14.f117122e
            r7.<init>(r15, r0)
            r8 = 7
            r9 = 0
            com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout.b(r3, r4, r5, r6, r7, r8, r9)
            oh5.f0 r15 = oh5.f0.f319900a
            goto L95
        L88:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r15.<init>(r0)
            throw r15
        L94:
            r15 = r2
        L95:
            if (r15 != 0) goto L9e
            java.lang.String r15 = "Finder.FinderProfileHeaderUIC"
            java.lang.String r0 = "Skip clicking on nickname since there is no parent activity (Jumping to profile needs profile drawer)"
            com.tencent.mm.sdk.platformtools.m2.j(r15, r0, r2)
        L9e:
            java.lang.String r15 = "onClick"
            java.lang.String r0 = "(Landroid/view/View;)V"
            java.lang.String r1 = "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleNickname$1"
            java.lang.String r2 = "android/view/View$OnClickListener"
            ie0.a.h(r14, r1, r2, r15, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.uic.m8.onClick(android.view.View):void");
    }
}
