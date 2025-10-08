package com.tencent.mm.plugin.finder.activity.uic;

import android.view.View;

/* loaded from: classes7.dex */
public final class p0 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f96446d;

    public p0(c1 c1Var) {
        this.f96446d = c1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouch(android.view.View r11, android.view.MotionEvent r12) {
        /*
            r10 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/finder/activity/uic/FinderActivityPostUIC$initEdit$touchListener$1"
            java.lang.String r1 = "android/view/View$OnTouchListener"
            java.lang.String r2 = "onTouch"
            java.lang.String r3 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r11)
            r4.add(r12)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r10
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            com.tencent.mm.plugin.finder.activity.uic.c1 r0 = r10.f96446d
            com.tencent.mm.ui.widget.MMEditText r1 = r0.f96354e
            r2 = 0
            if (r1 == 0) goto L93
            boolean r1 = kotlin.jvm.internal.o.b(r11, r1)
            r3 = 0
            if (r1 != 0) goto L3d
            com.tencent.mm.ui.widget.MMEditText r1 = r0.f96355f
            if (r1 == 0) goto L37
            boolean r11 = kotlin.jvm.internal.o.b(r11, r1)
            if (r11 == 0) goto L85
            goto L3d
        L37:
            java.lang.String r11 = "descEdit"
            kotlin.jvm.internal.o.o(r11)
            throw r2
        L3d:
            if (r12 == 0) goto L48
            int r11 = r12.getActionMasked()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            goto L49
        L48:
            r11 = r2
        L49:
            java.lang.String r12 = "scrollView"
            r1 = 1
            if (r11 != 0) goto L4f
            goto L61
        L4f:
            int r4 = r11.intValue()
            if (r4 != 0) goto L61
            android.widget.ScrollView r11 = r0.f96358i
            if (r11 == 0) goto L5d
            r11.requestDisallowInterceptTouchEvent(r1)
            goto L85
        L5d:
            kotlin.jvm.internal.o.o(r12)
            throw r2
        L61:
            if (r11 != 0) goto L64
            goto L6c
        L64:
            int r4 = r11.intValue()
            r5 = 3
            if (r4 != r5) goto L6c
            goto L77
        L6c:
            if (r11 != 0) goto L6f
            goto L76
        L6f:
            int r11 = r11.intValue()
            if (r11 != r1) goto L76
            goto L77
        L76:
            r1 = r3
        L77:
            if (r1 == 0) goto L85
            android.widget.ScrollView r11 = r0.f96358i
            if (r11 == 0) goto L81
            r11.requestDisallowInterceptTouchEvent(r3)
            goto L85
        L81:
            kotlin.jvm.internal.o.o(r12)
            throw r2
        L85:
            java.lang.String r6 = "com/tencent/mm/plugin/finder/activity/uic/FinderActivityPostUIC$initEdit$touchListener$1"
            java.lang.String r7 = "android/view/View$OnTouchListener"
            java.lang.String r8 = "onTouch"
            java.lang.String r9 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
            r4 = 0
            r5 = r10
            ie0.a.i(r4, r5, r6, r7, r8, r9)
            return r3
        L93:
            java.lang.String r11 = "nameEdit"
            kotlin.jvm.internal.o.o(r11)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.activity.uic.p0.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
