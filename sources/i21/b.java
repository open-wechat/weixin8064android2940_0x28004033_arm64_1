package i21;

import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class b extends c {

    /* renamed from: a, reason: collision with root package name */
    public final String f266296a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String value) {
        super(null);
        o.g(value, "value");
        this.f266296a = value;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && o.b(this.f266296a, ((b) obj).f266296a);
    }

    public int hashCode() {
        return this.f266296a.hashCode();
    }

    public String toString() {
        return "USERNAME(value=" + this.f266296a + ')';
    }
}
