package k55;

/* loaded from: classes5.dex */
public final class l0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f286492a;

    /* renamed from: b, reason: collision with root package name */
    public final String f286493b;

    /* renamed from: c, reason: collision with root package name */
    public final String f286494c;

    /* renamed from: d, reason: collision with root package name */
    public final String f286495d;

    public l0(String idName, String idPackage, String titleName, String titlePackage) {
        kotlin.jvm.internal.o.g(idName, "idName");
        kotlin.jvm.internal.o.g(idPackage, "idPackage");
        kotlin.jvm.internal.o.g(titleName, "titleName");
        kotlin.jvm.internal.o.g(titlePackage, "titlePackage");
        this.f286492a = idName;
        this.f286493b = idPackage;
        this.f286494c = titleName;
        this.f286495d = titlePackage;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return kotlin.jvm.internal.o.b(this.f286492a, l0Var.f286492a) && kotlin.jvm.internal.o.b(this.f286493b, l0Var.f286493b) && kotlin.jvm.internal.o.b(this.f286494c, l0Var.f286494c) && kotlin.jvm.internal.o.b(this.f286495d, l0Var.f286495d);
    }

    public int hashCode() {
        return (((((this.f286492a.hashCode() * 31) + this.f286493b.hashCode()) * 31) + this.f286494c.hashCode()) * 31) + this.f286495d.hashCode();
    }

    public String toString() {
        return "SysMenuConfigItem(idName=" + this.f286492a + ", idPackage=" + this.f286493b + ", titleName=" + this.f286494c + ", titlePackage=" + this.f286495d + ')';
    }
}
