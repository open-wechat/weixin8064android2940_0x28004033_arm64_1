package com.tencent.mm.plugin.announcement;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class d0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RoomCardUI f70348d;

    public d0(RoomCardUI roomCardUI) {
        this.f70348d = roomCardUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0080  */
    @Override // android.view.MenuItem.OnMenuItemClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onMenuItemClick(android.view.MenuItem r7) {
        /*
            r6 = this;
            java.lang.CharSequence r7 = r7.getTitle()
            com.tencent.mm.plugin.announcement.RoomCardUI r0 = r6.f70348d
            r1 = 2131756132(0x7f100464, float:1.9143163E38)
            java.lang.String r2 = r0.getString(r1)
            boolean r7 = r7.equals(r2)
            r2 = 1
            if (r7 == 0) goto Ld2
            r0.hideVKB()
            com.tencent.mm.ui.widget.MMEditText r7 = r0.f70330q
            r7.clearFocus()
            boolean r7 = r0.O6()
            r1 = 5
            if (r7 != 0) goto L28
            r0.M6()
            goto Lce
        L28:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            com.tencent.mm.ui.widget.MMEditText r3 = r0.f70330q
            android.text.Editable r3 = r3.getText()
            java.lang.String r3 = r3.toString()
            r7.append(r3)
            java.lang.String r3 = ""
            r7.append(r3)
            java.lang.String r7 = r7.toString()
            java.lang.String r3 = ho.c.f()
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r4 != 0) goto L80
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = ".*["
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r5 = "].*"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            boolean r7 = r7.matches(r4)
            if (r7 == 0) goto L80
            androidx.appcompat.app.AppCompatActivity r7 = r0.getContext()
            r4 = 2131769884(0x7f103a1c, float:1.9171055E38)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r3 = r0.getString(r4, r3)
            r4 = 2131756318(0x7f10051e, float:1.914354E38)
            java.lang.String r4 = r0.getString(r4)
            tw4.e1.r(r7, r3, r4)
            goto Lce
        L80:
            r0.showVKB()
            com.tencent.mm.ui.widget.MMEditText r7 = r0.f70330q
            android.text.Editable r7 = r7.getText()
            java.lang.String r7 = r7.toString()
            boolean r7 = com.tencent.mm.sdk.platformtools.x8.K0(r7)
            if (r7 == 0) goto L9b
            r7 = 2131777688(0x7f105898, float:1.9186884E38)
            r3 = 2131777687(0x7f105897, float:1.9186882E38)
            r4 = r1
            goto La2
        L9b:
            r7 = 2131772663(0x7f1044f7, float:1.9176692E38)
            r3 = 2131772665(0x7f1044f9, float:1.9176696E38)
            r4 = 6
        La2:
            com.tencent.mm.ui.widget.dialog.r1 r5 = new com.tencent.mm.ui.widget.dialog.r1
            r5.<init>(r0)
            java.lang.String r7 = r0.getString(r7)
            r5.g(r7)
            r5.m(r3)
            com.tencent.mm.plugin.announcement.z r7 = new com.tencent.mm.plugin.announcement.z
            r7.<init>(r0, r4)
            r5.l(r7)
            r7 = 2131772664(0x7f1044f8, float:1.9176694E38)
            java.lang.String r7 = r0.getString(r7)
            r5.j(r7)
            com.tencent.mm.plugin.announcement.y r7 = new com.tencent.mm.plugin.announcement.y
            r7.<init>(r0, r4)
            r5.i(r7)
            r5.o()
        Lce:
            com.tencent.mm.plugin.announcement.RoomCardUI.K6(r0, r1)
            return r2
        Ld2:
            com.tencent.mm.ui.widget.MMEditText r7 = r0.f70330q
            r7.setEnabled(r2)
            com.tencent.mm.ui.widget.MMEditText r7 = r0.f70330q
            r7.setFocusableInTouchMode(r2)
            com.tencent.mm.ui.widget.MMEditText r7 = r0.f70330q
            r7.setFocusable(r2)
            com.tencent.mm.ui.widget.MMEditText r7 = r0.f70330q
            r7.setCursorVisible(r2)
            java.lang.String r7 = r0.getString(r1)
            r1 = 0
            r0.updateOptionMenuText(r1, r7)
            com.tencent.mm.ui.xa r7 = com.tencent.mm.ui.xa.GREEN
            r0.updateOptionMenuStyle(r1, r7)
            r0.enableOptionMenu(r1)
            com.tencent.mm.ui.widget.MMEditText r7 = r0.f70330q
            r7.requestFocus()
            com.tencent.mm.ui.widget.MMEditText r7 = r0.f70330q
            android.text.Editable r1 = r7.getText()
            java.lang.String r1 = r1.toString()
            int r1 = r1.length()
            r7.setSelection(r1)
            r0.showVKB()
            r7 = 3
            com.tencent.mm.plugin.announcement.RoomCardUI.K6(r0, r7)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.announcement.d0.onMenuItemClick(android.view.MenuItem):boolean");
    }
}
