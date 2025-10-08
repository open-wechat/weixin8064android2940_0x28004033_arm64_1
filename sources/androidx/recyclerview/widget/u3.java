package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class u3 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f7926a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public int f7927b = Integer.MIN_VALUE;

    /* renamed from: c, reason: collision with root package name */
    public int f7928c = Integer.MIN_VALUE;

    /* renamed from: d, reason: collision with root package name */
    public int f7929d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final int f7930e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f7931f;

    public u3(StaggeredGridLayoutManager staggeredGridLayoutManager, int i16) {
        this.f7931f = staggeredGridLayoutManager;
        this.f7930e = i16;
    }

    public void a(View view) {
        StaggeredGridLayoutManager.LayoutParams layoutParams = (StaggeredGridLayoutManager.LayoutParams) view.getLayoutParams();
        layoutParams.f7622h = this;
        ArrayList arrayList = this.f7926a;
        arrayList.add(view);
        this.f7928c = Integer.MIN_VALUE;
        if (arrayList.size() == 1) {
            this.f7927b = Integer.MIN_VALUE;
        }
        if (layoutParams.d() || layoutParams.c()) {
            this.f7929d += this.f7931f.f7604f.c(view);
        }
    }

    public void b() {
        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItemE;
        ArrayList arrayList = this.f7926a;
        View view = (View) arrayList.get(arrayList.size() - 1);
        StaggeredGridLayoutManager.LayoutParams layoutParamsK = k(view);
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f7931f;
        this.f7928c = staggeredGridLayoutManager.f7604f.b(view);
        if (layoutParamsK.f7623i && (staggeredGridLayoutManager$LazySpanLookup$FullSpanItemE = staggeredGridLayoutManager.f7614s.e(layoutParamsK.b())) != null && staggeredGridLayoutManager$LazySpanLookup$FullSpanItemE.f7625e == 1) {
            int i16 = this.f7928c;
            int[] iArr = staggeredGridLayoutManager$LazySpanLookup$FullSpanItemE.f7626f;
            this.f7928c = i16 + (iArr == null ? 0 : iArr[this.f7930e]);
        }
    }

    public void c() {
        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItemE;
        View view = (View) this.f7926a.get(0);
        StaggeredGridLayoutManager.LayoutParams layoutParamsK = k(view);
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f7931f;
        this.f7927b = staggeredGridLayoutManager.f7604f.e(view);
        if (layoutParamsK.f7623i && (staggeredGridLayoutManager$LazySpanLookup$FullSpanItemE = staggeredGridLayoutManager.f7614s.e(layoutParamsK.b())) != null && staggeredGridLayoutManager$LazySpanLookup$FullSpanItemE.f7625e == -1) {
            int i16 = this.f7927b;
            int[] iArr = staggeredGridLayoutManager$LazySpanLookup$FullSpanItemE.f7626f;
            this.f7927b = i16 - (iArr != null ? iArr[this.f7930e] : 0);
        }
    }

    public void d() {
        this.f7926a.clear();
        this.f7927b = Integer.MIN_VALUE;
        this.f7928c = Integer.MIN_VALUE;
        this.f7929d = 0;
    }

    public int e() {
        return this.f7931f.f7609n ? g(r1.size() - 1, -1, false, false, true) : g(0, this.f7926a.size(), false, false, true);
    }

    public int f() {
        return this.f7931f.f7609n ? g(0, this.f7926a.size(), false, false, true) : g(r1.size() - 1, -1, false, false, true);
    }

    public int g(int i16, int i17, boolean z16, boolean z17, boolean z18) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f7931f;
        int iK = staggeredGridLayoutManager.f7604f.k();
        int iG = staggeredGridLayoutManager.f7604f.g();
        int i18 = i16;
        int i19 = i17 > i18 ? 1 : -1;
        while (i18 != i17) {
            View view = (View) this.f7926a.get(i18);
            int iE = staggeredGridLayoutManager.f7604f.e(view);
            int iB = staggeredGridLayoutManager.f7604f.b(view);
            boolean z19 = false;
            boolean z26 = !z18 ? iE >= iG : iE > iG;
            if (!z18 ? iB > iK : iB >= iK) {
                z19 = true;
            }
            if (z26 && z19) {
                if (z16 && z17) {
                    if (iE >= iK && iB <= iG) {
                        return staggeredGridLayoutManager.getPosition(view);
                    }
                } else {
                    if (z17) {
                        return staggeredGridLayoutManager.getPosition(view);
                    }
                    if (iE < iK || iB > iG) {
                        return staggeredGridLayoutManager.getPosition(view);
                    }
                }
            }
            i18 += i19;
        }
        return -1;
    }

    public int h(int i16, int i17, boolean z16) {
        return g(i16, i17, z16, true, false);
    }

    public int i(int i16) {
        int i17 = this.f7928c;
        if (i17 != Integer.MIN_VALUE) {
            return i17;
        }
        if (this.f7926a.size() == 0) {
            return i16;
        }
        b();
        return this.f7928c;
    }

    public View j(int i16, int i17) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f7931f;
        ArrayList arrayList = this.f7926a;
        View view = null;
        if (i17 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.f7609n && staggeredGridLayoutManager.getPosition(view2) >= i16) || ((!staggeredGridLayoutManager.f7609n && staggeredGridLayoutManager.getPosition(view2) <= i16) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
        } else {
            int size2 = arrayList.size();
            int i18 = 0;
            while (i18 < size2) {
                View view3 = (View) arrayList.get(i18);
                if ((staggeredGridLayoutManager.f7609n && staggeredGridLayoutManager.getPosition(view3) <= i16) || ((!staggeredGridLayoutManager.f7609n && staggeredGridLayoutManager.getPosition(view3) >= i16) || !view3.hasFocusable())) {
                    break;
                }
                i18++;
                view = view3;
            }
        }
        return view;
    }

    public StaggeredGridLayoutManager.LayoutParams k(View view) {
        return (StaggeredGridLayoutManager.LayoutParams) view.getLayoutParams();
    }

    public int l(int i16) {
        int i17 = this.f7927b;
        if (i17 != Integer.MIN_VALUE) {
            return i17;
        }
        if (this.f7926a.size() == 0) {
            return i16;
        }
        c();
        return this.f7927b;
    }

    public void m() {
        ArrayList arrayList = this.f7926a;
        int size = arrayList.size();
        View view = (View) arrayList.remove(size - 1);
        StaggeredGridLayoutManager.LayoutParams layoutParamsK = k(view);
        layoutParamsK.f7622h = null;
        if (layoutParamsK.d() || layoutParamsK.c()) {
            this.f7929d -= this.f7931f.f7604f.c(view);
        }
        if (size == 1) {
            this.f7927b = Integer.MIN_VALUE;
        }
        this.f7928c = Integer.MIN_VALUE;
    }

    public void n() {
        ArrayList arrayList = this.f7926a;
        View view = (View) arrayList.remove(0);
        StaggeredGridLayoutManager.LayoutParams layoutParamsK = k(view);
        layoutParamsK.f7622h = null;
        if (arrayList.size() == 0) {
            this.f7928c = Integer.MIN_VALUE;
        }
        if (layoutParamsK.d() || layoutParamsK.c()) {
            this.f7929d -= this.f7931f.f7604f.c(view);
        }
        this.f7927b = Integer.MIN_VALUE;
    }

    public void o(View view) {
        StaggeredGridLayoutManager.LayoutParams layoutParams = (StaggeredGridLayoutManager.LayoutParams) view.getLayoutParams();
        layoutParams.f7622h = this;
        ArrayList arrayList = this.f7926a;
        arrayList.add(0, view);
        this.f7927b = Integer.MIN_VALUE;
        if (arrayList.size() == 1) {
            this.f7928c = Integer.MIN_VALUE;
        }
        if (layoutParams.d() || layoutParams.c()) {
            this.f7929d += this.f7931f.f7604f.c(view);
        }
    }
}
