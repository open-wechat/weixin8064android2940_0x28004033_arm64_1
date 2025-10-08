package ob4;

import com.tencent.mm.plugin.vlog.model.p1;

/* loaded from: classes13.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f317692a;

    /* renamed from: b, reason: collision with root package name */
    public final p1 f317693b;

    /* renamed from: c, reason: collision with root package name */
    public final im0.f f317694c;

    /* renamed from: d, reason: collision with root package name */
    public final km0.a f317695d;

    /* renamed from: e, reason: collision with root package name */
    public final long f317696e;

    /* renamed from: f, reason: collision with root package name */
    public final long f317697f;

    public d(int i16, p1 material, im0.f decoder, km0.a mediaExtractor, long j16, long j17) {
        kotlin.jvm.internal.o.g(material, "material");
        kotlin.jvm.internal.o.g(decoder, "decoder");
        kotlin.jvm.internal.o.g(mediaExtractor, "mediaExtractor");
        this.f317692a = i16;
        this.f317693b = material;
        this.f317694c = decoder;
        this.f317695d = mediaExtractor;
        this.f317696e = j16;
        this.f317697f = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f317692a == dVar.f317692a && kotlin.jvm.internal.o.b(this.f317693b, dVar.f317693b) && kotlin.jvm.internal.o.b(this.f317694c, dVar.f317694c) && kotlin.jvm.internal.o.b(this.f317695d, dVar.f317695d) && this.f317696e == dVar.f317696e && this.f317697f == dVar.f317697f;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.f317692a) * 31) + this.f317693b.hashCode()) * 31) + this.f317694c.hashCode()) * 31) + this.f317695d.hashCode()) * 31) + Long.hashCode(this.f317696e)) * 31) + Long.hashCode(this.f317697f);
    }

    public String toString() {
        return "VideoDecoder(index=" + this.f317692a + ", material=" + this.f317693b + ", decoder=" + this.f317694c + ", mediaExtractor=" + this.f317695d + ", startTime=" + this.f317696e + ", endTime=" + this.f317697f + ')';
    }
}
