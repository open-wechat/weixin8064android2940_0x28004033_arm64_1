package ko0;

import java.util.List;

/* loaded from: classes5.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final long f291798a;

    /* renamed from: b, reason: collision with root package name */
    public final long f291799b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f291800c;

    /* renamed from: d, reason: collision with root package name */
    public final List f291801d;

    public o(long j16, long j17, boolean z16, List minorLangList) {
        kotlin.jvm.internal.o.g(minorLangList, "minorLangList");
        this.f291798a = j16;
        this.f291799b = j17;
        this.f291800c = z16;
        this.f291801d = minorLangList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f291798a == oVar.f291798a && this.f291799b == oVar.f291799b && this.f291800c == oVar.f291800c && kotlin.jvm.internal.o.b(this.f291801d, oVar.f291801d);
    }

    public int hashCode() {
        return (((((Long.hashCode(this.f291798a) * 31) + Long.hashCode(this.f291799b)) * 31) + Boolean.hashCode(this.f291800c)) * 31) + this.f291801d.hashCode();
    }

    public String toString() {
        return "PartRequestPostParams(audioDataOffset=" + this.f291798a + ", totalAudioDataLength=" + this.f291799b + ", enableMinorLangTrans=" + this.f291800c + ", minorLangList=" + this.f291801d + ')';
    }
}
