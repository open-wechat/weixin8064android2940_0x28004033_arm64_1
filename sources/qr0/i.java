package qr0;

import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;

/* loaded from: classes12.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseTimelineView f339198d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f339199e;

    public i(BaseTimelineView baseTimelineView, boolean z16) {
        this.f339198d = baseTimelineView;
        this.f339199e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f339198d.h(this.f339199e);
    }
}
