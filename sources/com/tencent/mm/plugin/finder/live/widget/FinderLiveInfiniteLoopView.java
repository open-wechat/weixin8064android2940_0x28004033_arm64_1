package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;
import java.lang.reflect.Field;
import java.util.LinkedList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\u0019\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u00a2\u0006\u0004\b\r\u0010\u000eB!\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u00a2\u0006\u0004\b\r\u0010\u0010J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveInfiniteLoopView;", "Landroid/widget/FrameLayout;", "", "b", "Loh5/f0;", "setCanScroll", "", "animationDuration", "setSmoothScrollDuration", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "com/tencent/mm/plugin/finder/live/widget/jk", "com/tencent/mm/plugin/finder/live/widget/kk", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveInfiniteLoopView extends FrameLayout {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f111138r = 0;

    /* renamed from: d, reason: collision with root package name */
    public final String f111139d;

    /* renamed from: e, reason: collision with root package name */
    public View f111140e;

    /* renamed from: f, reason: collision with root package name */
    public FinderLiveViewPager f111141f;

    /* renamed from: g, reason: collision with root package name */
    public final hk f111142g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView f111143h;

    /* renamed from: i, reason: collision with root package name */
    public final ImageView f111144i;

    /* renamed from: m, reason: collision with root package name */
    public final long f111145m;

    /* renamed from: n, reason: collision with root package name */
    public final ik f111146n;

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f111147o;

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f111148p;

    /* renamed from: q, reason: collision with root package name */
    public kotlinx.coroutines.q2 f111149q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveInfiniteLoopView(Context context, AttributeSet attrs) throws Resources.NotFoundException {
        super(context, attrs);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.f111139d = "Finder.FinderLiveInfiniteLoopView";
        this.f111142g = new hk(this);
        this.f111143h = new ImageView(getContext());
        this.f111144i = new ImageView(getContext());
        this.f111145m = 5000L;
        this.f111146n = new ik(this);
        this.f111147o = new LinkedList();
        this.f111148p = new LinkedList();
        d(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(FinderLiveInfiniteLoopView finderLiveInfiniteLoopView) {
        Bitmap bitmapW;
        View view = (View) finderLiveInfiniteLoopView.f111148p.getLast();
        kk kkVar = view instanceof kk ? (kk) view : null;
        if (kkVar == null || (bitmapW = kkVar.getSnapshot()) == null) {
            bitmapW = com.tencent.mm.sdk.platformtools.x.W(view);
        }
        finderLiveInfiniteLoopView.f111144i.setImageBitmap(bitmapW);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(FinderLiveInfiniteLoopView finderLiveInfiniteLoopView) {
        Bitmap bitmapW;
        View view = (View) finderLiveInfiniteLoopView.f111148p.getFirst();
        kk kkVar = view instanceof kk ? (kk) view : null;
        if (kkVar == null || (bitmapW = kkVar.getSnapshot()) == null) {
            bitmapW = com.tencent.mm.sdk.platformtools.x.W(view);
        }
        finderLiveInfiniteLoopView.f111143h.setImageBitmap(bitmapW);
    }

    public final void c(View view) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(view, "view");
        LinkedList linkedList = this.f111148p;
        if (linkedList.contains(view)) {
            return;
        }
        h();
        linkedList.addLast(view);
        LinkedList linkedList2 = this.f111147o;
        linkedList2.clear();
        linkedList2.addAll(linkedList);
        if (linkedList.size() > 1) {
            linkedList2.addLast(this.f111143h);
            linkedList2.addFirst(this.f111144i);
        }
        this.f111142g.notifyDataSetChanged();
        if (linkedList.size() == 0) {
            setVisibility(8);
        } else {
            setVisibility(0);
        }
        FinderLiveViewPager finderLiveViewPager = this.f111141f;
        if (finderLiveViewPager == null) {
            kotlin.jvm.internal.o.o("viewPager");
            throw null;
        }
        finderLiveViewPager.setOffscreenPageLimit(linkedList2.size());
        if (linkedList.size() <= 1) {
            FinderLiveViewPager finderLiveViewPager2 = this.f111141f;
            if (finderLiveViewPager2 != null) {
                finderLiveViewPager2.setCurrentItem(0);
                return;
            } else {
                kotlin.jvm.internal.o.o("viewPager");
                throw null;
            }
        }
        FinderLiveViewPager finderLiveViewPager3 = this.f111141f;
        if (finderLiveViewPager3 == null) {
            kotlin.jvm.internal.o.o("viewPager");
            throw null;
        }
        finderLiveViewPager3.setCurrentItem(1);
        post(new ek(this));
    }

    public final void d(Context context) throws Resources.NotFoundException {
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.drb, this);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f111140e = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.roc);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        FinderLiveViewPager finderLiveViewPager = (FinderLiveViewPager) viewFindViewById;
        this.f111141f = finderLiveViewPager;
        finderLiveViewPager.setAdapter(this.f111142g);
        FinderLiveViewPager finderLiveViewPager2 = this.f111141f;
        if (finderLiveViewPager2 == null) {
            kotlin.jvm.internal.o.o("viewPager");
            throw null;
        }
        ik ikVar = this.f111146n;
        finderLiveViewPager2.removeOnPageChangeListener(ikVar);
        FinderLiveViewPager finderLiveViewPager3 = this.f111141f;
        if (finderLiveViewPager3 != null) {
            finderLiveViewPager3.addOnPageChangeListener(ikVar);
        } else {
            kotlin.jvm.internal.o.o("viewPager");
            throw null;
        }
    }

    public final boolean e() {
        if (this.f111148p.size() > 1) {
            LinkedList linkedList = this.f111147o;
            if (kotlin.jvm.internal.o.b(linkedList.getFirst(), this.f111144i) && kotlin.jvm.internal.o.b(linkedList.getLast(), this.f111143h)) {
                return true;
            }
        }
        return false;
    }

    public final void f(View view) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(view, "view");
        LinkedList linkedList = this.f111148p;
        if (linkedList.contains(view)) {
            h();
            linkedList.remove(view);
            LinkedList linkedList2 = this.f111147o;
            linkedList2.clear();
            linkedList2.addAll(linkedList);
            if (linkedList.size() > 1) {
                linkedList2.addLast(this.f111143h);
                linkedList2.addFirst(this.f111144i);
            }
            this.f111142g.notifyDataSetChanged();
            if (linkedList.size() == 0) {
                setVisibility(8);
            } else {
                setVisibility(0);
            }
            FinderLiveViewPager finderLiveViewPager = this.f111141f;
            if (finderLiveViewPager == null) {
                kotlin.jvm.internal.o.o("viewPager");
                throw null;
            }
            finderLiveViewPager.setOffscreenPageLimit(linkedList2.size());
            if (linkedList.size() <= 1) {
                FinderLiveViewPager finderLiveViewPager2 = this.f111141f;
                if (finderLiveViewPager2 != null) {
                    finderLiveViewPager2.setCurrentItem(0);
                    return;
                } else {
                    kotlin.jvm.internal.o.o("viewPager");
                    throw null;
                }
            }
            FinderLiveViewPager finderLiveViewPager3 = this.f111141f;
            if (finderLiveViewPager3 == null) {
                kotlin.jvm.internal.o.o("viewPager");
                throw null;
            }
            finderLiveViewPager3.setCurrentItem(1);
            post(new lk(this));
        }
    }

    public final void g() {
        h();
        if (e()) {
            qb2.nc ncVar = qb2.nc.f334681a;
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
            this.f111149q = k0Var != null ? ld2.u.o(k0Var, null, null, new ok(this, null), 3, null) : null;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(this.f111139d, "[startAutoScroll] return, size = " + this.f111147o.size(), null);
        }
    }

    public final void h() {
        kotlinx.coroutines.q2 q2Var = this.f111149q;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    public final void setCanScroll(boolean z16) {
        FinderLiveViewPager finderLiveViewPager = this.f111141f;
        if (finderLiveViewPager != null) {
            finderLiveViewPager.setCanScroll(z16);
        } else {
            kotlin.jvm.internal.o.o("viewPager");
            throw null;
        }
    }

    public final void setSmoothScrollDuration(int i16) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Context context = getContext();
        FinderLiveViewPager finderLiveViewPager = this.f111141f;
        if (finderLiveViewPager == null) {
            kotlin.jvm.internal.o.o("viewPager");
            throw null;
        }
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            kotlin.jvm.internal.o.f(declaredField, "getDeclaredField(...)");
            declaredField.setAccessible(true);
            declaredField.set(finderLiveViewPager, new md2.q4(context, i16));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("LiveViewPagerUtil", e16, "", new Object[0]);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveInfiniteLoopView(Context context, AttributeSet attrs, int i16) throws Resources.NotFoundException {
        super(context, attrs, i16);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.f111139d = "Finder.FinderLiveInfiniteLoopView";
        this.f111142g = new hk(this);
        this.f111143h = new ImageView(getContext());
        this.f111144i = new ImageView(getContext());
        this.f111145m = 5000L;
        this.f111146n = new ik(this);
        this.f111147o = new LinkedList();
        this.f111148p = new LinkedList();
        d(context);
    }
}
