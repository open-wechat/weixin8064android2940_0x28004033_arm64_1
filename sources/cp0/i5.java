package cp0;

import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.ClipStorylineSegmentTimelineView;

/* loaded from: classes12.dex */
public final class i5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ClipStorylineSegmentTimelineView f204855d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ double f204856e;

    public i5(ClipStorylineSegmentTimelineView clipStorylineSegmentTimelineView, double d16) {
        this.f204855d = clipStorylineSegmentTimelineView;
        this.f204856e = d16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = ClipStorylineSegmentTimelineView.f65199z;
        ClipStorylineSegmentTimelineView clipStorylineSegmentTimelineView = this.f204855d;
        qr0.t scrollHelper = clipStorylineSegmentTimelineView.getScrollHelper();
        if (scrollHelper != null) {
            scrollHelper.c(this.f204856e);
        }
        clipStorylineSegmentTimelineView.j();
    }
}
