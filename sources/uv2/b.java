package uv2;

import kotlin.jvm.internal.o;
import vt2.k1;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final k1 f376238a;

    /* renamed from: b, reason: collision with root package name */
    public final String f376239b;

    /* renamed from: c, reason: collision with root package name */
    public final String f376240c;

    public b(k1 videoInfo, String shareUrl, String shareThumbUrl) {
        o.g(videoInfo, "videoInfo");
        o.g(shareUrl, "shareUrl");
        o.g(shareThumbUrl, "shareThumbUrl");
        this.f376238a = videoInfo;
        this.f376239b = shareUrl;
        this.f376240c = shareThumbUrl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f376238a, bVar.f376238a) && o.b(this.f376239b, bVar.f376239b) && o.b(this.f376240c, bVar.f376240c);
    }

    public int hashCode() {
        return (((this.f376238a.hashCode() * 31) + this.f376239b.hashCode()) * 31) + this.f376240c.hashCode();
    }

    public String toString() {
        return "VideoShareInfo(videoInfo=" + this.f376238a + ", shareUrl=" + this.f376239b + ", shareThumbUrl=" + this.f376240c + ')';
    }
}
