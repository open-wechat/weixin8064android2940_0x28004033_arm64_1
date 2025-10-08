package jp0;

import com.tencent.maas.moviecomposing.layout.OffsetRange;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.timeline.TimelineAdapterInnerContainer;

/* loaded from: classes12.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f f281650d;

    /* renamed from: e */
    public final /* synthetic */ OffsetRange f281651e;

    public d(f fVar, double d16, OffsetRange offsetRange) {
        this.f281650d = fVar;
        this.f281651e = offsetRange;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TimelineAdapterInnerContainer timelineAdapterInnerContainerH = this.f281650d.h();
        OffsetRange offsetRange = this.f281651e;
        kotlin.jvm.internal.o.g(offsetRange, "offsetRange");
        timelineAdapterInnerContainerH.invalidate();
    }
}
