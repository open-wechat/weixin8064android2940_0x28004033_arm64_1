package nn5;

import java.io.Serializable;

/* loaded from: classes11.dex */
public class i implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public final String f312929d;

    /* renamed from: e, reason: collision with root package name */
    public final String f312930e;

    public i(String str, String str2, String str3) {
        pn5.c.b(str, "Token can't be null");
        pn5.c.b(str2, "Secret can't be null");
        this.f312929d = str;
        this.f312930e = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i.class == obj.getClass()) {
            i iVar = (i) obj;
            if (this.f312929d.equals(iVar.f312929d) && this.f312930e.equals(iVar.f312930e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f312929d.hashCode() * 31) + this.f312930e.hashCode();
    }

    public String toString() {
        return String.format("Token[%s , %s]", this.f312929d, this.f312930e);
    }
}
