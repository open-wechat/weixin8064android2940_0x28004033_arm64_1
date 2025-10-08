package d95;

import android.media.MediaFormat;

/* loaded from: classes10.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f209315a;

    /* renamed from: b, reason: collision with root package name */
    public final String f209316b;

    /* renamed from: c, reason: collision with root package name */
    public final MediaFormat f209317c;

    public a(boolean z16, String mime, MediaFormat mediaFormat) {
        kotlin.jvm.internal.o.g(mime, "mime");
        kotlin.jvm.internal.o.g(mediaFormat, "mediaFormat");
        this.f209315a = z16;
        this.f209316b = mime;
        this.f209317c = mediaFormat;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f209315a == aVar.f209315a && kotlin.jvm.internal.o.b(this.f209316b, aVar.f209316b) && kotlin.jvm.internal.o.b(this.f209317c, aVar.f209317c);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.f209315a) * 31) + this.f209316b.hashCode()) * 31) + this.f209317c.hashCode();
    }

    public String toString() {
        return "CodecConfig(encode=" + this.f209315a + ", mime=" + this.f209316b + ", mediaFormat=" + this.f209317c + ')';
    }
}
