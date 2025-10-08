package com.tencent.mm.ui.conversation;

/* loaded from: classes7.dex */
public class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f194978d;

    public n0(q0 q0Var) {
        this.f194978d = q0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0060  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r4 = this;
            com.tencent.mm.ui.conversation.q0 r0 = r4.f194978d
            com.tencent.mm.ui.conversation.r0 r1 = r0.f195108d
            com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI$ConvBoxServiceConversationFmUI r1 = r1.f195162d
            java.lang.String r1 = com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI.access$700(r1)
            boolean r1 = com.tencent.mm.storage.d3.n4(r1)
            if (r1 != 0) goto L89
            com.tencent.mm.ui.conversation.r0 r1 = r0.f195108d
            com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI$ConvBoxServiceConversationFmUI r1 = r1.f195162d
            java.lang.String r1 = com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI.access$700(r1)
            boolean r1 = com.tencent.mm.storage.d3.P3(r1)
            if (r1 == 0) goto L1f
            goto L89
        L1f:
            java.lang.Class<yt.u2> r1 = yt.u2.class
            bv4.m r2 = bv4.n0.c(r1)
            yt.u2 r2 = (yt.u2) r2
            com.tencent.mm.ui.conversation.r0 r3 = r0.f195108d
            com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI$ConvBoxServiceConversationFmUI r3 = r3.f195162d
            java.lang.String r3 = com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI.access$700(r3)
            xt.o r2 = (xt.o) r2
            r2.getClass()
            boolean r2 = bu0.z.i(r3)
            if (r2 != 0) goto L60
            bv4.m r1 = bv4.n0.c(r1)
            yt.u2 r1 = (yt.u2) r1
            com.tencent.mm.ui.conversation.r0 r2 = r0.f195108d
            com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI$ConvBoxServiceConversationFmUI r2 = r2.f195162d
            java.lang.String r2 = com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI.access$700(r2)
            xt.o r1 = (xt.o) r1
            r1.getClass()
            boolean r1 = bu0.z.f(r2)
            if (r1 == 0) goto L54
            goto L60
        L54:
            com.tencent.mm.ui.conversation.r0 r1 = r0.f195108d
            com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI$ConvBoxServiceConversationFmUI r1 = r1.f195162d
            java.lang.String r1 = com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI.access$700(r1)
            nt0.e2.j(r1)
            goto L9e
        L60:
            cu0.g r1 = bu0.x2.Fa()
            com.tencent.mm.ui.conversation.r0 r2 = r0.f195108d
            com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI$ConvBoxServiceConversationFmUI r2 = r2.f195162d
            java.lang.String r2 = com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI.access$700(r2)
            r1.G0(r2)
            java.lang.Class<r53.i3> r1 = r53.i3.class
            wg0.a r1 = rg0.j1.s(r1)
            r53.i3 r1 = (r53.i3) r1
            com.tencent.mm.plugin.messenger.foundation.u1 r1 = (com.tencent.mm.plugin.messenger.foundation.u1) r1
            com.tencent.mm.storage.q3 r1 = r1.ga()
            com.tencent.mm.ui.conversation.r0 r2 = r0.f195108d
            com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI$ConvBoxServiceConversationFmUI r2 = r2.f195162d
            java.lang.String r2 = com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI.access$700(r2)
            r1.k(r2)
            goto L9e
        L89:
            nt0.e r1 = nt0.n8.b()
            com.tencent.mm.storage.o7 r1 = r1.s()
            com.tencent.mm.ui.conversation.r0 r2 = r0.f195108d
            com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI$ConvBoxServiceConversationFmUI r2 = r2.f195162d
            java.lang.String r2 = com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI.access$700(r2)
            com.tencent.mm.storage.q3 r1 = (com.tencent.mm.storage.q3) r1
            r1.n(r2)
        L9e:
            java.lang.Class<iw.j> r1 = iw.j.class
            bv4.m r1 = bv4.n0.c(r1)
            iw.j r1 = (iw.j) r1
            k05.c r1 = (k05.c) r1
            int r1 = r1.da()
            if (r1 != 0) goto Lbd
            nt0.e r1 = nt0.n8.b()
            com.tencent.mm.storage.o7 r1 = r1.s()
            java.lang.String r2 = "conversationboxservice"
            com.tencent.mm.storage.q3 r1 = (com.tencent.mm.storage.q3) r1
            r1.k(r2)
        Lbd:
            java.lang.Class<p90.j> r1 = p90.j.class
            bv4.m r1 = bv4.n0.c(r1)
            p90.j r1 = (p90.j) r1
            com.tencent.mm.ui.conversation.r0 r0 = r0.f195108d
            com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI$ConvBoxServiceConversationFmUI r0 = r0.f195162d
            java.lang.String r0 = com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI.access$700(r0)
            o90.e r1 = (o90.e) r1
            r1.getClass()
            r1 = 14
            com.tencent.mm.modelsimple.h1.L(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.n0.run():void");
    }
}
