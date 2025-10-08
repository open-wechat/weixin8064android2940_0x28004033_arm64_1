package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public final class ct {

    /* renamed from: a, reason: collision with root package name */
    public static final ct f190774a = new ct();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.tencent.mm.storage.i8 r11, java.lang.Integer r12) {
        /*
            r10 = this;
            java.lang.String r0 = "MicroMsg.DyeingTemplateUtil"
            java.lang.String r1 = "[stateBitsetFormPayReceiptMsgRecord] mark redDot state: "
            java.lang.String r2 = "[stateBitsetFormMsgInfo] mark redDot state: "
            if (r11 == 0) goto Lc2
            if (r12 != 0) goto Lc
            goto Lc2
        Lc:
            int r3 = r12.intValue()
            r4 = 1
            int r3 = r4 << r3
            r5 = 0
            int r6 = r11.f253152p0     // Catch: java.lang.Exception -> Lac
            r6 = r6 | r3
            r11.f253152p0 = r6     // Catch: java.lang.Exception -> Lac
            r11.f253154r = r4     // Catch: java.lang.Exception -> Lac
            java.lang.Class<r53.i3> r7 = r53.i3.class
            wg0.a r7 = rg0.j1.s(r7)     // Catch: java.lang.Exception -> Lac
            r53.i3 r7 = (r53.i3) r7     // Catch: java.lang.Exception -> Lac
            com.tencent.mm.plugin.messenger.foundation.u1 r7 = (com.tencent.mm.plugin.messenger.foundation.u1) r7     // Catch: java.lang.Exception -> Lac
            com.tencent.mm.storage.k8 r7 = r7.Ka()     // Catch: java.lang.Exception -> Lac
            if (r7 == 0) goto L32
            long r8 = r11.getMsgId()     // Catch: java.lang.Exception -> Lac
            r7.vb(r8, r11, r4)     // Catch: java.lang.Exception -> Lac
        L32:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lac
            r4.<init>(r2)     // Catch: java.lang.Exception -> Lac
            r4.append(r12)     // Catch: java.lang.Exception -> Lac
            r2 = 44
            r4.append(r2)     // Catch: java.lang.Exception -> Lac
            r4.append(r6)     // Catch: java.lang.Exception -> Lac
            java.lang.String r2 = r4.toString()     // Catch: java.lang.Exception -> Lac
            com.tencent.mm.sdk.platformtools.m2.j(r0, r2, r5)     // Catch: java.lang.Exception -> Lac
            com.tencent.wcdb.core.Table r2 = t13.b.f360232a     // Catch: java.lang.Exception -> Lac
            long r7 = r11.getMsgId()     // Catch: java.lang.Exception -> Lac
            java.lang.Long r2 = java.lang.Long.valueOf(r7)     // Catch: java.lang.Exception -> Lac
            com.tencent.wcdb.core.Table r4 = t13.b.f360232a     // Catch: java.lang.Exception -> Lac
            if (r2 == 0) goto L64
            long r7 = r2.longValue()     // Catch: java.lang.Exception -> Lac
            com.tencent.wcdb.orm.Field r2 = da5.i.f209657c     // Catch: java.lang.Exception -> Lac
            if (r2 == 0) goto L64
            com.tencent.wcdb.winq.Expression r2 = r2.eq(r7)     // Catch: java.lang.Exception -> Lac
            goto L65
        L64:
            r2 = r5
        L65:
            java.lang.Object r2 = r4.getFirstObject(r2)     // Catch: java.lang.Exception -> Lac
            da5.t r2 = (da5.t) r2     // Catch: java.lang.Exception -> Lac
            if (r2 != 0) goto L8c
            da5.t r12 = new da5.t     // Catch: java.lang.Exception -> Lac
            r12.<init>()     // Catch: java.lang.Exception -> Lac
            long r1 = r11.getMsgId()     // Catch: java.lang.Exception -> Lac
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Exception -> Lac
            r12.f209738a = r1     // Catch: java.lang.Exception -> Lac
            long r1 = r11.P0()     // Catch: java.lang.Exception -> Lac
            java.lang.Long r11 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Exception -> Lac
            r12.f209739b = r11     // Catch: java.lang.Exception -> Lac
            r12.f209740c = r6     // Catch: java.lang.Exception -> Lac
            r4.insertOrReplaceObject(r12)     // Catch: java.lang.Exception -> Lac
            goto Lc2
        L8c:
            int r11 = r2.f209740c     // Catch: java.lang.Exception -> Lac
            r11 = r11 | r3
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lac
            r3.<init>(r1)     // Catch: java.lang.Exception -> Lac
            r3.append(r12)     // Catch: java.lang.Exception -> Lac
            java.lang.String r12 = ", "
            r3.append(r12)     // Catch: java.lang.Exception -> Lac
            r3.append(r11)     // Catch: java.lang.Exception -> Lac
            java.lang.String r12 = r3.toString()     // Catch: java.lang.Exception -> Lac
            com.tencent.mm.sdk.platformtools.m2.j(r0, r12, r5)     // Catch: java.lang.Exception -> Lac
            r2.f209740c = r11     // Catch: java.lang.Exception -> Lac
            r4.insertOrReplaceObject(r2)     // Catch: java.lang.Exception -> Lac
            goto Lc2
        Lac:
            r11 = move-exception
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r1 = "[markRedDotState] db action failed: "
            r12.<init>(r1)
            java.lang.String r11 = r11.getMessage()
            r12.append(r11)
            java.lang.String r11 = r12.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r11, r5)
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.ct.a(com.tencent.mm.storage.i8, java.lang.Integer):void");
    }
}
