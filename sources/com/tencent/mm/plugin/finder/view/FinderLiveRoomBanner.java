package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0004\b\u0016\u0010\u0017B#\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\b\u0016\u0010\u001aJ\b\u0010\u0004\u001a\u00020\u0003H\u0017J\u0010\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\b\u0010\t\u001a\u0004\u0018\u00010\u0005R\"\u0010\u0011\u001a\u00020\n8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderLiveRoomBanner;", "Lcom/tencent/mm/plugin/finder/view/FinderBaseMediaBanner;", "Landroid/view/ViewGroup;", "", "getContentDescription", "Lv42/c;", "controller", "Loh5/f0;", "setLiveRoomController", "getLiveRoomController", "Lcom/tencent/mm/plugin/finder/view/fq;", "q", "Lcom/tencent/mm/plugin/finder/view/fq;", "getMediaType", "()Lcom/tencent/mm/plugin/finder/view/fq;", "setMediaType", "(Lcom/tencent/mm/plugin/finder/view/fq;)V", "mediaType", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderLiveRoomBanner extends FinderBaseMediaBanner<ViewGroup> {

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public fq mediaType;

    /* renamed from: r, reason: collision with root package name */
    public v42.c f123424r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveRoomBanner(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.mediaType = fq.f124219h;
        FrameLayout frameLayout = new FrameLayout(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout.setLayoutParams(layoutParams);
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        setMediaView(frameLayout);
    }

    @Override // com.tencent.mm.plugin.finder.view.FinderBaseMediaBanner
    public View b() {
        return getMediaView();
    }

    @Override // android.view.View
    public CharSequence getContentDescription() {
        return "";
    }

    /* renamed from: getLiveRoomController, reason: from getter */
    public final v42.c getF123424r() {
        return this.f123424r;
    }

    @Override // com.tencent.mm.plugin.finder.view.FinderBaseMediaBanner
    public fq getMediaType() {
        return this.mediaType;
    }

    public final void setLiveRoomController(v42.c cVar) {
        this.f123424r = cVar;
    }

    @Override // com.tencent.mm.plugin.finder.view.FinderBaseMediaBanner
    public void setMediaType(fq fqVar) {
        kotlin.jvm.internal.o.g(fqVar, "<set-?>");
        this.mediaType = fqVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveRoomBanner(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.mediaType = fq.f124219h;
        FrameLayout frameLayout = new FrameLayout(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout.setLayoutParams(layoutParams);
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        setMediaView(frameLayout);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveRoomBanner(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.mediaType = fq.f124219h;
        FrameLayout frameLayout = new FrameLayout(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout.setLayoutParams(layoutParams);
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        setMediaView(frameLayout);
    }
}
