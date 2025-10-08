package com.tencent.mm.plugin.card.ui;

import android.os.MessageQueue;

/* loaded from: classes13.dex */
public class n2 implements MessageQueue.IdleHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardHomePageUI f89711d;

    public n2(CardHomePageUI cardHomePageUI) {
        this.f89711d = cardHomePageUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a7  */
    @Override // android.os.MessageQueue.IdleHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean queueIdle() {
        /*
            r9 = this;
            com.tencent.mm.plugin.card.ui.CardHomePageUI r0 = r9.f89711d
            nm1.f r1 = r0.A
            r2 = 0
            if (r1 == 0) goto Lb2
            r1.getClass()
            rg0.b0 r1 = rg0.j1.u()
            com.tencent.mm.storage.r2 r1 = r1.d()
            com.tencent.mm.storage.y2 r3 = com.tencent.mm.storage.y2.USERINFO_CARD_HAS_UPDATE_CARD_TYPE_INT_SYNC
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            java.lang.Object r1 = r1.m(r3, r4)
            java.lang.Integer r1 = (java.lang.Integer) r1
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L2b
            int r1 = r1.intValue()
            if (r1 != r5) goto L2b
        L28:
            r5 = r2
            goto La5
        L2b:
            rg0.b0 r1 = rg0.j1.u()
            com.tencent.mm.storage.r2 r1 = r1.d()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            r1.x(r3, r6)
            gm1.e r1 = gm1.t0.Ka()
            gm1.r r3 = gm1.r.NORMAL_TYPE
            android.database.Cursor r1 = r1.x0(r3)
            java.lang.String r3 = "MicroMsg.ShareCardDataMgr"
            if (r1 == 0) goto L99
            int r6 = r1.getCount()
            if (r6 <= 0) goto L99
            r1.moveToFirst()
        L51:
            boolean r6 = r1.isAfterLast()
            if (r6 != 0) goto L95
            com.tencent.mm.plugin.card.model.CardInfo r6 = new com.tencent.mm.plugin.card.model.CardInfo
            r6.<init>()
            r6.convertFrom(r1)
            int r7 = r6.field_card_type
            r8 = -1
            if (r7 != r8) goto L91
            wq4.ds r7 = r6.x0()
            if (r7 != 0) goto L71
            java.lang.String r6 = "updateCardType fail , info.getCardTpInfo() == null"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r6, r4)
            goto L91
        L71:
            wq4.ds r7 = r6.x0()
            int r7 = r7.f397566i
            r6.field_card_type = r7
            gm1.e r7 = gm1.t0.Ka()
            java.lang.String[] r8 = new java.lang.String[r2]
            boolean r7 = r7.update(r6, r8)
            if (r7 != 0) goto L91
            java.lang.String r6 = r6.field_card_id
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.String r7 = "updateCardType fail , cardId = %s"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r7, r6)
        L91:
            r1.moveToNext()
            goto L51
        L95:
            r1.close()
            goto La5
        L99:
            if (r1 == 0) goto L9e
            r1.close()
        L9e:
            java.lang.String r1 = "updateAllCardInfoByBlockField cursor is null or size is 0"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r1, r4)
            goto L28
        La5:
            if (r5 == 0) goto Lb2
            java.lang.String r1 = "MicroMsg.CardHomePageUI"
            java.lang.String r3 = "try2UpdateCardType"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r4)
            r0.f7()
        Lb2:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.card.ui.n2.queueIdle():boolean");
    }
}
