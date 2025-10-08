package com.tencent.mm.view;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e2;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.v2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.shadow.core.common.HostConstants;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import s65.l2;
import s65.n2;
import s65.o1;
import s65.o2;
import s65.p2;
import s65.q2;
import s65.s2;
import s65.t2;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0003o`\u0004B\u001b\b\u0016\u0012\u0006\u0010h\u001a\u00020g\u0012\b\u0010j\u001a\u0004\u0018\u00010i\u00a2\u0006\u0004\bk\u0010lB#\b\u0016\u0012\u0006\u0010h\u001a\u00020g\u0012\b\u0010j\u001a\u0004\u0018\u00010i\u0012\u0006\u0010m\u001a\u00020\b\u00a2\u0006\u0004\bk\u0010nJ\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004R\u0017\u0010\r\u001a\u00020\b8\u0006\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0019\u001a\u00020\u00148\u0006\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010&\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010\n\u001a\u0004\b#\u0010\f\"\u0004\b$\u0010%R$\u0010.\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u00103\u001a\u00020/2\u0006\u00100\u001a\u00020/8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0017\u0010D\u001a\u00020?8\u0006\u00a2\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010I\u001a\u00020\u00038\u0006\u00a2\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR.\u0010Q\u001a\u0004\u0018\u00010J2\b\u00100\u001a\u0004\u0018\u00010J8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u001d\u0010W\u001a\u0004\u0018\u00010R8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR:\u0010_\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010X2\u000e\u00100\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010X8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R$\u0010a\u001a\u0004\u0018\u00010`8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010f\u00a8\u0006p"}, d2 = {"Lcom/tencent/mm/view/MediaBanner;", "Landroidx/recyclerview/widget/h3;", "VH", "Landroid/widget/FrameLayout;", "Ls65/o2;", "style", "Loh5/f0;", "setIndicatorStyle", "", "e", "I", "getIndicatorHeight", "()I", "indicatorHeight", "f", "Ls65/o2;", "getStyle", "()Ls65/o2;", "setStyle", "(Ls65/o2;)V", "Landroidx/recyclerview/widget/LinearLayoutManager;", "g", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", HostConstants.MANAGER_APPID, "Ls65/o1;", "h", "Ls65/o1;", "getIndicator", "()Ls65/o1;", "setIndicator", "(Ls65/o1;)V", "indicator", "i", "getFocusPosition", "setFocusPosition", "(I)V", "focusPosition", "Landroidx/recyclerview/widget/RecyclerView;", "m", "Landroidx/recyclerview/widget/RecyclerView;", "getParentRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "setParentRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "parentRecyclerView", "", "value", "n", "Z", "isAutoPlay", "()Z", "setAutoPlay", "(Z)V", "Landroidx/recyclerview/widget/e2;", "o", "Landroidx/recyclerview/widget/e2;", "getDataObserver", "()Landroidx/recyclerview/widget/e2;", "setDataObserver", "(Landroidx/recyclerview/widget/e2;)V", "dataObserver", "Lcom/tencent/mm/view/RecyclerHorizontalViewPager;", "p", "Lcom/tencent/mm/view/RecyclerHorizontalViewPager;", "getPagerView", "()Lcom/tencent/mm/view/RecyclerHorizontalViewPager;", "pagerView", "q", "Landroid/widget/FrameLayout;", "getPagerViewContainer", "()Landroid/widget/FrameLayout;", "pagerViewContainer", "Landroidx/recyclerview/widget/v2;", "r", "Landroidx/recyclerview/widget/v2;", "getViewPool", "()Landroidx/recyclerview/widget/v2;", "setViewPool", "(Landroidx/recyclerview/widget/v2;)V", "viewPool", "Landroid/widget/LinearLayout;", "s", "Loh5/g;", "getContainer", "()Landroid/widget/LinearLayout;", "container", "Landroidx/recyclerview/widget/c2;", "u", "Landroidx/recyclerview/widget/c2;", "getAdapter", "()Landroidx/recyclerview/widget/c2;", "setAdapter", "(Landroidx/recyclerview/widget/c2;)V", "adapter", "Ls65/n2;", "pageChangeCallback", "Ls65/n2;", "getPageChangeCallback", "()Ls65/n2;", "setPageChangeCallback", "(Ls65/n2;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "s65/m2", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class MediaBanner<VH extends h3> extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final int f200029d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final int indicatorHeight;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public o2 style;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final LinearLayoutManager manager;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public o1 indicator;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public int focusPosition;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public RecyclerView parentRecyclerView;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public boolean isAutoPlay;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public e2 dataObserver;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public final RecyclerHorizontalViewPager pagerView;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public final FrameLayout pagerViewContainer;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public v2 viewPool;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public final g container;

    /* renamed from: t, reason: collision with root package name */
    public final q3 f200042t;

    /* renamed from: u, reason: collision with root package name and from kotlin metadata */
    public c2 adapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaBanner(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f200029d = (int) getResources().getDimension(R.dimen.f36550dv);
        this.indicatorHeight = (int) getResources().getDimension(R.dimen.f36518cz);
        this.style = o2.f352573d;
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context2);
        this.manager = linearLayoutManager;
        Context context3 = getContext();
        o.f(context3, "getContext(...)");
        this.indicator = new MediaBannerIndicator(context3);
        this.dataObserver = new q2(this);
        t2 t2Var = new t2(this, getContext());
        this.pagerView = t2Var;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.pagerViewContainer = frameLayout;
        this.container = h.a(new p2(this));
        t2Var.setHasFixedSize(false);
        linearLayoutManager.f7557u = 3;
        linearLayoutManager.setItemPrefetchEnabled(true);
        linearLayoutManager.Q(0);
        t2Var.setLayoutManager(linearLayoutManager);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        LinearLayout container = getContainer();
        if (container != null) {
            container.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        }
        setIndicatorStyle(this.style);
        t2Var.setOnInterceptTouchEvent(new l2(this));
        this.f200042t = new q3(Looper.getMainLooper(), new s2(this));
    }

    public final void a(int i16, boolean z16) {
        RecyclerHorizontalViewPager recyclerHorizontalViewPager = this.pagerView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerHorizontalViewPager, arrayList.toArray(), "com/tencent/mm/view/MediaBanner", "smoothScrollTo", "(IZ)V", "Undefined", "smoothScrollToPosition", "(I)V");
        recyclerHorizontalViewPager.b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerHorizontalViewPager, "com/tencent/mm/view/MediaBanner", "smoothScrollTo", "(IZ)V", "Undefined", "smoothScrollToPosition", "(I)V");
        recyclerHorizontalViewPager.f1(i16, true, z16);
    }

    public void b() {
        m2.j("MicroMsg.MediaBanner", "[startLoopPlay] isAutoPlay:" + this.isAutoPlay, null);
        q3 q3Var = this.f200042t;
        q3Var.removeMessages(1);
        q3Var.sendEmptyMessageDelayed(1, 2500L);
    }

    public void c() {
        m2.j("MicroMsg.MediaBanner", "[stopLoopPlay] isAutoPlay:" + this.isAutoPlay, null);
        this.f200042t.removeMessages(1);
    }

    public final c2 getAdapter() {
        return this.adapter;
    }

    public final LinearLayout getContainer() {
        return (LinearLayout) this.container.getValue();
    }

    public final e2 getDataObserver() {
        return this.dataObserver;
    }

    public final int getFocusPosition() {
        return this.focusPosition;
    }

    public final o1 getIndicator() {
        return this.indicator;
    }

    public final int getIndicatorHeight() {
        return this.indicatorHeight;
    }

    public final LinearLayoutManager getManager() {
        return this.manager;
    }

    public final n2 getPageChangeCallback() {
        return null;
    }

    public final RecyclerHorizontalViewPager getPagerView() {
        return this.pagerView;
    }

    public final FrameLayout getPagerViewContainer() {
        return this.pagerViewContainer;
    }

    public final RecyclerView getParentRecyclerView() {
        return this.parentRecyclerView;
    }

    public final o2 getStyle() {
        return this.style;
    }

    public final v2 getViewPool() {
        return this.viewPool;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.isAutoPlay) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
    }

    public final void setAdapter(c2 c2Var) {
        this.adapter = c2Var;
        this.pagerView.setAdapter(c2Var);
        c2 c2Var2 = this.adapter;
        if (c2Var2 != null) {
            c2Var2.registerAdapterDataObserver(this.dataObserver);
        }
    }

    public final void setAutoPlay(boolean z16) {
        this.isAutoPlay = z16;
        if (z16) {
            b();
        } else {
            c();
        }
    }

    public final void setDataObserver(e2 e2Var) {
        o.g(e2Var, "<set-?>");
        this.dataObserver = e2Var;
    }

    public final void setFocusPosition(int i16) {
        this.focusPosition = i16;
    }

    public final void setIndicator(o1 o1Var) {
        o.g(o1Var, "<set-?>");
        this.indicator = o1Var;
    }

    public final void setIndicatorStyle(o2 style) {
        o.g(style, "style");
        this.style = style;
        int iOrdinal = style.ordinal();
        int i16 = this.indicatorHeight;
        RecyclerHorizontalViewPager recyclerHorizontalViewPager = this.pagerView;
        FrameLayout frameLayout = this.pagerViewContainer;
        if (iOrdinal == 0) {
            LinearLayout container = getContainer();
            if (container != null) {
                container.setOrientation(1);
                container.setGravity(49);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 17;
                frameLayout.addView(recyclerHorizontalViewPager, layoutParams);
                container.addView(frameLayout, new LinearLayout.LayoutParams(-1, -2));
                View view = this.indicator.getView();
                if (view instanceof LinearLayout) {
                    ((LinearLayout) view).setGravity(17);
                }
                container.addView(this.indicator.getView(), new LinearLayout.LayoutParams(-1, i16));
                container.setGravity(17);
                addView(container, new FrameLayout.LayoutParams(-1, -1));
                return;
            }
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                return;
            }
            frameLayout.removeView(this.indicator.getView());
            LinearLayout container2 = getContainer();
            if (container2 != null) {
                container2.removeView(this.indicator.getView());
            }
            removeView(this.indicator.getView());
            return;
        }
        frameLayout.addView(recyclerHorizontalViewPager);
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, i16);
        layoutParams2.bottomMargin = this.f200029d;
        layoutParams2.gravity = 81;
        View view2 = this.indicator.getView();
        if (view2 instanceof LinearLayout) {
            ((LinearLayout) view2).setGravity(81);
        }
        addView(this.indicator.getView(), layoutParams2);
    }

    public final void setPageChangeCallback(n2 n2Var) {
    }

    public final void setParentRecyclerView(RecyclerView recyclerView) {
        this.parentRecyclerView = recyclerView;
    }

    public final void setStyle(o2 o2Var) {
        o.g(o2Var, "<set-?>");
        this.style = o2Var;
    }

    public final void setViewPool(v2 v2Var) {
        this.viewPool = v2Var;
        this.pagerView.setRecycledViewPool(v2Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaBanner(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f200029d = (int) getResources().getDimension(R.dimen.f36550dv);
        this.indicatorHeight = (int) getResources().getDimension(R.dimen.f36518cz);
        this.style = o2.f352573d;
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context2);
        this.manager = linearLayoutManager;
        Context context3 = getContext();
        o.f(context3, "getContext(...)");
        this.indicator = new MediaBannerIndicator(context3);
        this.dataObserver = new q2(this);
        t2 t2Var = new t2(this, getContext());
        this.pagerView = t2Var;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.pagerViewContainer = frameLayout;
        this.container = h.a(new p2(this));
        t2Var.setHasFixedSize(false);
        linearLayoutManager.f7557u = 3;
        linearLayoutManager.setItemPrefetchEnabled(true);
        linearLayoutManager.Q(0);
        t2Var.setLayoutManager(linearLayoutManager);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        LinearLayout container = getContainer();
        if (container != null) {
            container.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        }
        setIndicatorStyle(this.style);
        t2Var.setOnInterceptTouchEvent(new l2(this));
        this.f200042t = new q3(Looper.getMainLooper(), new s2(this));
    }
}
