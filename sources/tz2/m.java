package tz2;

import android.view.View;
import oz2.w4;

/* loaded from: classes10.dex */
public class m implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ int f368280d;

    /* renamed from: e */
    public final /* synthetic */ w4 f368281e;

    /* renamed from: f */
    public final /* synthetic */ v f368282f;

    public m(v vVar, int i16, w4 w4Var) {
        this.f368282f = vVar;
        this.f368280d = i16;
        this.f368281e = w4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0072  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r10, android.view.MotionEvent r11) {
        /*
            r9 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/label/ui/widget/LabelAdapter$4"
            java.lang.String r1 = "android/view/View$OnTouchListener"
            java.lang.String r2 = "onTouch"
            java.lang.String r3 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r10)
            r4.add(r11)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r9
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            tz2.v r0 = r9.f368282f
            int r1 = r0.f368296n
            r2 = 1
            if (r1 != r2) goto L80
            boolean r1 = r0.f368289d
            if (r1 == 0) goto L80
            int r1 = r11.getActionMasked()
            if (r1 == 0) goto L7a
            if (r1 == r2) goto L72
            r3 = 2
            if (r1 == r3) goto L38
            r2 = 3
            if (r1 == r2) goto L72
            goto L80
        L38:
            long r3 = java.lang.System.currentTimeMillis()
            long r5 = r0.f368307y
            long r3 = r3 - r5
            r5 = 100
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 <= 0) goto L80
            androidx.recyclerview.widget.f1 r1 = r0.f368295m
            if (r1 == 0) goto L80
            android.content.Context r11 = r0.f368293h
            android.content.res.Resources r11 = r11.getResources()
            r1 = 2131234486(0x7f080eb6, float:1.808514E38)
            android.graphics.drawable.Drawable r11 = r11.getDrawable(r1)
            r10.setBackground(r11)
            int r10 = r9.f368280d
            r0.f368299q = r10
            androidx.recyclerview.widget.f1 r10 = r0.f368295m
            oz2.w4 r11 = r9.f368281e
            r10.s(r11)
            java.lang.String r5 = "com/tencent/mm/plugin/label/ui/widget/LabelAdapter$4"
            java.lang.String r6 = "android/view/View$OnTouchListener"
            java.lang.String r7 = "onTouch"
            java.lang.String r8 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
            r3 = 1
            r4 = r9
            ie0.a.i(r3, r4, r5, r6, r7, r8)
            return r2
        L72:
            r1 = 0
            r0.f368307y = r1
            r0.getClass()
            goto L80
        L7a:
            long r1 = java.lang.System.currentTimeMillis()
            r0.f368307y = r1
        L80:
            android.view.View$OnTouchListener r0 = r0.f368304v
            if (r0 == 0) goto L87
            r0.onTouch(r10, r11)
        L87:
            java.lang.String r3 = "com/tencent/mm/plugin/label/ui/widget/LabelAdapter$4"
            java.lang.String r4 = "android/view/View$OnTouchListener"
            java.lang.String r5 = "onTouch"
            java.lang.String r6 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
            r1 = 0
            r2 = r9
            ie0.a.i(r1, r2, r3, r4, r5, r6)
            r10 = 0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: tz2.m.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
