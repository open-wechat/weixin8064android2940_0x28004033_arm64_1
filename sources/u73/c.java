package u73;

import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f370755a;

    /* renamed from: b, reason: collision with root package name */
    public final f83.a f370756b;

    /* renamed from: c, reason: collision with root package name */
    public final int f370757c;

    /* renamed from: d, reason: collision with root package name */
    public final int f370758d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f370759e;

    /* renamed from: f, reason: collision with root package name */
    public final int f370760f;

    public c(String username, f83.a dataBuffer, int i16, int i17, boolean z16, int i18) {
        o.g(username, "username");
        o.g(dataBuffer, "dataBuffer");
        this.f370755a = username;
        this.f370756b = dataBuffer;
        this.f370757c = i16;
        this.f370758d = i17;
        this.f370759e = z16;
        this.f370760f = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return o.b(this.f370755a, cVar.f370755a) && o.b(this.f370756b, cVar.f370756b) && this.f370757c == cVar.f370757c && this.f370758d == cVar.f370758d && this.f370759e == cVar.f370759e && this.f370760f == cVar.f370760f;
    }

    public int hashCode() {
        return (((((((((this.f370755a.hashCode() * 31) + this.f370756b.hashCode()) * 31) + Integer.hashCode(this.f370757c)) * 31) + Integer.hashCode(this.f370758d)) * 31) + Boolean.hashCode(this.f370759e)) * 31) + Integer.hashCode(this.f370760f);
    }

    public String toString() {
        return "DecodeResult(username=" + this.f370755a + ", dataBuffer=" + this.f370756b + ", w=" + this.f370757c + ", h=" + this.f370758d + ", screenFrame=" + this.f370759e + ", screenOri=" + this.f370760f + ')';
    }

    public /* synthetic */ c(String str, f83.a aVar, int i16, int i17, boolean z16, int i18, int i19, kotlin.jvm.internal.i iVar) {
        this(str, aVar, i16, i17, z16, (i19 & 32) != 0 ? -1 : i18);
    }
}
