package jp0;

import android.graphics.Rect;
import com.tencent.maas.base.MJID;

/* loaded from: classes12.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final MJID f281677a;

    /* renamed from: b, reason: collision with root package name */
    public final bg.m f281678b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f281679c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f281680d;

    /* renamed from: e, reason: collision with root package name */
    public final Rect f281681e;

    public p(MJID segmentId, bg.m segmentType, Rect cachedFrame, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(segmentId, "segmentId");
        kotlin.jvm.internal.o.g(segmentType, "segmentType");
        kotlin.jvm.internal.o.g(cachedFrame, "cachedFrame");
        this.f281677a = segmentId;
        this.f281678b = segmentType;
        this.f281679c = z16;
        this.f281680d = z17;
        this.f281681e = cachedFrame;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.o.b(p.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.timeline.StorylineSegmentInfo");
        p pVar = (p) obj;
        return kotlin.jvm.internal.o.b(this.f281677a, pVar.f281677a) && this.f281678b == pVar.f281678b && kotlin.jvm.internal.o.b(this.f281681e, pVar.f281681e);
    }

    public int hashCode() {
        return (((this.f281677a.hashCode() * 31) + this.f281678b.hashCode()) * 31) + this.f281681e.hashCode();
    }
}
