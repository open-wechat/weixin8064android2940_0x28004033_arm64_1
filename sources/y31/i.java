package y31;

import wq4.o6;
import wq4.oj6;
import wq4.vi5;

/* loaded from: classes8.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final vi5 f428982a;

    /* renamed from: b, reason: collision with root package name */
    public final o6 f428983b;

    /* renamed from: c, reason: collision with root package name */
    public final String f428984c;

    /* renamed from: d, reason: collision with root package name */
    public final oj6 f428985d;

    public i(vi5 vi5Var, o6 o6Var, String applyWording, oj6 oj6Var) {
        kotlin.jvm.internal.o.g(applyWording, "applyWording");
        this.f428982a = vi5Var;
        this.f428983b = o6Var;
        this.f428984c = applyWording;
        this.f428985d = oj6Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.o.b(this.f428982a, iVar.f428982a) && kotlin.jvm.internal.o.b(this.f428983b, iVar.f428983b) && kotlin.jvm.internal.o.b(this.f428984c, iVar.f428984c) && kotlin.jvm.internal.o.b(this.f428985d, iVar.f428985d);
    }

    public int hashCode() {
        vi5 vi5Var = this.f428982a;
        int iHashCode = (vi5Var == null ? 0 : vi5Var.hashCode()) * 31;
        o6 o6Var = this.f428983b;
        int iHashCode2 = (((iHashCode + (o6Var == null ? 0 : o6Var.hashCode())) * 31) + this.f428984c.hashCode()) * 31;
        oj6 oj6Var = this.f428985d;
        return iHashCode2 + (oj6Var != null ? oj6Var.hashCode() : 0);
    }

    public String toString() {
        return "Info(scopeInfo=" + this.f428982a + ", alertPrivacyInfo=" + this.f428983b + ", applyWording=" + this.f428984c + ", privacyProtectInfo=" + this.f428985d + ')';
    }
}
