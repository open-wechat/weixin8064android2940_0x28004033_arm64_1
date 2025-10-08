package tc1;

import wq4.l37;

/* loaded from: classes4.dex */
public final class l extends o {

    /* renamed from: a, reason: collision with root package name */
    public final l37 f363525a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(l37 appInfo) {
        super(null);
        kotlin.jvm.internal.o.g(appInfo, "appInfo");
        this.f363525a = appInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && kotlin.jvm.internal.o.b(this.f363525a, ((l) obj).f363525a);
    }

    public int hashCode() {
        return this.f363525a.hashCode();
    }

    public String toString() {
        return "Header(appInfo=" + this.f363525a + ')';
    }
}
