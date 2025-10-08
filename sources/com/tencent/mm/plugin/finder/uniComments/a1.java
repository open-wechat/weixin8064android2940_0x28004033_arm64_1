package com.tencent.mm.plugin.finder.uniComments;

/* loaded from: classes3.dex */
public final class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusCommentFooter f122388d;

    public a1(TextStatusCommentFooter textStatusCommentFooter) {
        this.f122388d = textStatusCommentFooter;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r6 = this;
            com.tencent.mm.plugin.finder.uniComments.TextStatusCommentFooter r0 = r6.f122388d
            com.tencent.mm.plugin.finder.view.FinderCommentEditText r1 = r0.getEditText()
            android.text.Editable r1 = r1.getText()
            r0.getClass()
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L19
            int r4 = r1.length()
            if (r4 <= 0) goto L19
            r4 = r2
            goto L1a
        L19:
            r4 = r3
        L1a:
            if (r4 == 0) goto L34
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.CharSequence r1 = wk5.n0.q0(r1)
            java.lang.String r1 = r1.toString()
            int r1 = r1.length()
            if (r1 <= 0) goto L30
            r1 = r2
            goto L31
        L30:
            r1 = r3
        L31:
            if (r1 == 0) goto L34
            goto L35
        L34:
            r2 = r3
        L35:
            boolean r1 = r0.sendBtnEnabled
            if (r2 != r1) goto L3a
            goto L89
        L3a:
            r0.sendBtnEnabled = r2
            r4 = 150(0x96, double:7.4E-322)
            if (r2 == 0) goto L65
            android.animation.ValueAnimator r1 = new android.animation.ValueAnimator
            r1.<init>()
            int r2 = r0.replyBtnWidth
            int[] r2 = new int[]{r3, r2}
            r1.setIntValues(r2)
            com.tencent.mm.plugin.finder.uniComments.q0 r2 = new com.tencent.mm.plugin.finder.uniComments.q0
            r2.<init>(r0)
            r1.addUpdateListener(r2)
            r1.setDuration(r4)
            com.tencent.mm.plugin.finder.uniComments.r0 r2 = new com.tencent.mm.plugin.finder.uniComments.r0
            r2.<init>(r0)
            r1.addListener(r2)
            r1.start()
            goto L89
        L65:
            android.animation.ValueAnimator r1 = new android.animation.ValueAnimator
            r1.<init>()
            int r2 = r0.replyBtnWidth
            int[] r2 = new int[]{r2, r3}
            r1.setIntValues(r2)
            com.tencent.mm.plugin.finder.uniComments.s0 r2 = new com.tencent.mm.plugin.finder.uniComments.s0
            r2.<init>(r0)
            r1.addUpdateListener(r2)
            r1.setDuration(r4)
            com.tencent.mm.plugin.finder.uniComments.t0 r2 = new com.tencent.mm.plugin.finder.uniComments.t0
            r2.<init>(r0)
            r1.addListener(r2)
            r1.start()
        L89:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.uniComments.a1.run():void");
    }
}
