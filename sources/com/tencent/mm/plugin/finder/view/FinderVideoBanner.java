package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import kotlin.Metadata;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012B#\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\b\u0011\u0010\u0015J\b\u0010\u0004\u001a\u00020\u0003H\u0017R\"\u0010\f\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderVideoBanner;", "Lcom/tencent/mm/plugin/finder/view/FinderBaseMediaBanner;", "Lcom/tencent/mm/plugin/finder/video/FinderVideoLayout;", "", "getContentDescription", "Lcom/tencent/mm/plugin/finder/view/fq;", "q", "Lcom/tencent/mm/plugin/finder/view/fq;", "getMediaType", "()Lcom/tencent/mm/plugin/finder/view/fq;", "setMediaType", "(Lcom/tencent/mm/plugin/finder/view/fq;)V", "mediaType", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderVideoBanner extends FinderBaseMediaBanner<FinderVideoLayout> {

    /* renamed from: q, reason: from kotlin metadata */
    public fq mediaType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderVideoBanner(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.mediaType = fq.f124217f;
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.b2j, (ViewGroup) this, false);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.video.FinderVideoLayout");
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) viewInflate;
        addView(finderVideoLayout, new FrameLayout.LayoutParams(-1, -1));
        setMediaView(finderVideoLayout);
    }

    @Override // com.tencent.mm.plugin.finder.view.FinderBaseMediaBanner
    public View b() {
        return getMediaView();
    }

    @Override // android.view.View
    public CharSequence getContentDescription() throws Resources.NotFoundException {
        xm2.m7 playInfo;
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) getMediaView().findViewById(R.id.e_k);
        boolean z16 = false;
        if (finderVideoLayout != null && (playInfo = finderVideoLayout.getPlayInfo()) != null && playInfo.f425068h) {
            z16 = true;
        }
        if (z16) {
            String string = getResources().getString(R.string.xf);
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        String string2 = getResources().getString(R.string.x5);
        kotlin.jvm.internal.o.d(string2);
        return string2;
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
    public FinderVideoBanner(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.mediaType = fq.f124217f;
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.b2j, (ViewGroup) this, false);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.video.FinderVideoLayout");
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) viewInflate;
        addView(finderVideoLayout, new FrameLayout.LayoutParams(-1, -1));
        setMediaView(finderVideoLayout);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderVideoBanner(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.mediaType = fq.f124217f;
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.b2j, (ViewGroup) this, false);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.video.FinderVideoLayout");
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) viewInflate;
        addView(finderVideoLayout, new FrameLayout.LayoutParams(-1, -1));
        setMediaView(finderVideoLayout);
    }
}
