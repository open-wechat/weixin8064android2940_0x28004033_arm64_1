package mn2;

import com.tencent.tav.coremedia.CMTime;

/* loaded from: classes5.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final long f305958a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.p f305959b;

    /* renamed from: c, reason: collision with root package name */
    public final CMTime f305960c;

    public g(long j16, di5.p callback, CMTime cmTime, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 4) != 0) {
            cmTime = CMTime.fromMs(j16);
            kotlin.jvm.internal.o.f(cmTime, "fromMs(...)");
        }
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlin.jvm.internal.o.g(cmTime, "cmTime");
        this.f305958a = j16;
        this.f305959b = callback;
        this.f305960c = cmTime;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f305958a == gVar.f305958a && kotlin.jvm.internal.o.b(this.f305959b, gVar.f305959b) && kotlin.jvm.internal.o.b(this.f305960c, gVar.f305960c);
    }

    public int hashCode() {
        return (((Long.hashCode(this.f305958a) * 31) + this.f305959b.hashCode()) * 31) + this.f305960c.hashCode();
    }

    public String toString() {
        return "Request(timeMs=" + this.f305958a + ", callback=" + this.f305959b + ", cmTime=" + this.f305960c + ')';
    }
}
