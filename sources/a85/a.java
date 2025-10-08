package a85;

import android.media.MediaFormat;

/* loaded from: classes10.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f1594a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1595b;

    /* renamed from: c, reason: collision with root package name */
    public final MediaFormat f1596c;

    public a(boolean z16, String mime, MediaFormat mediaFormat) {
        kotlin.jvm.internal.o.g(mime, "mime");
        kotlin.jvm.internal.o.g(mediaFormat, "mediaFormat");
        this.f1594a = z16;
        this.f1595b = mime;
        this.f1596c = mediaFormat;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f1594a == aVar.f1594a && kotlin.jvm.internal.o.b(this.f1595b, aVar.f1595b) && kotlin.jvm.internal.o.b(this.f1596c, aVar.f1596c);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.f1594a) * 31) + this.f1595b.hashCode()) * 31) + this.f1596c.hashCode();
    }

    public String toString() {
        return "CodecConfig(encode=" + this.f1594a + ", mime=" + this.f1595b + ", mediaFormat=" + this.f1596c + ')';
    }
}
