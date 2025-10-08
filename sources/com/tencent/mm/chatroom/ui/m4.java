package com.tencent.mm.chatroom.ui;

import android.text.TextUtils;
import android.text.TextWatcher;

/* loaded from: classes.dex */
public class m4 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ ModRemarkRoomNameUI f61380d;

    public m4(ModRemarkRoomNameUI modRemarkRoomNameUI) {
        this.f61380d = modRemarkRoomNameUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x006b  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void afterTextChanged(android.text.Editable r8) {
        /*
            r7 = this;
            com.tencent.mm.chatroom.ui.ModRemarkRoomNameUI r8 = r7.f61380d
            android.widget.Button r0 = r8.f60890i
            com.tencent.mm.ui.base.MMClearEditText r1 = r8.f60886e
            android.text.Editable r1 = r1.getText()
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.trim()
            java.lang.String r2 = r8.f60896r
            boolean r2 = r1.equals(r2)
            r3 = 0
            if (r2 == 0) goto L24
            r8 = 0
            java.lang.String r1 = "MicroMsg.RemarkRoomNameUI"
            java.lang.String r2 = "new name equals old name"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r8)
            goto L84
        L24:
            java.lang.String r2 = ho.c.f()
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            r5 = 8
            if (r4 != 0) goto L6b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = ".*["
            r4.<init>(r6)
            r4.append(r2)
            java.lang.String r6 = "].*"
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            boolean r1 = r1.matches(r4)
            if (r1 == 0) goto L6b
            r1 = 2131769884(0x7f103a1c, float:1.9171055E38)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r1 = r8.getString(r1, r2)
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r2 == 0) goto L60
            android.widget.TextView r8 = r8.f60891m
            r8.setVisibility(r5)
            goto L84
        L60:
            android.widget.TextView r2 = r8.f60891m
            r2.setVisibility(r3)
            android.widget.TextView r8 = r8.f60891m
            r8.setText(r1)
            goto L84
        L6b:
            java.lang.String r1 = ""
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r2 == 0) goto L79
            android.widget.TextView r8 = r8.f60891m
            r8.setVisibility(r5)
            goto L83
        L79:
            android.widget.TextView r2 = r8.f60891m
            r2.setVisibility(r3)
            android.widget.TextView r8 = r8.f60891m
            r8.setText(r1)
        L83:
            r3 = 1
        L84:
            r0.setEnabled(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.chatroom.ui.m4.afterTextChanged(android.text.Editable):void");
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        int length = charSequence.length();
        ModRemarkRoomNameUI modRemarkRoomNameUI = this.f61380d;
        if (length > 0) {
            modRemarkRoomNameUI.f60886e.setEllipsize(null);
        } else {
            modRemarkRoomNameUI.f60886e.setEllipsize(TextUtils.TruncateAt.END);
        }
        boolean z16 = charSequence.length() > 0;
        int i19 = ModRemarkRoomNameUI.f60885s;
        modRemarkRoomNameUI.K6(z16);
    }
}
