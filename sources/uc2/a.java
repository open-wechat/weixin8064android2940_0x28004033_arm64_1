package uc2;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a */
    public final int f372062a;

    /* renamed from: b */
    public final String f372063b;

    /* renamed from: c */
    public final String f372064c;

    /* renamed from: d */
    public final di5.l f372065d;

    public a(int i16, String verifyId, String verifyUrl, di5.l callback) {
        kotlin.jvm.internal.o.g(verifyId, "verifyId");
        kotlin.jvm.internal.o.g(verifyUrl, "verifyUrl");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f372062a = i16;
        this.f372063b = verifyId;
        this.f372064c = verifyUrl;
        this.f372065d = callback;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f372062a == aVar.f372062a && kotlin.jvm.internal.o.b(this.f372063b, aVar.f372063b) && kotlin.jvm.internal.o.b(this.f372064c, aVar.f372064c) && kotlin.jvm.internal.o.b(this.f372065d, aVar.f372065d);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f372062a) * 31) + this.f372063b.hashCode()) * 31) + this.f372064c.hashCode()) * 31) + this.f372065d.hashCode();
    }

    public String toString() {
        return "VerifyData(verifyType=" + this.f372062a + ", verifyId=" + this.f372063b + ", verifyUrl=" + this.f372064c + ", callback=" + this.f372065d + ')';
    }
}
