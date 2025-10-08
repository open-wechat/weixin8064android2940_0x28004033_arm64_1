package xh0;

/* loaded from: classes3.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public int f423647a;

    /* renamed from: b, reason: collision with root package name */
    public int f423648b;

    /* renamed from: c, reason: collision with root package name */
    public String f423649c;

    /* renamed from: d, reason: collision with root package name */
    public int f423650d;

    public h0(int i16, int i17, String errorUrl, int i18) {
        kotlin.jvm.internal.o.g(errorUrl, "errorUrl");
        this.f423647a = i16;
        this.f423648b = i17;
        this.f423649c = errorUrl;
        this.f423650d = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return this.f423647a == h0Var.f423647a && this.f423648b == h0Var.f423648b && kotlin.jvm.internal.o.b(this.f423649c, h0Var.f423649c) && this.f423650d == h0Var.f423650d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f423647a) * 31) + Integer.hashCode(this.f423648b)) * 31) + this.f423649c.hashCode()) * 31) + Integer.hashCode(this.f423650d);
    }

    public String toString() {
        return "PlayerInfoEvent(eventCode=" + this.f423647a + ", httpCode=" + this.f423648b + ", errorUrl=" + this.f423649c + ", curQualityCfg=" + this.f423650d + ')';
    }
}
