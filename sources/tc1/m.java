package tc1;

/* loaded from: classes4.dex */
public final class m extends o {

    /* renamed from: a, reason: collision with root package name */
    public final String f363529a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String nickName) {
        super(null);
        kotlin.jvm.internal.o.g(nickName, "nickName");
        this.f363529a = nickName;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && kotlin.jvm.internal.o.b(this.f363529a, ((m) obj).f363529a);
    }

    public int hashCode() {
        return this.f363529a.hashCode();
    }

    public String toString() {
        return "PluginTitle(nickName=" + this.f363529a + ')';
    }
}
