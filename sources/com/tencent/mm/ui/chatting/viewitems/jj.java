package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public class jj implements mw0.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f191579a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f191580b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f191581c;

    public jj(ChattingItemDyeingTemplate chattingItemDyeingTemplate, boolean z16, boolean z17) {
        this.f191581c = chattingItemDyeingTemplate;
        this.f191579a = z16;
        this.f191580b = z17;
    }

    @Override // mw0.g
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemDyeingTemplate", "onSubscribeMsgStateChang onError", null);
        nx4.c cVar = this.f191581c.f190419s;
        if (cVar != null) {
            cVar.G();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00a4  */
    @Override // mw0.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(java.lang.String r8, mw0.h r9) {
        /*
            r7 = this;
            boolean r8 = r9.f307367a
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            boolean r0 = r9.f307368b
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r1 = r9.f307370d
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            boolean r9 = r9.f307372f
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            java.lang.Object[] r8 = new java.lang.Object[]{r8, r0, r1, r9}
            java.lang.String r9 = "MicroMsg.ChattingItemDyeingTemplate"
            java.lang.String r0 = "onSubscribeMsgStateChang onFinish isSubscribed: %b, switchOpen: %b, isAcceptWithAudio: %b, isAcceptWithForceNotify: %b"
            com.tencent.mm.sdk.platformtools.m2.j(r9, r0, r8)
            boolean r8 = r7.f191579a
            if (r8 == 0) goto Lbd
            com.tencent.mm.ui.chatting.viewitems.ChattingItemDyeingTemplate r8 = r7.f191581c
            boolean r9 = r7.f191580b
            r0 = 0
            if (r9 == 0) goto La4
            nx4.c r1 = r8.f190419s
            com.tencent.mm.ui.chatting.manager.i r1 = r1.f315255c
            java.lang.Class<hx4.a0> r2 = hx4.a0.class
            ym.e r1 = r1.a(r2)
            hx4.a0 r1 = (hx4.a0) r1
            com.tencent.mm.ui.chatting.component.l6 r1 = (com.tencent.mm.ui.chatting.component.l6) r1
            nx4.c r2 = r1.f186947d
            android.app.Activity r2 = r2.g()
            if (r2 != 0) goto L45
            goto La4
        L45:
            com.tencent.mm.sdk.platformtools.r4 r2 = com.tencent.mm.sdk.platformtools.r4.G()
            java.lang.String r3 = "appbrand_subscribe_msg_force_notify_template_show_guide"
            boolean r2 = r2.getBoolean(r3, r0)
            if (r2 != 0) goto La4
            wd1.c0 r2 = new wd1.c0
            nx4.c r4 = r1.f186947d
            android.app.Activity r4 = r4.g()
            r5 = 0
            r2.<init>(r4, r5)
            uw0.c0 r4 = new uw0.c0
            nx4.c r5 = r1.f186947d
            android.app.Activity r5 = r5.g()
            r4.<init>(r5)
            tw4.d5 r5 = new tw4.d5
            r5.<init>(r2)
            r1.f187726t = r5
            r6 = -1
            r5.setWidth(r6)
            tw4.d5 r5 = r1.f187726t
            r5.setHeight(r6)
            com.tencent.mm.ui.chatting.component.l6$$a r5 = new com.tencent.mm.ui.chatting.component.l6$$a
            r5.<init>()
            r4.f376300g = r5
            r2.b(r4)
            tw4.d5 r2 = r1.f187726t
            nx4.c r1 = r1.f186947d
            android.app.Activity r1 = r1.g()
            android.view.Window r1 = r1.getWindow()
            android.view.View r1 = r1.getDecorView()
            android.view.View r1 = r1.getRootView()
            r4 = 48
            r2.showAtLocation(r1, r4, r0, r0)
            com.tencent.mm.sdk.platformtools.r4 r1 = com.tencent.mm.sdk.platformtools.r4.G()
            r2 = 1
            r1.putBoolean(r3, r2)
            goto La5
        La4:
            r2 = r0
        La5:
            if (r2 != 0) goto Lbd
            if (r9 == 0) goto Lad
            r9 = 2131772813(0x7f10458d, float:1.9176996E38)
            goto Lb0
        Lad:
            r9 = 2131772812(0x7f10458c, float:1.9176994E38)
        Lb0:
            nx4.c r8 = r8.f190419s
            android.app.Activity r8 = r8.g()
            android.widget.Toast r8 = tw4.u7.makeText(r8, r9, r0)
            r8.show()
        Lbd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.jj.b(java.lang.String, mw0.h):void");
    }
}
