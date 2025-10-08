package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes10.dex */
public final class rc extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsHearingAidAudioCardViewManager f151975d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc(SettingsHearingAidAudioCardViewManager settingsHearingAidAudioCardViewManager) {
        super(2);
        this.f151975d = settingsHearingAidAudioCardViewManager;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004a, code lost:
    
        if (r3 == false) goto L24;
     */
    @Override // di5.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
        /*
            r7 = this;
            android.view.View r8 = (android.view.View) r8
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            r9.booleanValue()
            java.lang.String r9 = "view"
            kotlin.jvm.internal.o.g(r8, r9)
            com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidAudioCardViewManager r9 = r7.f151975d
            java.util.ArrayList r0 = r9.f151015i
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
            r2 = r1
        L17:
            boolean r3 = r0.hasNext()
            r4 = 1
            if (r3 == 0) goto L50
            java.lang.Object r3 = r0.next()
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            r5 = r1
        L25:
            int r6 = r3.getChildCount()
            if (r5 >= r6) goto L2d
            r6 = r4
            goto L2e
        L2d:
            r6 = r1
        L2e:
            if (r6 == 0) goto L49
            int r6 = r5 + 1
            android.view.View r5 = r3.getChildAt(r5)
            if (r5 == 0) goto L43
            if (r5 != r8) goto L3c
            r5 = r4
            goto L3d
        L3c:
            r5 = r1
        L3d:
            if (r5 == 0) goto L41
            r3 = r4
            goto L4a
        L41:
            r5 = r6
            goto L25
        L43:
            java.lang.IndexOutOfBoundsException r8 = new java.lang.IndexOutOfBoundsException
            r8.<init>()
            throw r8
        L49:
            r3 = r1
        L4a:
            if (r3 == 0) goto L4d
            goto L51
        L4d:
            int r2 = r2 + 1
            goto L17
        L50:
            r2 = -1
        L51:
            java.util.ArrayList r8 = r9.f151015i
            java.lang.Object r8 = r8.get(r2)
            java.lang.String r0 = "get(...)"
            kotlin.jvm.internal.o.f(r8, r0)
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            g4.u1 r0 = new g4.u1
            r0.<init>(r8)
            com.tencent.mm.plugin.setting.ui.setting.qc r8 = com.tencent.mm.plugin.setting.ui.setting.qc.f151932d
            vk5.l r8 = vk5.d0.o(r0, r8)
            vk5.g r8 = (vk5.g) r8
            vk5.f r0 = new vk5.f
            r0.<init>(r8)
        L70:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L83
            java.lang.Object r2 = r0.next()
            com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidAudioCardView r2 = (com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidAudioCardView) r2
            boolean r2 = r2.getHasPlayed()
            if (r2 != 0) goto L70
            goto L84
        L83:
            r1 = r4
        L84:
            if (r1 == 0) goto La6
            com.tencent.mm.plugin.setting.ui.setting.nc r9 = r9.getPlayFinishedListener()
            if (r9 == 0) goto L91
            com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidTestUI r9 = (com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidTestUI) r9
            r9.N6(r4)
        L91:
            vk5.f r9 = new vk5.f
            r9.<init>(r8)
        L96:
            boolean r8 = r9.hasNext()
            if (r8 == 0) goto La6
            java.lang.Object r8 = r9.next()
            com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidAudioCardView r8 = (com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidAudioCardView) r8
            r8.setBtnEnable(r4)
            goto L96
        La6:
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.rc.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
