package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import android.view.View;

/* loaded from: classes2.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f104089d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f104090e;

    public j(o oVar, View view) {
        this.f104089d = oVar;
        this.f104090e = view;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00b5  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r14 = this;
            android.view.View r0 = r14.f104090e
            java.lang.String r1 = "$parent"
            kotlin.jvm.internal.o.f(r0, r1)
            com.tencent.mm.plugin.finder.feed.ui.commentimage.o r1 = r14.f104089d
            boolean r2 = r1.f104122h
            if (r2 == 0) goto Lf
            goto Le2
        Lf:
            r2 = 2131322755(0x7f096783, float:1.826417E38)
            android.view.View r2 = r0.findViewById(r2)
            android.view.ViewStub r2 = (android.view.ViewStub) r2
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L30
            r2 = 2131320547(0x7f095ee3, float:1.8259692E38)
            android.view.View r2 = r0.findViewById(r2)
            if (r2 == 0) goto Lb5
            int r5 = r2.getVisibility()
            if (r5 != 0) goto L2c
            r4 = r3
        L2c:
            if (r4 == 0) goto Lb6
            goto Le2
        L30:
            android.view.View r2 = r2.inflate()
            if (r2 == 0) goto Lb5
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.lang.ThreadLocal r5 = je0.c.f279565a
            r5 = 4
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r13.add(r5)
            java.util.Collections.reverse(r13)
            java.lang.Object[] r6 = r13.toArray()
            java.lang.String r7 = "com/tencent/mm/kt/CommonKt"
            java.lang.String r8 = "invisible"
            java.lang.String r9 = "(Landroid/view/View;)Landroid/view/View;"
            java.lang.String r10 = "android/view/View_EXEC_"
            java.lang.String r11 = "setVisibility"
            java.lang.String r12 = "(I)V"
            r5 = r2
            ie0.a.d(r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.Object r5 = r13.get(r4)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r13.add(r5)
            java.util.Collections.reverse(r13)
            java.lang.Object[] r6 = r13.toArray()
            java.lang.String r7 = "com/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI$OnPageChangeCallback"
            java.lang.String r8 = "showBottomEdu"
            java.lang.String r9 = "(Landroid/view/View;)V"
            java.lang.String r10 = "android/view/View_EXEC_"
            java.lang.String r11 = "setVisibility"
            java.lang.String r12 = "(I)V"
            r5 = r2
            ie0.a.d(r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.Object r4 = r13.get(r4)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            r2.setVisibility(r4)
            java.lang.String r6 = "com/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI$OnPageChangeCallback"
            java.lang.String r7 = "showBottomEdu"
            java.lang.String r8 = "(Landroid/view/View;)V"
            java.lang.String r9 = "android/view/View_EXEC_"
            java.lang.String r10 = "setVisibility"
            java.lang.String r11 = "(I)V"
            ie0.a.f(r5, r6, r7, r8, r9, r10, r11)
            java.lang.String r6 = "com/tencent/mm/kt/CommonKt"
            java.lang.String r7 = "invisible"
            java.lang.String r8 = "(Landroid/view/View;)Landroid/view/View;"
            java.lang.String r9 = "android/view/View_EXEC_"
            java.lang.String r10 = "setVisibility"
            java.lang.String r11 = "(I)V"
            ie0.a.f(r5, r6, r7, r8, r9, r10, r11)
            goto Lb6
        Lb5:
            r2 = 0
        Lb6:
            if (r2 != 0) goto Lb9
            goto Le2
        Lb9:
            r1.f104122h = r3
            r1 = 2131300502(0x7f091096, float:1.8219035E38)
            android.view.View r0 = r0.findViewById(r1)
            java.lang.Class<ap.i> r1 = ap.i.class
            bv4.m r1 = bv4.n0.c(r1)
            java.lang.String r4 = "getService(...)"
            kotlin.jvm.internal.o.f(r1, r4)
            ap.i r1 = (ap.i) r1
            bp.a r1 = r1.f8372f
            com.tencent.mm.sdk.platformtools.r4 r1 = r1.f17276b
            if (r1 == 0) goto Lda
            java.lang.String r4 = "kFinderCommentImageFlowBottomEduDisplayed"
            r1.C(r4, r3)
        Lda:
            com.tencent.mm.plugin.finder.feed.ui.commentimage.n r1 = new com.tencent.mm.plugin.finder.feed.ui.commentimage.n
            r1.<init>(r2, r0)
            r2.post(r1)
        Le2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.commentimage.j.run():void");
    }
}
