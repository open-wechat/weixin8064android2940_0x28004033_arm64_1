package n95;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f309452a;

    /* renamed from: b, reason: collision with root package name */
    public int f309453b;

    /* renamed from: c, reason: collision with root package name */
    public int f309454c;

    /* renamed from: d, reason: collision with root package name */
    public long f309455d;

    /* renamed from: e, reason: collision with root package name */
    public long f309456e;

    public a(String tag) {
        o.g(tag, "tag");
        this.f309452a = tag;
    }

    public final boolean a(int i16) {
        Long lValueOf = Long.valueOf((System.currentTimeMillis() - this.f309455d) / 1000);
        if (!(lValueOf.longValue() > 0)) {
            lValueOf = null;
        }
        long jLongValue = lValueOf != null ? lValueOf.longValue() : 1L;
        m2.j("MicroMsg.ILinkVoIP.VideoFrameTracker", "isRenderFailed:" + this.f309456e + ", " + jLongValue + ", " + this.f309455d, null);
        if (this.f309456e != 0) {
            return jLongValue >= ((long) i16) && this.f309455d != 0;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && o.b(this.f309452a, ((a) obj).f309452a);
    }

    public int hashCode() {
        return this.f309452a.hashCode();
    }

    public String toString() {
        return "TraceInfo(tag=" + this.f309452a + ')';
    }
}
