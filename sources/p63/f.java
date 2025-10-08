package p63;

import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f325288a;

    /* renamed from: b, reason: collision with root package name */
    public final String f325289b;

    public f(String mediaId, String tag) {
        o.g(mediaId, "mediaId");
        o.g(tag, "tag");
        this.f325288a = mediaId;
        this.f325289b = tag;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return o.b(this.f325288a, fVar.f325288a) && o.b(this.f325289b, fVar.f325289b);
    }

    public int hashCode() {
        return (this.f325288a.hashCode() * 31) + this.f325289b.hashCode();
    }

    public String toString() {
        return "RecordTask(mediaId=" + this.f325288a + ", tag=" + this.f325289b + ')';
    }
}
