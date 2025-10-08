package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.view.recyclerview.HorizontalRecyclerView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u00105\u001a\u000204\u0012\b\u00107\u001a\u0004\u0018\u000106\u00a2\u0006\u0004\b8\u00109B#\b\u0016\u0012\u0006\u00105\u001a\u000204\u0012\b\u00107\u001a\u0004\u0018\u000106\u0012\u0006\u0010:\u001a\u00020\u0007\u00a2\u0006\u0004\b8\u0010;J\u001a\u0010\u0006\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002J\u001a\u0010\b\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0002J\u0006\u0010\n\u001a\u00020\tR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010&\u001a\u00020\u001b8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!R\u0017\u0010,\u001a\u00020'8\u0006\u00a2\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103\u00a8\u0006<"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderSnsHeaderView;", "Landroid/widget/FrameLayout;", "Lkotlin/Function1;", "", "Loh5/f0;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnInterceptListener", "", "setVisibilityChangedListener", "Landroidx/recyclerview/widget/m2;", "getItemDecoration", "Lcom/tencent/mm/view/recyclerview/HorizontalRecyclerView;", "e", "Lcom/tencent/mm/view/recyclerview/HorizontalRecyclerView;", "getRecyclerView", "()Lcom/tencent/mm/view/recyclerview/HorizontalRecyclerView;", "setRecyclerView", "(Lcom/tencent/mm/view/recyclerview/HorizontalRecyclerView;)V", "recyclerView", "Landroidx/recyclerview/widget/LinearLayoutManager;", "f", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLayoutManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "layoutManager", "Landroid/view/View;", "g", "Landroid/view/View;", "getContentView", "()Landroid/view/View;", "setContentView", "(Landroid/view/View;)V", "contentView", "i", "getClearBtn", "setClearBtn", "clearBtn", "Ls65/w;", "m", "Ls65/w;", "getViewCallback", "()Ls65/w;", "viewCallback", "Lcom/tencent/mm/plugin/finder/view/oi;", "presenter", "Lcom/tencent/mm/plugin/finder/view/oi;", "getPresenter", "()Lcom/tencent/mm/plugin/finder/view/oi;", "setPresenter", "(Lcom/tencent/mm/plugin/finder/view/oi;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class FinderSnsHeaderView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final String f123642d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public HorizontalRecyclerView recyclerView;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public LinearLayoutManager layoutManager;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public View contentView;

    /* renamed from: h, reason: collision with root package name */
    public di5.l f123646h;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public View clearBtn;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final s65.w viewCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderSnsHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f123642d = "Finder.FinderSnsHeaderView";
        this.viewCallback = new zi(this);
    }

    public final void a() {
        nt0.w1.k();
        getPresenter().getClass();
        throw null;
    }

    public final View getClearBtn() {
        View view = this.clearBtn;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("clearBtn");
        throw null;
    }

    public final View getContentView() {
        View view = this.contentView;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("contentView");
        throw null;
    }

    public final androidx.recyclerview.widget.m2 getItemDecoration() {
        return new pi(this);
    }

    public final LinearLayoutManager getLayoutManager() {
        LinearLayoutManager linearLayoutManager = this.layoutManager;
        if (linearLayoutManager != null) {
            return linearLayoutManager;
        }
        kotlin.jvm.internal.o.o("layoutManager");
        throw null;
    }

    public final oi getPresenter() {
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    public final HorizontalRecyclerView getRecyclerView() {
        HorizontalRecyclerView horizontalRecyclerView = this.recyclerView;
        if (horizontalRecyclerView != null) {
            return horizontalRecyclerView;
        }
        kotlin.jvm.internal.o.o("recyclerView");
        throw null;
    }

    public final s65.w getViewCallback() {
        return this.viewCallback;
    }

    public final void setClearBtn(View view) {
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.clearBtn = view;
    }

    public final void setContentView(View view) {
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.contentView = view;
    }

    public final void setLayoutManager(LinearLayoutManager linearLayoutManager) {
        kotlin.jvm.internal.o.g(linearLayoutManager, "<set-?>");
        this.layoutManager = linearLayoutManager;
    }

    public final void setOnInterceptListener(di5.l listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        getRecyclerView().setOnInterceptChangedListener(listener);
    }

    public final void setPresenter(oi oiVar) {
        kotlin.jvm.internal.o.g(oiVar, "<set-?>");
    }

    public final void setRecyclerView(HorizontalRecyclerView horizontalRecyclerView) {
        kotlin.jvm.internal.o.g(horizontalRecyclerView, "<set-?>");
        this.recyclerView = horizontalRecyclerView;
    }

    public final void setVisibilityChangedListener(di5.l listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f123646h = listener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderSnsHeaderView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f123642d = "Finder.FinderSnsHeaderView";
        this.viewCallback = new zi(this);
    }
}
