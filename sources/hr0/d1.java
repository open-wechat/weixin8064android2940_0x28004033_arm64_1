package hr0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar.SelectorView;

/* loaded from: classes2.dex */
public final class d1 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ SelectorView f264426d;

    /* renamed from: e */
    public final /* synthetic */ int f264427e;

    /* renamed from: f */
    public final /* synthetic */ View f264428f;

    /* renamed from: g */
    public final /* synthetic */ int f264429g;

    public d1(SelectorView selectorView, int i16, View view, int i17) {
        this.f264426d = selectorView;
        this.f264427e = i16;
        this.f264428f = view;
        this.f264429g = i17;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0065  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouch(android.view.View r7, android.view.MotionEvent r8) {
        /*
            r6 = this;
            java.lang.String r0 = "com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/SelectorView$showView$1"
            java.lang.String r1 = "android/view/View$OnTouchListener"
            java.lang.String r2 = "onTouch"
            java.lang.String r3 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r7)
            r4.add(r8)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r6
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            int r0 = r8.getAction()
            if (r0 != 0) goto L2f
            r7.performClick()
            int r7 = com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar.SelectorView.f65575e
            r7 = 4
            com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar.SelectorView r0 = r6.f264426d
            r0.setVisibility(r7)
        L2f:
            int r7 = r6.f264427e
            float r0 = (float) r7
            float r1 = r8.getRawX()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L65
            float r0 = r8.getRawX()
            android.view.View r1 = r6.f264428f
            int r2 = r1.getWidth()
            int r7 = r7 + r2
            float r7 = (float) r7
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r7 > 0) goto L65
            int r7 = r6.f264429g
            float r0 = (float) r7
            float r2 = r8.getRawY()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L65
            float r8 = r8.getRawY()
            int r0 = r1.getHeight()
            int r7 = r7 + r0
            float r7 = (float) r7
            int r7 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r7 > 0) goto L65
            r7 = 1
            goto L66
        L65:
            r7 = 0
        L66:
            java.lang.String r2 = "com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/SelectorView$showView$1"
            java.lang.String r3 = "android/view/View$OnTouchListener"
            java.lang.String r4 = "onTouch"
            java.lang.String r5 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
            r0 = r7
            r1 = r6
            ie0.a.i(r0, r1, r2, r3, r4, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: hr0.d1.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
