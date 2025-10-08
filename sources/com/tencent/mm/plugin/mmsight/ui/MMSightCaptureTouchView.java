package com.tencent.mm.plugin.mmsight.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.widget.RelativeLayout;

/* loaded from: classes10.dex */
public class MMSightCaptureTouchView extends RelativeLayout {

    /* renamed from: d */
    public long f140365d;

    /* renamed from: e */
    public float f140366e;

    /* renamed from: f */
    public int f140367f;

    /* renamed from: g */
    public u f140368g;

    /* renamed from: h */
    public GestureDetector f140369h;

    public MMSightCaptureTouchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x009a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r12) {
        /*
            r11 = this;
            android.view.GestureDetector r8 = r11.f140369h
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r9.add(r12)
            java.util.Collections.reverse(r9)
            java.lang.Object[] r1 = r9.toArray()
            java.lang.String r2 = "com/tencent/mm/plugin/mmsight/ui/MMSightCaptureTouchView"
            java.lang.String r3 = "onTouchEvent"
            java.lang.String r4 = "(Landroid/view/MotionEvent;)Z"
            java.lang.String r5 = "android/view/GestureDetector_EXEC_"
            java.lang.String r6 = "onTouchEvent"
            java.lang.String r7 = "(Landroid/view/MotionEvent;)Z"
            r0 = r8
            ie0.a.d(r0, r1, r2, r3, r4, r5, r6, r7)
            r10 = 0
            java.lang.Object r0 = r9.get(r10)
            android.view.MotionEvent r0 = (android.view.MotionEvent) r0
            boolean r1 = r8.onTouchEvent(r0)
            java.lang.String r2 = "com/tencent/mm/plugin/mmsight/ui/MMSightCaptureTouchView"
            java.lang.String r3 = "onTouchEvent"
            java.lang.String r4 = "(Landroid/view/MotionEvent;)Z"
            java.lang.String r5 = "android/view/GestureDetector_EXEC_"
            java.lang.String r6 = "onTouchEvent"
            java.lang.String r7 = "(Landroid/view/MotionEvent;)Z"
            r0 = r8
            ie0.a.g(r0, r1, r2, r3, r4, r5, r6, r7)
            int r0 = r12.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2 = 1
            if (r0 == 0) goto Lcc
            if (r0 == r2) goto Lc7
            r1 = 2
            if (r0 == r1) goto L62
            r12 = 5
            if (r0 == r12) goto L5b
            r12 = 6
            if (r0 == r12) goto L54
            goto Ld3
        L54:
            int r12 = r11.f140367f
            int r12 = r12 - r2
            r11.f140367f = r12
            goto Ld3
        L5b:
            int r12 = r11.f140367f
            int r12 = r12 + r2
            r11.f140367f = r12
            goto Ld3
        L62:
            int r0 = r11.f140367f
            if (r0 < r1) goto Ld3
            r3 = 0
            if (r0 < r1) goto L95
            float r0 = r12.getX(r10)     // Catch: java.lang.Exception -> L85
            float r1 = r12.getY(r10)     // Catch: java.lang.Exception -> L85
            float r4 = r12.getX(r2)     // Catch: java.lang.Exception -> L85
            float r12 = r12.getY(r2)     // Catch: java.lang.Exception -> L85
            float r0 = r0 - r4
            float r0 = java.lang.Math.abs(r0)     // Catch: java.lang.Exception -> L85
            float r1 = r1 - r12
            float r12 = java.lang.Math.abs(r1)     // Catch: java.lang.Exception -> L85
            float r0 = r0 + r12
            goto L96
        L85:
            r12 = move-exception
            java.lang.String r12 = r12.getMessage()
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            java.lang.String r0 = "MicroMsg.MMSightCaptureTouchView"
            java.lang.String r1 = "pointerDistance error: %s"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r12)
        L95:
            r0 = r3
        L96:
            int r12 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r12 <= 0) goto Ld3
            float r12 = r11.f140366e
            int r1 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r1 > 0) goto La3
            r11.f140366e = r0
            goto Ld3
        La3:
            float r12 = r0 - r12
            float r12 = java.lang.Math.abs(r12)
            r1 = 1097859072(0x41700000, float:15.0)
            int r12 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r12 <= 0) goto Ld3
            float r12 = r11.f140366e
            int r12 = (r0 > r12 ? 1 : (r0 == r12 ? 0 : -1))
            if (r12 <= 0) goto Lbd
            com.tencent.mm.plugin.mmsight.ui.u r12 = r11.f140368g
            if (r12 == 0) goto Lc4
            r12.a()
            goto Lc4
        Lbd:
            com.tencent.mm.plugin.mmsight.ui.u r12 = r11.f140368g
            if (r12 == 0) goto Lc4
            r12.b()
        Lc4:
            r11.f140366e = r0
            goto Ld3
        Lc7:
            r11.f140366e = r1
            r11.f140367f = r10
            goto Ld3
        Lcc:
            r11.f140366e = r1
            int r12 = r11.f140367f
            int r12 = r12 + r2
            r11.f140367f = r12
        Ld3:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mmsight.ui.MMSightCaptureTouchView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setTouchCallback(u uVar) {
        this.f140368g = uVar;
    }

    public MMSightCaptureTouchView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f140365d = 0L;
        this.f140366e = -1.0f;
        this.f140367f = 0;
        GestureDetector gestureDetector = new GestureDetector(getContext(), new t(this));
        this.f140369h = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
    }
}
