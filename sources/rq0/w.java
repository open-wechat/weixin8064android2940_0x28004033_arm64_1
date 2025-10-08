package rq0;

import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.segments.Segment;

/* loaded from: classes6.dex */
public final class w implements com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ao0.p f348439a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Segment f348440b;

    public w(ao0.p pVar, Segment segment) {
        this.f348439a = pVar;
        this.f348440b = segment;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o
    public void onResult(Object result) {
        kotlin.jvm.internal.o.g(result, "result");
        if (kotlin.jvm.internal.o.b(result instanceof Boolean ? (Boolean) result : null, Boolean.TRUE)) {
            MJTimeRange mJTimeRangeB = this.f348440b.B();
            kotlin.jvm.internal.o.f(mJTimeRangeB, "getPresentationTimeRange(...)");
            ao0.t.a(this.f348439a, mJTimeRangeB);
        }
    }
}
