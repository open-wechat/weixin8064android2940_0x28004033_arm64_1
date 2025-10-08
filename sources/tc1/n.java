package tc1;

/* loaded from: classes4.dex */
public final class n extends o {

    /* renamed from: a, reason: collision with root package name */
    public final t0 f363534a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(t0 usageInfoItem) {
        super(null);
        kotlin.jvm.internal.o.g(usageInfoItem, "usageInfoItem");
        this.f363534a = usageInfoItem;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n) && kotlin.jvm.internal.o.b(this.f363534a, ((n) obj).f363534a);
    }

    public int hashCode() {
        return this.f363534a.hashCode();
    }

    public String toString() {
        return "UserInfo(usageInfoItem=" + this.f363534a + ')';
    }
}
