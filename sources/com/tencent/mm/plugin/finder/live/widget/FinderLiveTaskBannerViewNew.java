package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveMarqueeTextView;
import kotlin.Metadata;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u00a2\u0006\u0004\b\u001c\u0010\u001dB!\b\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001e\u001a\u00020\u0007\u00a2\u0006\u0004\b\u001c\u0010\u001fJ\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003R\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000f\u001a\u00020\u00078BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000bR*\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016\u00a8\u0006 "}, d2 = {"Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveTaskBannerViewNew;", "Landroid/widget/FrameLayout;", "Lcom/tencent/mm/plugin/finder/live/widget/jk;", "", "str", "Loh5/f0;", "setMarqueeText", "", "h", "Loh5/g;", "getEdge13A", "()I", "edge13A", "i", "getEdge2A", "edge2A", "Lkotlin/Function0;", "m", "Ldi5/a;", "getOnSelectedListener", "()Ldi5/a;", "setOnSelectedListener", "(Ldi5/a;)V", "onSelectedListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveTaskBannerViewNew extends FrameLayout implements jk {

    /* renamed from: d, reason: collision with root package name */
    public View f111177d;

    /* renamed from: e, reason: collision with root package name */
    public FinderLiveMarqueeTextView f111178e;

    /* renamed from: f, reason: collision with root package name */
    public View f111179f;

    /* renamed from: g, reason: collision with root package name */
    public View f111180g;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final oh5.g edge13A;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final oh5.g edge2A;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public di5.a onSelectedListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveTaskBannerViewNew(Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.edge13A = oh5.h.a(new wx(this));
        this.edge2A = oh5.h.a(new xx(this));
        d(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getEdge13A() {
        return ((Number) this.edge13A.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getEdge2A() {
        return ((Number) this.edge2A.getValue()).intValue();
    }

    public final void c(String bannerStr, di5.a onAnimEnd) {
        kotlin.jvm.internal.o.g(bannerStr, "bannerStr");
        kotlin.jvm.internal.o.g(onAnimEnd, "onAnimEnd");
        int iMin = Math.min(com.tencent.mm.ui.nk.b(getContext()).x, com.tencent.mm.ui.nk.b(getContext()).y) - (getEdge2A() * 2);
        View view = this.f111177d;
        if (view == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = iMin;
        view.setLayoutParams(layoutParams);
        FinderLiveMarqueeTextView finderLiveMarqueeTextView = this.f111178e;
        if (finderLiveMarqueeTextView == null) {
            kotlin.jvm.internal.o.o("txtView");
            throw null;
        }
        finderLiveMarqueeTextView.setText(getContext().getString(R.string.mp9));
        View view2 = this.f111177d;
        if (view2 != null) {
            view2.postDelayed(new vx(iMin, this, onAnimEnd, bannerStr), 5000L);
        } else {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
    }

    public final void d(Context context) {
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.dt9, this);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f111177d = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.rv7);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f111178e = (FinderLiveMarqueeTextView) viewFindViewById;
        View view = this.f111177d;
        if (view == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById2 = view.findViewById(R.id.rv9);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f111179f = viewFindViewById2;
        View view2 = this.f111177d;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById3 = view2.findViewById(R.id.rv8);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f111180g = viewFindViewById3;
    }

    public final di5.a getOnSelectedListener() {
        return this.onSelectedListener;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.jk
    public void i(boolean z16) {
        if (!z16) {
            FinderLiveMarqueeTextView finderLiveMarqueeTextView = this.f111178e;
            if (finderLiveMarqueeTextView != null) {
                finderLiveMarqueeTextView.b();
                return;
            } else {
                kotlin.jvm.internal.o.o("txtView");
                throw null;
            }
        }
        di5.a aVar = this.onSelectedListener;
        if (aVar != null) {
            aVar.invoke();
        }
        FinderLiveMarqueeTextView finderLiveMarqueeTextView2 = this.f111178e;
        if (finderLiveMarqueeTextView2 != null) {
            finderLiveMarqueeTextView2.c();
        } else {
            kotlin.jvm.internal.o.o("txtView");
            throw null;
        }
    }

    public final void setMarqueeText(String str) {
        kotlin.jvm.internal.o.g(str, "str");
        FinderLiveMarqueeTextView finderLiveMarqueeTextView = this.f111178e;
        if (finderLiveMarqueeTextView == null) {
            kotlin.jvm.internal.o.o("txtView");
            throw null;
        }
        int i16 = FinderLiveMarqueeTextView.f109653q;
        finderLiveMarqueeTextView.d(str, true);
    }

    public final void setOnSelectedListener(di5.a aVar) {
        this.onSelectedListener = aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveTaskBannerViewNew(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.edge13A = oh5.h.a(new wx(this));
        this.edge2A = oh5.h.a(new xx(this));
        d(context);
    }
}
