package r44;

/* loaded from: classes3.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final int f342028a;

    /* renamed from: b, reason: collision with root package name */
    public final String f342029b;

    public v(int i16, String userName) {
        kotlin.jvm.internal.o.g(userName, "userName");
        this.f342028a = i16;
        this.f342029b = userName;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f342028a == vVar.f342028a && kotlin.jvm.internal.o.b(this.f342029b, vVar.f342029b);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f342028a) * 31) + this.f342029b.hashCode();
    }

    public String toString() {
        return "UnReadNotifyInfo(createTime=" + this.f342028a + ", userName=" + this.f342029b + ')';
    }
}
