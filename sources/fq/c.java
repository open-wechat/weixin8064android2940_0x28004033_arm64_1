package fq;

import com.tencent.mm.emoji.panel.EmojiPanelRecyclerView;

/* loaded from: classes10.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiPanelRecyclerView f232684d;

    public c(EmojiPanelRecyclerView emojiPanelRecyclerView) {
        this.f232684d = emojiPanelRecyclerView;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r6 = this;
            com.tencent.mm.emoji.panel.EmojiPanelRecyclerView r0 = r6.f232684d
            boolean r1 = r0.W1
            if (r1 != 0) goto L5b
            androidx.recyclerview.widget.c2 r1 = r0.getAdapter()
            boolean r2 = r1 instanceof gq.y
            r3 = 0
            if (r2 == 0) goto L12
            gq.y r1 = (gq.y) r1
            goto L13
        L12:
            r1 = r3
        L13:
            if (r1 != 0) goto L16
            goto L5b
        L16:
            float r2 = r0.touchX
            float r4 = r0.touchY
            android.view.View r2 = r0.j0(r2, r4)
            if (r2 != 0) goto L21
            goto L5b
        L21:
            int r4 = r0.t0(r2)
            com.tencent.mm.autogen.mmdata.rpt.EmoticonFastManagementStruct r5 = iq.f.f271885b
            r5.f53290h = r4
            dq.u0 r1 = r1.w(r4)
            a75.b r4 = r0.f61811k2
            r5 = 0
            if (r4 == 0) goto L3a
            boolean r1 = r4.a(r2, r1)
            r2 = 1
            if (r1 != r2) goto L3a
            goto L3b
        L3a:
            r2 = r5
        L3b:
            r0.X1 = r2
            if (r2 == 0) goto L46
            com.tencent.mm.emoji.panel.EmojiPanelGroupView r1 = r0.f61810j2
            if (r1 == 0) goto L46
            r1.setScrollEnable(r5)
        L46:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "long press: "
            r1.<init>(r2)
            boolean r2 = r0.X1
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = r0.U1
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r3)
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fq.c.run():void");
    }
}
