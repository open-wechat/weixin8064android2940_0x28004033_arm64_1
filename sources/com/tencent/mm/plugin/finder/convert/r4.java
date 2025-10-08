package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.view.FinderCollapsibleTextView;

/* loaded from: classes2.dex */
public final class r4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w5 f98720d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderCollapsibleTextView f98721e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(w5 w5Var, FinderCollapsibleTextView finderCollapsibleTextView) {
        super(1);
        this.f98720d = w5Var;
        this.f98721e = finderCollapsibleTextView;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0099  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r10) {
        /*
            r9 = this;
            android.view.MotionEvent r10 = (android.view.MotionEvent) r10
            r0 = 1
            r1 = 0
            if (r10 == 0) goto Le
            int r2 = r10.getAction()
            if (r2 != 0) goto Le
            r2 = r0
            goto Lf
        Le:
            r2 = r1
        Lf:
            if (r2 == 0) goto L22
            com.tencent.mm.plugin.finder.convert.w5 r2 = r9.f98720d
            com.tencent.mm.plugin.finder.feed.b7 r3 = r2.f99161e
            boolean r3 = r3.X()
            if (r3 == 0) goto L22
            com.tencent.mm.plugin.finder.feed.b7 r10 = r2.f99161e
            r10.j0(r1)
            goto L9a
        L22:
            if (r10 == 0) goto L2c
            int r2 = r10.getAction()
            if (r2 != 0) goto L2c
            r2 = r0
            goto L2d
        L2c:
            r2 = r1
        L2d:
            if (r2 == 0) goto L99
            com.tencent.mm.plugin.finder.view.FinderCollapsibleTextView r2 = r9.f98721e
            r2.getClass()
            java.lang.String r3 = "ev"
            kotlin.jvm.internal.o.g(r10, r3)
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
            com.tencent.mm.ui.widget.MMNeat7extView r4 = r2.getCollapseTextView()
            r4.getHitRect(r3)
            r3 = 2
            int[] r3 = new int[r3]
            com.tencent.mm.ui.widget.MMNeat7extView r4 = r2.getCollapseTextView()
            r4.getLocationOnScreen(r3)
            android.graphics.Rect r4 = new android.graphics.Rect
            r5 = r3[r1]
            android.graphics.Rect r6 = r2.f123118r
            int r7 = r6.left
            int r7 = r5 - r7
            r8 = r3[r0]
            int r6 = r6.top
            int r8 = r8 - r6
            com.tencent.mm.ui.widget.MMNeat7extView r6 = r2.getCollapseTextView()
            int r6 = r6.getWidth()
            int r5 = r5 + r6
            android.graphics.Rect r6 = r2.f123118r
            int r6 = r6.right
            int r5 = r5 + r6
            r3 = r3[r0]
            com.tencent.mm.ui.widget.MMNeat7extView r6 = r2.getCollapseTextView()
            int r6 = r6.getHeight()
            int r3 = r3 + r6
            android.graphics.Rect r6 = r2.f123118r
            int r6 = r6.bottom
            int r3 = r3 + r6
            r4.<init>(r7, r8, r5, r3)
            float r3 = r10.getRawX()
            int r3 = (int) r3
            float r10 = r10.getRawY()
            int r10 = (int) r10
            boolean r10 = r4.contains(r3, r10)
            if (r10 == 0) goto L96
            com.tencent.mm.ui.widget.MMNeat7extView r2 = r2.getCollapseTextView()
            r2.performClick()
        L96:
            if (r10 == 0) goto L99
            goto L9a
        L99:
            r0 = r1
        L9a:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r0)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.r4.invoke(java.lang.Object):java.lang.Object");
    }
}
