package ao0;

import com.tencent.maas.moviecomposing.segments.Segment;

/* loaded from: classes6.dex */
public abstract class i0 {
    public static final boolean a(Segment segment) {
        kotlin.jvm.internal.o.g(segment, "<this>");
        return segment.C() == bg.m.ImageClip || segment.C() == bg.m.MovieClip || segment.C() == bg.m.VideoClip;
    }

    public static final boolean b(Segment segment) {
        kotlin.jvm.internal.o.g(segment, "<this>");
        return segment.C() == bg.m.MovieClip || segment.C() == bg.m.VideoClip;
    }
}
