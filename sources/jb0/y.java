package jb0;

import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;

/* loaded from: classes6.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final String f279023a;

    /* renamed from: b, reason: collision with root package name */
    public final String f279024b;

    /* renamed from: c, reason: collision with root package name */
    public final long f279025c;

    /* renamed from: d, reason: collision with root package name */
    public final long f279026d;

    /* renamed from: e, reason: collision with root package name */
    public final GalleryItem$MediaItem f279027e;

    /* renamed from: f, reason: collision with root package name */
    public double f279028f;

    /* renamed from: g, reason: collision with root package name */
    public final int f279029g;

    public y(String id6, String originPath, long j16, long j17, GalleryItem$MediaItem galleryItem$MediaItem, double d16, int i16) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(originPath, "originPath");
        this.f279023a = id6;
        this.f279024b = originPath;
        this.f279025c = j16;
        this.f279026d = j17;
        this.f279027e = galleryItem$MediaItem;
        this.f279028f = d16;
        this.f279029g = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return kotlin.jvm.internal.o.b(this.f279023a, yVar.f279023a) && kotlin.jvm.internal.o.b(this.f279024b, yVar.f279024b) && this.f279025c == yVar.f279025c && this.f279026d == yVar.f279026d && kotlin.jvm.internal.o.b(this.f279027e, yVar.f279027e) && Double.compare(this.f279028f, yVar.f279028f) == 0 && this.f279029g == yVar.f279029g;
    }

    public int hashCode() {
        int iHashCode = ((((((this.f279023a.hashCode() * 31) + this.f279024b.hashCode()) * 31) + Long.hashCode(this.f279025c)) * 31) + Long.hashCode(this.f279026d)) * 31;
        GalleryItem$MediaItem galleryItem$MediaItem = this.f279027e;
        return ((((iHashCode + (galleryItem$MediaItem == null ? 0 : galleryItem$MediaItem.hashCode())) * 31) + Double.hashCode(this.f279028f)) * 31) + Integer.hashCode(this.f279029g);
    }

    public String toString() {
        return "SegmentClipData(id=" + this.f279023a + ", originPath=" + this.f279024b + ", clipDurationMS=" + this.f279025c + ", totalDurationMS=" + this.f279026d + ", mediaItem=" + this.f279027e + ", clipRangeStartTimeMS=" + this.f279028f + ", minThumbViewCount=" + this.f279029g + ')';
    }
}
