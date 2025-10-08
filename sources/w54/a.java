package w54;

import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f389061a;

    public a(String str) {
        this.f389061a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && o.b(this.f389061a, ((a) obj).f389061a);
    }

    public int hashCode() {
        String str = this.f389061a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "NewMsgInfo(sessionId=" + this.f389061a + ')';
    }
}
