package com.tencent.mm.plugin.setting.ui.setting;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes.dex */
public class ha implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ SettingsCreateAliasUI f151633d;

    public ha(SettingsCreateAliasUI settingsCreateAliasUI) {
        this.f151633d = settingsCreateAliasUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0094  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onTextChanged(java.lang.CharSequence r5, int r6, int r7, int r8) {
        /*
            r4 = this;
            com.tencent.mm.plugin.setting.ui.setting.SettingsCreateAliasUI r6 = r4.f151633d
            r6.getClass()
            int r7 = r5.length()
            r8 = 1
            r0 = 0
            r1 = 6
            r2 = 2131778676(0x7f105c74, float:1.9188888E38)
            if (r7 < r1) goto L79
            int r7 = r5.length()
            r1 = 20
            if (r7 <= r1) goto L1a
            goto L79
        L1a:
            char r7 = r5.charAt(r0)
            boolean r7 = com.tencent.mm.sdk.platformtools.x8.x0(r7)
            if (r7 != 0) goto L2c
            r7 = 2131778674(0x7f105c72, float:1.9188883E38)
            java.lang.String r7 = r6.getString(r7)
            goto L7d
        L2c:
            int r7 = r5.length()
            int r7 = r7 - r8
        L31:
            if (r7 <= 0) goto L70
            char r1 = r5.charAt(r7)
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.y0(r1)
            if (r3 != 0) goto L6d
            r3 = 45
            if (r1 == r3) goto L6d
            r3 = 95
            if (r1 == r3) goto L6d
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.O0(r1)
            if (r3 == 0) goto L4c
            goto L6d
        L4c:
            boolean r7 = java.lang.Character.isSpace(r1)
            if (r7 == 0) goto L5a
            r7 = 2131778673(0x7f105c71, float:1.9188881E38)
            java.lang.String r7 = r6.getString(r7)
            goto L7d
        L5a:
            boolean r7 = com.tencent.mm.sdk.platformtools.x8.z0(r1)
            if (r7 == 0) goto L68
            r7 = 2131778671(0x7f105c6f, float:1.9188877E38)
            java.lang.String r7 = r6.getString(r7)
            goto L7d
        L68:
            java.lang.String r7 = r6.getString(r2)
            goto L7d
        L6d:
            int r7 = r7 + (-1)
            goto L31
        L70:
            r7 = 2131771902(0x7f1041fe, float:1.9175148E38)
            java.lang.String r7 = r6.getString(r7)
            r1 = r8
            goto L7e
        L79:
            java.lang.String r7 = r6.getString(r2)
        L7d:
            r1 = r0
        L7e:
            if (r1 == 0) goto L94
            r6.enableOptionMenu(r8)
            android.widget.TextView r8 = r6.f150982p
            android.content.res.Resources r0 = r6.getResources()
            r1 = 2131101427(0x7f0606f3, float:1.7815263E38)
            android.content.res.ColorStateList r0 = r0.getColorStateList(r1)
            r8.setTextColor(r0)
            goto La7
        L94:
            r6.enableOptionMenu(r0)
            android.widget.TextView r8 = r6.f150982p
            android.content.res.Resources r0 = r6.getResources()
            r1 = 2131102122(0x7f0609aa, float:1.7816673E38)
            android.content.res.ColorStateList r0 = r0.getColorStateList(r1)
            r8.setTextColor(r0)
        La7:
            android.widget.TextView r8 = r6.f150982p
            r8.setText(r7)
            android.widget.TextView r7 = r6.f150981o
            r8 = 2131755471(0x7f1001cf, float:1.9141822E38)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r5 = r6.getString(r8, r5)
            r7.setText(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.ha.onTextChanged(java.lang.CharSequence, int, int, int):void");
    }
}
