package g21;

import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f235156a;

    /* renamed from: b, reason: collision with root package name */
    public final String f235157b;

    public a(String talker, String userName) {
        o.g(talker, "talker");
        o.g(userName, "userName");
        this.f235156a = talker;
        this.f235157b = userName;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f235156a, aVar.f235156a) && o.b(this.f235157b, aVar.f235157b);
    }

    public int hashCode() {
        return (this.f235156a.hashCode() * 31) + this.f235157b.hashCode();
    }

    public String toString() {
        return this.f235156a + ',' + this.f235157b;
    }
}
