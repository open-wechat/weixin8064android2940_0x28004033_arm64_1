package cp0;

import com.tencent.maas.moviecomposing.layout.OffsetRange;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.timeline.TimelineAdapterInnerContainer;

/* loaded from: classes12.dex */
public final class z4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a5 f205133d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ OffsetRange f205134e;

    public z4(a5 a5Var, double d16, OffsetRange offsetRange) {
        this.f205133d = a5Var;
        this.f205134e = offsetRange;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TimelineAdapterInnerContainer timelineAdapterInnerContainer = this.f205133d.f204723e;
        timelineAdapterInnerContainer.getClass();
        OffsetRange offsetRange = this.f205134e;
        kotlin.jvm.internal.o.g(offsetRange, "offsetRange");
        timelineAdapterInnerContainer.invalidate();
    }
}
