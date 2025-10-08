package cy4;

/* loaded from: classes7.dex */
public final /* synthetic */ class o extends kotlin.jvm.internal.m implements di5.l {
    public o(Object obj) {
        super(1, obj, y.class, "dialogCanPullDown", "dialogCanPullDown(Landroid/view/MotionEvent;)Z", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r10) {
        /*
            r9 = this;
            android.view.MotionEvent r10 = (android.view.MotionEvent) r10
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.o.g(r10, r0)
            java.lang.Object r0 = r9.receiver
            cy4.y r0 = (cy4.y) r0
            boolean r1 = r0.m4()
            r2 = 0
            if (r1 != 0) goto L89
            int r1 = r10.getAction()
            r3 = 1
            if (r1 != 0) goto L57
            com.tencent.mm.ui.chatting.ChattingUIFragment r1 = r0.L3()
            com.tencent.mm.ui.chatting.view.MMChattingListView r1 = r1.A
            float r4 = r10.getRawX()
            int r4 = (int) r4
            float r5 = r10.getRawY()
            int r5 = (int) r5
            if (r1 != 0) goto L2c
            goto L54
        L2c:
            r6 = 2
            int[] r6 = new int[r6]
            r1.getLocationOnScreen(r6)
            r7 = r6[r2]
            r6 = r6[r3]
            int r8 = r1.getMeasuredWidth()
            int r8 = r8 + r7
            int r1 = r1.getMeasuredHeight()
            int r1 = r1 + r6
            if (r7 > r4) goto L46
            if (r4 > r8) goto L46
            r4 = r3
            goto L47
        L46:
            r4 = r2
        L47:
            if (r4 == 0) goto L54
            if (r6 > r5) goto L4f
            if (r5 > r1) goto L4f
            r1 = r3
            goto L50
        L4f:
            r1 = r2
        L50:
            if (r1 == 0) goto L54
            r1 = r3
            goto L55
        L54:
            r1 = r2
        L55:
            r0.D = r1
        L57:
            boolean r1 = r0.D
            if (r1 == 0) goto L84
            com.tencent.mm.ui.chatting.ChattingUIFragment r10 = r0.L3()
            com.tencent.mm.ui.chatting.view.MMChattingListView r0 = r10.A
            if (r0 == 0) goto L82
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L82
            com.tencent.mm.ui.chatting.view.MMChattingListView r0 = r10.A
            int r0 = r0.getCurCount()
            if (r0 != 0) goto L72
            goto L82
        L72:
            com.tencent.mm.ui.chatting.view.MMChattingListView r0 = r10.A
            boolean r0 = r0.E0()
            if (r0 == 0) goto L91
            com.tencent.mm.ui.chatting.view.MMChattingListView r10 = r10.A
            boolean r10 = r10.getIsTopShowAll()
            if (r10 == 0) goto L91
        L82:
            r2 = r3
            goto L91
        L84:
            boolean r2 = r0.J3(r10)
            goto L91
        L89:
            r10 = 0
            java.lang.String r0 = "MicroMsg.ExpandableHalfScreenChattingUIC"
            java.lang.String r1 = "[+] dialogCanPullDown: pull down to dismiss was disabled."
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r10)
        L91:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r2)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: cy4.o.invoke(java.lang.Object):java.lang.Object");
    }
}
