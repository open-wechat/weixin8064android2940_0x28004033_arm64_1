package o75;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.AbsListView;
import kotlin.jvm.internal.o;
import n75.g;

/* loaded from: classes14.dex */
public class b implements i75.b, k75.b, ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final View f317248d;

    /* renamed from: e, reason: collision with root package name */
    public final g f317249e;

    /* renamed from: f, reason: collision with root package name */
    public int f317250f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f317251g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f317252h;

    /* renamed from: i, reason: collision with root package name */
    public View f317253i;

    /* renamed from: m, reason: collision with root package name */
    public final View f317254m;

    public b(View outView) {
        o.g(outView, "outView");
        this.f317248d = outView;
        this.f317249e = e();
        this.f317251g = true;
        this.f317252h = true;
        this.f317253i = outView;
        this.f317254m = outView;
    }

    @Override // i75.b
    public ValueAnimator.AnimatorUpdateListener a(int i16) {
        if (i16 == 0) {
            return null;
        }
        if ((i16 >= 0 || !this.f317253i.canScrollVertically(1)) && (i16 <= 0 || !this.f317253i.canScrollVertically(-1))) {
            return null;
        }
        this.f317250f = i16;
        return this;
    }

    public boolean b() {
        return this.f317252h && this.f317249e.a(this.f317254m);
    }

    public boolean c() {
        return this.f317251g && this.f317249e.b(this.f317254m);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View d(android.view.View r11, android.graphics.PointF r12, android.view.View r13) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof android.view.ViewGroup
            if (r0 == 0) goto L7c
            if (r12 == 0) goto L7c
            r0 = r11
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            int r1 = r0.getChildCount()
            android.graphics.PointF r8 = new android.graphics.PointF
            r8.<init>()
        L12:
            if (r1 <= 0) goto L7c
            int r2 = r1 + (-1)
            android.view.View r9 = r0.getChildAt(r2)
            n75.g r2 = r10.f317249e
            kotlin.jvm.internal.o.d(r9)
            float r5 = r12.x
            float r6 = r12.y
            r3 = r11
            r4 = r9
            r7 = r8
            boolean r2 = r2.e(r3, r4, r5, r6, r7)
            if (r2 == 0) goto L79
            boolean r11 = r9 instanceof androidx.viewpager.widget.ViewPager
            if (r11 != 0) goto L61
            boolean r11 = r9 instanceof i75.g
            r0 = 0
            if (r11 == 0) goto L36
            goto L5f
        L36:
            boolean r11 = r9 instanceof i75.g
            r1 = 1
            if (r11 == 0) goto L3c
            goto L51
        L3c:
            boolean r11 = r9 instanceof android.widget.AbsListView
            if (r11 != 0) goto L53
            boolean r11 = r9 instanceof android.widget.ScrollView
            if (r11 != 0) goto L53
            boolean r11 = r9 instanceof g4.r0
            if (r11 != 0) goto L53
            boolean r11 = r9 instanceof android.webkit.WebView
            if (r11 != 0) goto L53
            boolean r11 = r9 instanceof g4.h0
            if (r11 == 0) goto L51
            goto L53
        L51:
            r11 = r0
            goto L54
        L53:
            r11 = r1
        L54:
            if (r11 != 0) goto L5e
            boolean r11 = r9 instanceof androidx.viewpager.widget.ViewPager
            if (r11 != 0) goto L5e
            boolean r11 = r9 instanceof g4.l0
            if (r11 == 0) goto L5f
        L5e:
            r0 = r1
        L5f:
            if (r0 != 0) goto L75
        L61:
            float r11 = r8.x
            float r0 = r8.y
            r12.offset(r11, r0)
            android.view.View r9 = r10.d(r9, r12, r13)
            float r11 = r8.x
            float r11 = -r11
            float r13 = r8.y
            float r13 = -r13
            r12.offset(r11, r13)
        L75:
            kotlin.jvm.internal.o.d(r9)
            return r9
        L79:
            int r1 = r1 + (-1)
            goto L12
        L7c:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: o75.b.d(android.view.View, android.graphics.PointF, android.view.View):android.view.View");
    }

    public g e() {
        return new g();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(i75.f r17) {
        /*
            Method dump skipped, instructions count: 202
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o75.b.f(i75.f):void");
    }

    public void onAnimationUpdate(ValueAnimator animation) {
        o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        try {
            float scaleY = (iIntValue - this.f317250f) * this.f317253i.getScaleY();
            View view = this.f317253i;
            if (view instanceof AbsListView) {
                o.e(view, "null cannot be cast to non-null type android.widget.AbsListView");
                ((AbsListView) view).scrollListBy((int) scaleY);
            } else {
                view.scrollBy(0, (int) scaleY);
            }
        } catch (Throwable unused) {
        }
        this.f317250f = iIntValue;
    }
}
