package l65;

import com.tencent.tav.coremedia.CMTime;

/* loaded from: classes5.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final long f296168a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.p f296169b;

    /* renamed from: c, reason: collision with root package name */
    public final CMTime f296170c;

    public d(long j16, di5.p callback, CMTime cmTime, int i16, kotlin.jvm.internal.i iVar) {
        cmTime = (i16 & 4) != 0 ? new CMTime(j16, 1000) : cmTime;
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlin.jvm.internal.o.g(cmTime, "cmTime");
        this.f296168a = j16;
        this.f296169b = callback;
        this.f296170c = cmTime;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f296168a == dVar.f296168a && kotlin.jvm.internal.o.b(this.f296169b, dVar.f296169b) && kotlin.jvm.internal.o.b(this.f296170c, dVar.f296170c);
    }

    public int hashCode() {
        return (((Long.hashCode(this.f296168a) * 31) + this.f296169b.hashCode()) * 31) + this.f296170c.hashCode();
    }

    public String toString() {
        return "Request(timeMs=" + this.f296168a + ", callback=" + this.f296169b + ", cmTime=" + this.f296170c + ')';
    }
}
