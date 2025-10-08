package com.tencent.mm.ui.conversation;

/* loaded from: classes7.dex */
public class c7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d7 f194712d;

    public c7(d7 d7Var) {
        this.f194712d = d7Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0064  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r8 = this;
            r0 = 0
            com.tencent.mm.ui.LauncherUI r1 = com.tencent.mm.ui.LauncherUI.getInstance()     // Catch: java.lang.Exception -> Ld
            com.tencent.mm.ui.MainTabUI r1 = r1.V6()     // Catch: java.lang.Exception -> Ld
            r1.n()     // Catch: java.lang.Exception -> Ld
            goto L17
        Ld:
            r1 = move-exception
            java.lang.String r2 = "report unread"
            java.lang.Object[] r3 = new java.lang.Object[r0]
            java.lang.String r4 = "MicroMsg.MainUI"
            com.tencent.mm.sdk.platformtools.m2.n(r4, r1, r2, r3)
        L17:
            com.tencent.mm.ui.conversation.d7 r1 = r8.f194712d
            com.tencent.mm.ui.conversation.MainUI r2 = r1.f194742a
            com.tencent.mm.ui.conversation.r3 r3 = r2.f194440v
            int r3 = r3.getCount()
            r4 = 8
            if (r3 > 0) goto L6e
            com.tencent.mm.ui.conversation.q r3 = r2.f194441w
            android.content.Context r5 = r3.f195102o
            if (r5 != 0) goto L2c
            goto L61
        L2c:
            int r5 = r3.hashCode()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r6 = "MicroMsg.BannerHelper"
            java.lang.String r7 = "checkBannerEmpyt %d"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r7, r5)
            java.util.List r5 = r3.f195094d
            boolean r5 = r3.d(r5, r0)
            if (r5 != 0) goto L61
            java.util.List r5 = r3.f195095e
            boolean r5 = r3.d(r5, r0)
            if (r5 != 0) goto L61
            java.util.List r5 = r3.f195096f
            boolean r5 = r3.d(r5, r0)
            if (r5 != 0) goto L61
            java.util.List r5 = r3.f195097g
            boolean r3 = r3.d(r5, r0)
            if (r3 != 0) goto L61
            r3 = 1
            goto L62
        L61:
            r3 = r0
        L62:
            if (r3 == 0) goto L6e
            android.widget.TextView r3 = r2.f194438t
            r3.setVisibility(r0)
            com.tencent.mm.ui.conversation.ConversationListView r3 = r2.f194433o
            r3.setVisibility(r4)
        L6e:
            com.tencent.mm.ui.conversation.ConversationListView r3 = r2.f194433o
            r3.setVisibility(r0)
            android.widget.TextView r2 = r2.f194438t
            r2.setVisibility(r4)
            com.tencent.mm.ui.conversation.MainUI r2 = r1.f194742a
            com.tencent.mm.ui.conversation.r3 r2 = r2.f194440v
            int r2 = r2.getCount()
            if (r2 > 0) goto Lf1
            com.tencent.mm.ui.conversation.MainUI r2 = r1.f194742a
            com.tencent.mm.ui.conversation.ConversationListView r2 = r2.f194433o
            if (r2 == 0) goto Lf1
            boolean r3 = r2.f194389x
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "MicroMsg.ConversationListView"
            java.lang.String r5 = "refreshFooter mHeaderOpen: %b"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r5, r3)
            boolean r3 = r2.f194389x
            if (r3 != 0) goto Lf1
            r2.g(r0)
            android.view.View r3 = r2.T
            if (r3 == 0) goto Lb6
            android.content.Context r4 = r2.getContext()
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2131099660(0x7f06000c, float:1.781168E38)
            int r4 = r4.getColor(r5)
            r3.setBackgroundColor(r4)
        Lb6:
            boolean r3 = com.tencent.mm.ui.oj.C()
            r4 = 1065353216(0x3f800000, float:1.0)
            if (r3 == 0) goto Ld8
            android.content.res.Resources r3 = r2.getResources()
            r5 = 2131100780(0x7f06046c, float:1.7813951E38)
            int r3 = r3.getColor(r5)
            android.content.res.Resources r5 = r2.getResources()
            r6 = 2131100363(0x7f0602cb, float:1.7813105E38)
            int r5 = r5.getColor(r6)
            r2.x(r4, r3, r5)
            goto Lf1
        Ld8:
            android.content.res.Resources r3 = r2.getResources()
            r5 = 2131101905(0x7f0608d1, float:1.7816233E38)
            int r3 = r3.getColor(r5)
            android.content.res.Resources r5 = r2.getResources()
            r6 = 2131100362(0x7f0602ca, float:1.7813103E38)
            int r5 = r5.getColor(r6)
            r2.x(r4, r3, r5)
        Lf1:
            com.tencent.mm.ui.conversation.MainUI r2 = r1.f194742a
            com.tencent.mm.ui.conversation.q r2 = r2.f194441w
            r2.h()
            com.tencent.mm.ui.conversation.MainUI r1 = r1.f194742a
            com.tencent.mm.ui.conversation.o5 r1 = r1.f194442x
            r1.B(r0)
            r0 = 12
            com.tencent.mm.plugin.report.service.f0.b(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.c7.run():void");
    }
}
