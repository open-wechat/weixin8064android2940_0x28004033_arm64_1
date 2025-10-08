package n74;

import com.tencent.mm.plugin.ting.comment.view.TingCommentFooter;

/* loaded from: classes3.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingCommentFooter f309313d;

    public o(TingCommentFooter tingCommentFooter) {
        this.f309313d = tingCommentFooter;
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
            com.tencent.mm.plugin.ting.comment.view.TingCommentFooter r0 = r6.f309313d
            com.tencent.mm.ui.widget.MMEditText r1 = r0.getEditText()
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
            n74.c r2 = new n74.c
            r2.<init>(r0)
            r1.addUpdateListener(r2)
            r1.setDuration(r4)
            n74.d r2 = new n74.d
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
            n74.e r2 = new n74.e
            r2.<init>(r0)
            r1.addUpdateListener(r2)
            r1.setDuration(r4)
            n74.f r2 = new n74.f
            r2.<init>(r0)
            r1.addListener(r2)
            r1.start()
        L89:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n74.o.run():void");
    }
}
