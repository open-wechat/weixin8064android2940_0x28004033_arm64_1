package com.tencent.mm.plugin.announcement;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class g implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ChatroomNoticeUI f70353d;

    public g(ChatroomNoticeUI chatroomNoticeUI) {
        this.f70353d = chatroomNoticeUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x006f  */
    @Override // android.view.MenuItem.OnMenuItemClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onMenuItemClick(android.view.MenuItem r7) {
        /*
            r6 = this;
            java.lang.CharSequence r7 = r7.getTitle()
            com.tencent.mm.plugin.announcement.ChatroomNoticeUI r0 = r6.f70353d
            r1 = 2131756132(0x7f100464, float:1.9143163E38)
            java.lang.String r1 = r0.getString(r1)
            boolean r7 = r7.equals(r1)
            r1 = 1
            if (r7 == 0) goto La6
            r0.hideVKB()
            boolean r7 = r0.Z
            r2 = 5
            if (r7 != 0) goto L37
            android.content.Intent r7 = new android.content.Intent
            r7.<init>()
            java.lang.String r3 = "room_name"
            java.lang.String r4 = r0.M
            r7.putExtra(r3, r4)
            java.lang.String r3 = "room_notice"
            java.lang.String r4 = r0.S
            r7.putExtra(r3, r4)
            r3 = -1
            r0.setResult(r3, r7)
            r0.finish()
            goto La2
        L37:
            r0.hideVKB()
            vp1.d r7 = vp1.d.q()
            int r7 = r7.B()
            if (r7 != 0) goto L45
            goto L62
        L45:
            if (r7 != r1) goto L64
            vp1.d r3 = vp1.d.q()
            int r7 = r7 - r1
            qp1.a r7 = r3.l(r7)
            boolean r3 = r7 instanceof qp1.f
            if (r3 == 0) goto L64
            qp1.f r7 = (qp1.f) r7
            java.lang.String r7 = r7.f338724s
            java.lang.String r7 = r7.trim()
            boolean r7 = com.tencent.mm.sdk.platformtools.x8.K0(r7)
            if (r7 == 0) goto L64
        L62:
            r7 = r1
            goto L65
        L64:
            r7 = 0
        L65:
            if (r7 == 0) goto L6f
            r7 = 2131777688(0x7f105898, float:1.9186884E38)
            r3 = 2131777687(0x7f105897, float:1.9186882E38)
            r4 = r2
            goto L76
        L6f:
            r7 = 2131772663(0x7f1044f7, float:1.9176692E38)
            r3 = 2131772665(0x7f1044f9, float:1.9176696E38)
            r4 = 6
        L76:
            com.tencent.mm.ui.widget.dialog.r1 r5 = new com.tencent.mm.ui.widget.dialog.r1
            r5.<init>(r0)
            java.lang.String r7 = r0.getString(r7)
            r5.g(r7)
            r5.m(r3)
            com.tencent.mm.plugin.announcement.d r7 = new com.tencent.mm.plugin.announcement.d
            r7.<init>(r0, r4)
            r5.l(r7)
            r7 = 2131772664(0x7f1044f8, float:1.9176694E38)
            java.lang.String r7 = r0.getString(r7)
            r5.j(r7)
            com.tencent.mm.plugin.announcement.b r7 = new com.tencent.mm.plugin.announcement.b
            r7.<init>(r0, r4)
            r5.i(r7)
            r5.o()
        La2:
            r0.j7(r2)
            return r1
        La6:
            com.tencent.mm.plugin.announcement.ChatroomNoticeUI.e7(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.announcement.g.onMenuItemClick(android.view.MenuItem):boolean");
    }
}
