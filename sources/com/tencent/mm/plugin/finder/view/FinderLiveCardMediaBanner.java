package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderLiveCardMediaLayout;
import kotlin.Metadata;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012B#\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\b\u0011\u0010\u0015J\b\u0010\u0004\u001a\u00020\u0003H\u0017R\"\u0010\f\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderLiveCardMediaBanner;", "Lcom/tencent/mm/plugin/finder/view/FinderBaseMediaBanner;", "Lcom/tencent/mm/plugin/finder/video/FinderLiveCardMediaLayout;", "", "getContentDescription", "Lcom/tencent/mm/plugin/finder/view/fq;", "q", "Lcom/tencent/mm/plugin/finder/view/fq;", "getMediaType", "()Lcom/tencent/mm/plugin/finder/view/fq;", "setMediaType", "(Lcom/tencent/mm/plugin/finder/view/fq;)V", "mediaType", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderLiveCardMediaBanner extends FinderBaseMediaBanner<FinderLiveCardMediaLayout> {

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public fq mediaType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveCardMediaBanner(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.mediaType = fq.f124220i;
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.f45087e60, (ViewGroup) this, false);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.video.FinderLiveCardMediaLayout");
        FinderLiveCardMediaLayout finderLiveCardMediaLayout = (FinderLiveCardMediaLayout) viewInflate;
        addView(finderLiveCardMediaLayout, new FrameLayout.LayoutParams(-1, -1));
        setMediaView(finderLiveCardMediaLayout);
    }

    @Override // com.tencent.mm.plugin.finder.view.FinderBaseMediaBanner
    public View b() {
        return getMediaView();
    }

    @Override // android.view.View
    public CharSequence getContentDescription() {
        return "";
    }

    @Override // com.tencent.mm.plugin.finder.view.FinderBaseMediaBanner
    public fq getMediaType() {
        return this.mediaType;
    }

    @Override // com.tencent.mm.plugin.finder.view.FinderBaseMediaBanner
    public void setMediaType(fq fqVar) {
        kotlin.jvm.internal.o.g(fqVar, "<set-?>");
        this.mediaType = fqVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveCardMediaBanner(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.mediaType = fq.f124220i;
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.f45087e60, (ViewGroup) this, false);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.video.FinderLiveCardMediaLayout");
        FinderLiveCardMediaLayout finderLiveCardMediaLayout = (FinderLiveCardMediaLayout) viewInflate;
        addView(finderLiveCardMediaLayout, new FrameLayout.LayoutParams(-1, -1));
        setMediaView(finderLiveCardMediaLayout);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveCardMediaBanner(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.mediaType = fq.f124220i;
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.f45087e60, (ViewGroup) this, false);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.video.FinderLiveCardMediaLayout");
        FinderLiveCardMediaLayout finderLiveCardMediaLayout = (FinderLiveCardMediaLayout) viewInflate;
        addView(finderLiveCardMediaLayout, new FrameLayout.LayoutParams(-1, -1));
        setMediaView(finderLiveCardMediaLayout);
    }
}
