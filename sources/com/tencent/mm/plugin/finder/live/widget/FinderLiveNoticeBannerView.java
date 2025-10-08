package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveMarqueeTextView;
import kotlin.Metadata;
import wq4.rv1;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0007\u0010\bB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\b\u0007\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveNoticeBannerView;", "Landroid/widget/FrameLayout;", "Lcom/tencent/mm/plugin/finder/live/widget/jk;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveNoticeBannerView extends FrameLayout implements jk {

    /* renamed from: d */
    public View f111159d;

    /* renamed from: e */
    public FinderLiveMarqueeTextView f111160e;

    /* renamed from: f */
    public final int f111161f;

    /* renamed from: g */
    public int f111162g;

    /* renamed from: h */
    public rv1 f111163h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveNoticeBannerView(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f111161f = 1;
        a(context);
    }

    public final void a(Context context) {
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.e56, this);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f111159d = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.tdl);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f111160e = (FinderLiveMarqueeTextView) viewFindViewById;
    }

    public final void b(rv1 rv1Var) {
        this.f111163h = rv1Var;
        FinderLiveMarqueeTextView finderLiveMarqueeTextView = this.f111160e;
        if (finderLiveMarqueeTextView == null) {
            kotlin.jvm.internal.o.o("noticeItemTxt");
            throw null;
        }
        finderLiveMarqueeTextView.f();
        FinderLiveMarqueeTextView finderLiveMarqueeTextView2 = this.f111160e;
        if (finderLiveMarqueeTextView2 == null) {
            kotlin.jvm.internal.o.o("noticeItemTxt");
            throw null;
        }
        finderLiveMarqueeTextView2.post(new Cdo(this, rv1Var));
        if (this.f111162g == 0) {
            this.f111162g = this.f111161f;
        } else {
            this.f111162g = 0;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.jk
    public void i(boolean z16) {
        if (z16) {
            b(this.f111163h);
            return;
        }
        FinderLiveMarqueeTextView finderLiveMarqueeTextView = this.f111160e;
        if (finderLiveMarqueeTextView != null) {
            finderLiveMarqueeTextView.f();
        } else {
            kotlin.jvm.internal.o.o("noticeItemTxt");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveNoticeBannerView(Context context, AttributeSet attrs) {
        super(context, attrs);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.f111161f = 1;
        a(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveNoticeBannerView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attrs, "attrs");
        this.f111161f = 1;
        a(context);
    }
}
