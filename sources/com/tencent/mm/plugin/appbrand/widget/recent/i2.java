package com.tencent.mm.plugin.appbrand.widget.recent;

import android.content.Context;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d3;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class i2 extends t2 {

    /* renamed from: d */
    public Context f86710d;

    /* renamed from: e */
    public BaseAppBrandRecentView f86711e;

    /* renamed from: f */
    public int f86712f;

    /* renamed from: g */
    public int f86713g;

    /* renamed from: h */
    public d3 f86714h;

    /* renamed from: i */
    public d3 f86715i;

    /* renamed from: n */
    public int f86717n;

    /* renamed from: r */
    public LinearLayoutManager f86721r;

    /* renamed from: t */
    public final int f86723t;

    /* renamed from: m */
    public int f86716m = 0;

    /* renamed from: o */
    public final float f86718o = ViewConfiguration.get(a3.f181960a).getScaledTouchSlop();

    /* renamed from: p */
    public int f86719p = -1;

    /* renamed from: q */
    public boolean f86720q = false;

    /* renamed from: s */
    public boolean f86722s = false;

    /* renamed from: u */
    public int f86724u = 0;

    /* renamed from: v */
    public boolean f86725v = false;

    /* renamed from: w */
    public boolean f86726w = false;

    /* renamed from: x */
    public boolean f86727x = false;

    public i2(int i16) {
        this.f86723t = 0;
        this.f86723t = i16;
    }

    public static int a(int i16) {
        if (i16 == 0) {
            return 0;
        }
        Context context = a3.f181960a;
        boolean[] zArr = w.f86802i;
        if (!zArr[0]) {
            synchronized (zArr) {
                if (!zArr[0]) {
                    m2.j("MicroMsg.AppBrandRecentConfig", "DesktopConfig init mCurrentType: %d", 1);
                    w.f86794a = 4.0f;
                    w.f86795b = 4;
                    w.f86796c = 3.0f;
                    w.f86797d = 3;
                    w.f86799f = 4.0f;
                    w.f86800g = 4;
                    if (((int) (y.b(context, 4.0f) + (context.getResources().getDimensionPixelSize(R.dimen.j3) * 2 * y.c(context)))) <= is4.a.b(context, 10)) {
                        w.f86799f = w.f86796c;
                        w.f86800g = w.f86797d;
                    } else {
                        w.f86799f = w.f86794a;
                        w.f86800g = w.f86795b;
                    }
                    w.f86801h = 2;
                    int iMax = Math.max(2, 1);
                    w.f86801h = iMax;
                    w.f86801h = Math.min(iMax, 4);
                    m2.j("MicroMsg.AppBrandRecentConfig", "DesktopConfig init showCountPerPage: %f, completelyShowCountPerPage: %d, mRecentAppBrandMaxShowLines: %d", Float.valueOf(w.f86799f), Integer.valueOf(w.f86800g), Integer.valueOf(w.f86801h));
                    zArr[0] = true;
                }
            }
        }
        return (i16 * w.f86800g) + 1;
    }

    public final int b(int i16) {
        int iC = this.f86716m;
        float width = this.f86711e.getWidth();
        int i17 = this.f86716m;
        int i18 = i16 - this.f86713g;
        float f16 = i18;
        float f17 = width / 2.0f;
        int i19 = this.f86723t;
        if (f16 >= f17) {
            iC = c(this.f86721r.y());
        } else {
            if (i18 >= 0 && f16 < this.f86718o) {
                m2.j("ViewPagerHelper", "[getOffsetToPosition] targetPage: %s targetPos: %s", Integer.valueOf(iC), Integer.valueOf(iC == 0 ? 0 : (this.f86717n * iC) + i19));
                if (iC == 0) {
                    return 0;
                }
                return (iC * this.f86717n) + i19;
            }
            if (f16 <= (-width) / 2.0f) {
                iC = c(this.f86721r.w());
            }
        }
        int itemCount = this.f86711e.getAdapter().getItemCount();
        int i26 = this.f86717n;
        int i27 = itemCount / i26;
        if (itemCount % i26 != 0) {
            i27++;
        }
        int iMax = Math.max(Math.min(iC, i27 - 1), -1);
        if (iMax - i17 > 1) {
            iMax = i17 + 1;
        } else if (i17 - iMax > 1) {
            iMax = i17 - 1;
        }
        m2.j("ViewPagerHelper", "[getOffsetToPosition] lastPage: %d, targetPage: %d targetPos: %d", Integer.valueOf(i17), Integer.valueOf(iMax), Integer.valueOf(a(iMax)));
        if (iMax == 0) {
            return 0;
        }
        return (iMax * this.f86717n) + i19;
    }

    public int c(int i16) {
        if (this.f86723t == 0) {
            return i16 / this.f86717n;
        }
        int i17 = this.f86717n;
        int i18 = i16 / i17;
        return (i16 % i17 != 0 || i16 == 0) ? i18 : i18 - 1;
    }

    public final void d() {
        if (this.f86720q) {
            m2.j("ViewPagerHelper", "onScrollAnimationEnd", null);
            this.f86720q = false;
            this.f86722s = false;
            this.f86719p = -1;
        }
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/recent/ViewPagerHelper", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        m2.j("ViewPagerHelper", "onScrollStateChanged newState: %d", Integer.valueOf(i16));
        if (i16 == 0 && this.f86724u != 2) {
            int iB = b(this.f86712f);
            BaseAppBrandRecentView baseAppBrandRecentView = this.f86711e;
            if (baseAppBrandRecentView != null && this.f86726w) {
                this.f86714h.f7684a = iB;
                this.f86727x = true;
                baseAppBrandRecentView.getLayoutManager().startSmoothScroll(this.f86714h);
            }
            this.f86725v = true;
        } else if (!this.f86725v && i16 == 2) {
            this.f86725v = true;
        } else if (i16 == 0) {
            this.f86713g = this.f86712f;
            this.f86725v = false;
            int iW = this.f86721r.w();
            m2.j("ViewPagerHelper", "onScrollStateChanged firstPos: %d", Integer.valueOf(iW));
            if (iW != -1) {
                int i17 = iW / this.f86717n;
                this.f86716m = i17;
                m2.j("ViewPagerHelper", "onScrollStateChanged mCurPage: %d, firstVisible: %d", Integer.valueOf(i17), Integer.valueOf(iW));
            } else {
                m2.e("ViewPagerHelper", "onScrollStateChanged firstPos is -1, invalid, mCurPage: %d", Integer.valueOf(this.f86716m));
            }
            this.f86726w = false;
            if (this.f86722s) {
                float f16 = w.f86794a;
                this.f86722s = false;
                this.f86720q = true;
                int iC = c(0);
                this.f86719p = a(iC);
                int iC2 = c(this.f86721r.t());
                this.f86716m = iC2;
                m2.j("ViewPagerHelper", "fastScroll curPage: %d, pos: %d, targetPage: %d, targetPos: %d", Integer.valueOf(iC2), 0, Integer.valueOf(iC), Integer.valueOf(this.f86719p));
                int i18 = this.f86716m;
                int i19 = this.f86719p;
                BaseAppBrandRecentView baseAppBrandRecentView2 = this.f86711e;
                if (baseAppBrandRecentView2 != null) {
                    this.f86715i.f7684a = i19;
                    this.f86727x = true;
                    baseAppBrandRecentView2.getLayoutManager().startSmoothScroll(this.f86715i);
                }
                d();
            } else {
                d();
            }
            if (this.f86727x) {
                m2.j("ViewPagerHelper", "scrollBy x: -1, y: 0", null);
                this.f86727x = false;
                this.f86711e.scrollBy(-1, 0);
            }
        } else if (i16 == 1) {
            m2.j("ViewPagerHelper", "SCROLL_STATE_DRAGGING", null);
            this.f86726w = true;
        }
        this.f86724u = i16;
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/recent/ViewPagerHelper", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/recent/ViewPagerHelper", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        this.f86712f += i16;
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/recent/ViewPagerHelper", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
