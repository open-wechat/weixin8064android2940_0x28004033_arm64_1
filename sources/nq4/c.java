package nq4;

import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f313354a;

    /* renamed from: b, reason: collision with root package name */
    public final String f313355b;

    /* renamed from: c, reason: collision with root package name */
    public final int f313356c;

    /* renamed from: d, reason: collision with root package name */
    public final int f313357d;

    public c(String content, String match, int i16, int i17) {
        o.g(content, "content");
        o.g(match, "match");
        this.f313354a = content;
        this.f313355b = match;
        this.f313356c = i16;
        this.f313357d = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return o.b(this.f313354a, cVar.f313354a) && o.b(this.f313355b, cVar.f313355b) && this.f313356c == cVar.f313356c && this.f313357d == cVar.f313357d;
    }

    public int hashCode() {
        return (((((this.f313354a.hashCode() * 31) + this.f313355b.hashCode()) * 31) + Integer.hashCode(this.f313356c)) * 31) + Integer.hashCode(this.f313357d);
    }

    public String toString() {
        return "WeTypeVoiceToTextAfterSendText(content=" + this.f313354a + ", match=" + this.f313355b + ", interval=" + this.f313356c + ", maxTime=" + this.f313357d + ')';
    }
}
