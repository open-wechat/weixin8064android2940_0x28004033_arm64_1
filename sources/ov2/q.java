package ov2;

import com.tencent.mm.plugin.game.luggage.ui.circle.GameEmojiPanelRecyclerView;

/* loaded from: classes10.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameEmojiPanelRecyclerView f322665d;

    public q(GameEmojiPanelRecyclerView gameEmojiPanelRecyclerView) {
        this.f322665d = gameEmojiPanelRecyclerView;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0048  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r6 = this;
            com.tencent.mm.plugin.game.luggage.ui.circle.GameEmojiPanelRecyclerView r0 = r6.f322665d
            boolean r1 = r0.V1
            if (r1 != 0) goto L60
            androidx.recyclerview.widget.c2 r1 = r0.getAdapter()
            boolean r2 = r1 instanceof gq.l0
            r3 = 0
            if (r2 == 0) goto L12
            gq.l0 r1 = (gq.l0) r1
            goto L13
        L12:
            r1 = r3
        L13:
            if (r1 != 0) goto L16
            goto L60
        L16:
            float r2 = r0.touchX
            float r4 = r0.touchY
            android.view.View r2 = r0.j0(r2, r4)
            if (r2 != 0) goto L21
            goto L60
        L21:
            int r4 = r0.t0(r2)
            java.lang.Class<com.tencent.mm.feature.emoji.api.b6> r5 = com.tencent.mm.feature.emoji.api.b6.class
            bv4.m r5 = bv4.n0.c(r5)
            com.tencent.mm.feature.emoji.api.b6 r5 = (com.tencent.mm.feature.emoji.api.b6) r5
            com.tencent.mm.feature.emoji.w0 r5 = (com.tencent.mm.feature.emoji.w0) r5
            r5.getClass()
            com.tencent.mm.autogen.mmdata.rpt.EmoticonFastManagementStruct r5 = iq.f.f271885b
            r5.f53290h = r4
            gq.y r1 = (gq.y) r1
            dq.u0 r1 = r1.w(r4)
            a75.b r4 = r0.f131570h2
            if (r4 == 0) goto L48
            boolean r1 = r4.a(r2, r1)
            r2 = 1
            if (r1 != r2) goto L48
            goto L49
        L48:
            r2 = 0
        L49:
            r0.W1 = r2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "gamelog.inputtool, input tool, long press: "
            r1.<init>(r2)
            boolean r0 = r0.W1
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "MicroMsg.GameEmojiPanelRecyclerView"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r3)
        L60:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ov2.q.run():void");
    }
}
