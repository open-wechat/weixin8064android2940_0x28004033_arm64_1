package fn2;

import sf2.d3;

/* loaded from: classes14.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f232100a;

    /* renamed from: b, reason: collision with root package name */
    public final d3 f232101b;

    /* renamed from: c, reason: collision with root package name */
    public final d3 f232102c;

    /* renamed from: d, reason: collision with root package name */
    public final dm.g f232103d;

    public g(boolean z16, d3 d3Var, d3 d3Var2, dm.g gVar) {
        this.f232100a = z16;
        this.f232101b = d3Var;
        this.f232102c = d3Var2;
        this.f232103d = gVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f232100a == gVar.f232100a && kotlin.jvm.internal.o.b(this.f232101b, gVar.f232101b) && kotlin.jvm.internal.o.b(this.f232102c, gVar.f232102c) && kotlin.jvm.internal.o.b(this.f232103d, gVar.f232103d);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.f232100a) * 31;
        d3 d3Var = this.f232101b;
        int iHashCode2 = (iHashCode + (d3Var == null ? 0 : d3Var.hashCode())) * 31;
        d3 d3Var2 = this.f232102c;
        int iHashCode3 = (iHashCode2 + (d3Var2 == null ? 0 : d3Var2.hashCode())) * 31;
        dm.g gVar = this.f232103d;
        return iHashCode3 + (gVar != null ? gVar.hashCode() : 0);
    }

    public String toString() {
        return "DownloaderResult(isDownloaderOnStart=" + this.f232100a + ", mediaCacheOneStart=" + this.f232101b + ", mediaCacheOnStop=" + this.f232102c + ", downloaderResultOnStop=" + this.f232103d + ')';
    }
}
