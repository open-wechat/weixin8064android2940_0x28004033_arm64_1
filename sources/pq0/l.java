package pq0;

import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.MovieTitleSegment;

/* loaded from: classes6.dex */
public final class l extends f {

    /* renamed from: p, reason: collision with root package name */
    public final MovieTitleSegment f329826p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(MovieTitleSegment movieTitleSegment) {
        super(movieTitleSegment);
        kotlin.jvm.internal.o.g(movieTitleSegment, "movieTitleSegment");
        this.f329826p = movieTitleSegment;
    }

    public final boolean x(String colorStyleID) {
        kotlin.jvm.internal.o.g(colorStyleID, "colorStyleID");
        MovieTitleSegment movieTitleSegment = this.f329826p;
        movieTitleSegment.getClass();
        Boolean boolD0 = Boolean.FALSE;
        Timeline timelineD = movieTitleSegment.D();
        if (timelineD != null) {
            boolD0 = MovieTitleSegment.D0(movieTitleSegment, colorStyleID, timelineD);
        }
        return boolD0.booleanValue();
    }
}
