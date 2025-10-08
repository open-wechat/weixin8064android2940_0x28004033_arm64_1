package cy1;

import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f206828a;

    /* renamed from: b, reason: collision with root package name */
    public final String f206829b;

    /* renamed from: c, reason: collision with root package name */
    public final List f206830c;

    public h(String str, String str2, List entryPageNames) {
        o.g(entryPageNames, "entryPageNames");
        this.f206828a = str;
        this.f206829b = str2;
        this.f206830c = entryPageNames;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return o.b(this.f206828a, hVar.f206828a) && o.b(this.f206829b, hVar.f206829b) && o.b(this.f206830c, hVar.f206830c);
    }

    public int hashCode() {
        String str = this.f206828a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f206829b;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f206830c.hashCode();
    }

    public String toString() {
        return "SessionKEntry(sessionId=" + this.f206828a + ", fromPageName=" + this.f206829b + ", entryPageNames=" + this.f206830c + ')';
    }
}
