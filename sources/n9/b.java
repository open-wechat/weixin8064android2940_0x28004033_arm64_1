package n9;

import android.view.View;
import android.view.ViewParent;
import androidx.customview.widget.k;
import com.google.android.material.behavior.SwipeDismissBehavior;
import g4.o1;
import g4.y0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class b extends k {

    /* renamed from: a */
    public int f309427a;

    /* renamed from: b */
    public int f309428b = -1;

    /* renamed from: c */
    public final /* synthetic */ SwipeDismissBehavior f309429c;

    public b(SwipeDismissBehavior swipeDismissBehavior) {
        this.f309429c = swipeDismissBehavior;
    }

    @Override // androidx.customview.widget.k
    public int a(View view, int i16, int i17) {
        int width;
        int width2;
        int width3;
        WeakHashMap weakHashMap = o1.f235921a;
        boolean z16 = y0.d(view) == 1;
        int i18 = this.f309429c.f25986f;
        if (i18 == 0) {
            if (z16) {
                width = this.f309427a - view.getWidth();
                width2 = this.f309427a;
            } else {
                width = this.f309427a;
                width3 = view.getWidth();
                width2 = width3 + width;
            }
        } else if (i18 != 1) {
            width = this.f309427a - view.getWidth();
            width2 = view.getWidth() + this.f309427a;
        } else if (z16) {
            width = this.f309427a;
            width3 = view.getWidth();
            width2 = width3 + width;
        } else {
            width = this.f309427a - view.getWidth();
            width2 = this.f309427a;
        }
        return Math.min(Math.max(width, i16), width2);
    }

    @Override // androidx.customview.widget.k
    public int b(View view, int i16, int i17) {
        return view.getTop();
    }

    @Override // androidx.customview.widget.k
    public int c(View view) {
        return view.getWidth();
    }

    @Override // androidx.customview.widget.k
    public void g(View view, int i16) {
        this.f309428b = i16;
        this.f309427a = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }

    @Override // androidx.customview.widget.k
    public void h(int i16) {
        this.f309429c.getClass();
    }

    @Override // androidx.customview.widget.k
    public void i(View view, int i16, int i17, int i18, int i19) {
        float f16 = this.f309427a;
        float width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.f309429c;
        float f17 = f16 + (width * swipeDismissBehavior.f25988h);
        float width2 = this.f309427a + (view.getWidth() * swipeDismissBehavior.f25989i);
        float f18 = i16;
        if (f18 <= f17) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/google/android/material/behavior/SwipeDismissBehavior$1", "onViewPositionChanged", "(Landroid/view/View;IIII)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/google/android/material/behavior/SwipeDismissBehavior$1", "onViewPositionChanged", "(Landroid/view/View;IIII)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            return;
        }
        if (f18 >= width2) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/google/android/material/behavior/SwipeDismissBehavior$1", "onViewPositionChanged", "(Landroid/view/View;IIII)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view, "com/google/android/material/behavior/SwipeDismissBehavior$1", "onViewPositionChanged", "(Landroid/view/View;IIII)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            return;
        }
        float fMin = Math.min(Math.max(0.0f, 1.0f - ((f18 - f17) / (width2 - f17))), 1.0f);
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(Float.valueOf(fMin));
        Collections.reverse(arrayList3);
        ie0.a.d(view, arrayList3.toArray(), "com/google/android/material/behavior/SwipeDismissBehavior$1", "onViewPositionChanged", "(Landroid/view/View;IIII)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList3.get(0)).floatValue());
        ie0.a.f(view, "com/google/android/material/behavior/SwipeDismissBehavior$1", "onViewPositionChanged", "(Landroid/view/View;IIII)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x002e  */
    @Override // androidx.customview.widget.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(android.view.View r9, float r10, float r11) {
        /*
            r8 = this;
            r11 = -1
            r8.f309428b = r11
            int r11 = r9.getWidth()
            r0 = 0
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            r2 = 1
            com.google.android.material.behavior.SwipeDismissBehavior r3 = r8.f309429c
            r4 = 0
            if (r1 == 0) goto L3c
            java.util.WeakHashMap r5 = g4.o1.f235921a
            int r5 = g4.y0.d(r9)
            if (r5 != r2) goto L1a
            r5 = r2
            goto L1b
        L1a:
            r5 = r4
        L1b:
            int r6 = r3.f25986f
            r7 = 2
            if (r6 != r7) goto L21
            goto L2c
        L21:
            if (r6 != 0) goto L30
            if (r5 == 0) goto L2a
            int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r10 >= 0) goto L2e
            goto L2c
        L2a:
            if (r1 <= 0) goto L2e
        L2c:
            r10 = r2
            goto L56
        L2e:
            r10 = r4
            goto L56
        L30:
            if (r6 != r2) goto L2e
            if (r5 == 0) goto L37
            if (r1 <= 0) goto L2e
            goto L3b
        L37:
            int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r10 >= 0) goto L2e
        L3b:
            goto L2c
        L3c:
            int r10 = r9.getLeft()
            int r0 = r8.f309427a
            int r10 = r10 - r0
            int r0 = r9.getWidth()
            float r0 = (float) r0
            float r1 = r3.f25987g
            float r0 = r0 * r1
            int r0 = java.lang.Math.round(r0)
            int r10 = java.lang.Math.abs(r10)
            if (r10 < r0) goto L2e
            goto L2c
        L56:
            if (r10 == 0) goto L64
            int r10 = r9.getLeft()
            int r0 = r8.f309427a
            if (r10 >= r0) goto L62
            int r0 = r0 - r11
            goto L67
        L62:
            int r0 = r0 + r11
            goto L67
        L64:
            int r0 = r8.f309427a
            r2 = r4
        L67:
            androidx.customview.widget.l r10 = r3.f25984d
            int r11 = r9.getTop()
            boolean r10 = r10.s(r0, r11)
            if (r10 == 0) goto L7e
            n9.c r10 = new n9.c
            r10.<init>(r3, r9, r2)
            java.util.WeakHashMap r11 = g4.o1.f235921a
            g4.x0.m(r9, r10)
            goto L83
        L7e:
            if (r2 == 0) goto L83
            r3.getClass()
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n9.b.j(android.view.View, float, float):void");
    }

    @Override // androidx.customview.widget.k
    public boolean k(View view, int i16) {
        return this.f309428b == -1 && this.f309429c.w(view);
    }
}
