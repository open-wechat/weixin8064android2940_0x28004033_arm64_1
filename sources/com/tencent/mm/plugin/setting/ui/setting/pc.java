package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes10.dex */
public final class pc extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsHearingAidAudioCardViewManager f151904d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc(SettingsHearingAidAudioCardViewManager settingsHearingAidAudioCardViewManager) {
        super(3);
        this.f151904d = settingsHearingAidAudioCardViewManager;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0051, code lost:
    
        if (r4 == false) goto L24;
     */
    @Override // di5.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10, java.lang.Object r11) throws java.lang.IllegalStateException, java.io.IOException, java.lang.IllegalArgumentException {
        /*
            r8 = this;
            android.view.View r9 = (android.view.View) r9
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            java.lang.String r0 = "view"
            kotlin.jvm.internal.o.g(r9, r0)
            com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidAudioCardViewManager r0 = r8.f151904d
            java.util.ArrayList r1 = r0.f151015i
            java.util.Iterator r1 = r1.iterator()
            r2 = 0
            r3 = r2
        L1e:
            boolean r4 = r1.hasNext()
            r5 = 1
            if (r4 == 0) goto L57
            java.lang.Object r4 = r1.next()
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            r6 = r2
        L2c:
            int r7 = r4.getChildCount()
            if (r6 >= r7) goto L34
            r7 = r5
            goto L35
        L34:
            r7 = r2
        L35:
            if (r7 == 0) goto L50
            int r7 = r6 + 1
            android.view.View r6 = r4.getChildAt(r6)
            if (r6 == 0) goto L4a
            if (r6 != r9) goto L43
            r6 = r5
            goto L44
        L43:
            r6 = r2
        L44:
            if (r6 == 0) goto L48
            r4 = r5
            goto L51
        L48:
            r6 = r7
            goto L2c
        L4a:
            java.lang.IndexOutOfBoundsException r9 = new java.lang.IndexOutOfBoundsException
            r9.<init>()
            throw r9
        L50:
            r4 = r2
        L51:
            if (r4 == 0) goto L54
            goto L58
        L54:
            int r3 = r3 + 1
            goto L1e
        L57:
            r3 = -1
        L58:
            java.util.ArrayList r1 = r0.f151015i
            java.lang.Object r1 = r1.get(r3)
            java.lang.String r3 = "get(...)"
            kotlin.jvm.internal.o.f(r1, r3)
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            g4.u1 r3 = new g4.u1
            r3.<init>(r1)
            com.tencent.mm.plugin.setting.ui.setting.oc r1 = com.tencent.mm.plugin.setting.ui.setting.oc.f151875d
            vk5.l r1 = vk5.d0.o(r3, r1)
            if (r11 == 0) goto L74
            r0.f151012f = r2
        L74:
            if (r10 == 0) goto L97
            vk5.g r1 = (vk5.g) r1
            vk5.f r10 = new vk5.f
            r10.<init>(r1)
        L7d:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto Lc1
            java.lang.Object r11 = r10.next()
            com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidAudioCardView r11 = (com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidAudioCardView) r11
            boolean r0 = kotlin.jvm.internal.o.b(r11, r9)
            if (r0 != 0) goto L7d
            boolean r0 = r11.isPlaying
            if (r0 == 0) goto L7d
            r11.b(r2)
            goto L7d
        L97:
            boolean r9 = r0.f151012f
            if (r9 == 0) goto Lc1
            vk5.g r1 = (vk5.g) r1
            vk5.f r9 = new vk5.f
            r9.<init>(r1)
        La2:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto Lb7
            java.lang.Object r10 = r9.next()
            r11 = r10
            com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidAudioCardView r11 = (com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidAudioCardView) r11
            boolean r11 = r11.getHasPlayed()
            r11 = r11 ^ r5
            if (r11 == 0) goto La2
            goto Lb8
        Lb7:
            r10 = 0
        Lb8:
            com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidAudioCardView r10 = (com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidAudioCardView) r10
            if (r10 == 0) goto Lc1
            int r9 = com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidAudioCardView.f150995u
            r10.a(r2)
        Lc1:
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.pc.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
