package c95;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: i, reason: collision with root package name */
    public static final AtomicLong f21092i = new AtomicLong();

    /* renamed from: a, reason: collision with root package name */
    public final int f21093a;

    /* renamed from: b, reason: collision with root package name */
    public final l95.a f21094b;

    /* renamed from: c, reason: collision with root package name */
    public final int f21095c;

    /* renamed from: d, reason: collision with root package name */
    public final int f21096d;

    /* renamed from: e, reason: collision with root package name */
    public final int f21097e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f21098f;

    /* renamed from: g, reason: collision with root package name */
    public final int f21099g;

    /* renamed from: h, reason: collision with root package name */
    public final long f21100h;

    public a(int i16, l95.a dataBuffer, int i17, int i18, int i19, boolean z16, int i26) {
        o.g(dataBuffer, "dataBuffer");
        this.f21093a = i16;
        this.f21094b = dataBuffer;
        this.f21095c = i17;
        this.f21096d = i18;
        this.f21097e = i19;
        this.f21098f = z16;
        this.f21099g = i26;
        this.f21100h = f21092i.incrementAndGet();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f21093a == aVar.f21093a && o.b(this.f21094b, aVar.f21094b) && this.f21095c == aVar.f21095c && this.f21096d == aVar.f21096d && this.f21097e == aVar.f21097e && this.f21098f == aVar.f21098f && this.f21099g == aVar.f21099g;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.f21093a) * 31) + this.f21094b.hashCode()) * 31) + Integer.hashCode(this.f21095c)) * 31) + Integer.hashCode(this.f21096d)) * 31) + Integer.hashCode(this.f21097e)) * 31) + Boolean.hashCode(this.f21098f)) * 31) + Integer.hashCode(this.f21099g);
    }

    public String toString() {
        return "DecodeResult(memberId=" + this.f21093a + ", dataBuffer=" + this.f21094b + ", w=" + this.f21095c + ", h=" + this.f21096d + ", format=" + this.f21097e + ", screenFrame=" + this.f21098f + ", ori=" + this.f21099g + ')';
    }
}
