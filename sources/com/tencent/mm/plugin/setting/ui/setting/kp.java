package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes15.dex */
public final class kp implements pp4.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SettingsHearingAidInitUI f151755a;

    public kp(SettingsHearingAidInitUI settingsHearingAidInitUI) {
        this.f151755a = settingsHearingAidInitUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    @Override // pp4.b0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onRequestPermissionsResult(int r12, java.lang.String[] r13, int[] r14) {
        /*
            r11 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "onRequestPermissionsResult, requestCode: "
            r0.<init>(r1)
            r0.append(r12)
            java.lang.String r1 = ", permissions: "
            r0.append(r1)
            java.lang.String r1 = "toString(...)"
            r2 = 0
            if (r13 == 0) goto L1e
            java.lang.String r13 = java.util.Arrays.toString(r13)
            kotlin.jvm.internal.o.f(r13, r1)
            goto L1f
        L1e:
            r13 = r2
        L1f:
            r0.append(r13)
            java.lang.String r13 = ", grantResults: "
            r0.append(r13)
            if (r14 == 0) goto L31
            java.lang.String r13 = java.util.Arrays.toString(r14)
            kotlin.jvm.internal.o.f(r13, r1)
            goto L32
        L31:
            r13 = r2
        L32:
            r0.append(r13)
            java.lang.String r13 = r0.toString()
            java.lang.String r0 = "MicroMsg.SettingsHearingAidInitUI"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r13, r2)
            r13 = 80
            if (r12 != r13) goto L8c
            r12 = 0
            if (r14 == 0) goto L4f
            int r13 = r14.length
            r1 = 1
            if (r13 != 0) goto L4b
            r13 = r1
            goto L4c
        L4b:
            r13 = r12
        L4c:
            if (r13 != 0) goto L4f
            goto L50
        L4f:
            r1 = r12
        L50:
            if (r1 != 0) goto L53
            goto L8c
        L53:
            r12 = r14[r12]
            com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidInitUI r3 = r11.f151755a
            if (r12 == 0) goto L89
            java.lang.String r12 = "onRequestPermissionsResult: permission denied"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r12, r2)
            int r12 = com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidInitUI.f151026s
            r12 = 2131769779(0x7f1039b3, float:1.9170842E38)
            java.lang.String r4 = r3.getString(r12)
            r12 = 2131769780(0x7f1039b4, float:1.9170844E38)
            java.lang.String r5 = r3.getString(r12)
            r12 = 2131769778(0x7f1039b2, float:1.917084E38)
            java.lang.String r6 = r3.getString(r12)
            r12 = 2131769738(0x7f10398a, float:1.917076E38)
            java.lang.String r7 = r3.getString(r12)
            r8 = 0
            com.tencent.mm.plugin.setting.ui.setting.lp r9 = new com.tencent.mm.plugin.setting.ui.setting.lp
            r9.<init>(r3)
            com.tencent.mm.plugin.setting.ui.setting.mp r10 = com.tencent.mm.plugin.setting.ui.setting.mp.f151831d
            tw4.e1.B(r3, r4, r5, r6, r7, r8, r9, r10)
            return
        L89:
            com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidInitUI.a(r3)
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.kp.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }
}
