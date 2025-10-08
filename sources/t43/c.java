package t43;

import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f361413a;

    public c(String errorText) {
        o.g(errorText, "errorText");
        this.f361413a = errorText;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && o.b(this.f361413a, ((c) obj).f361413a);
    }

    public int hashCode() {
        return this.f361413a.hashCode();
    }

    public String toString() {
        return "LiveErrorInfo(errorText=" + this.f361413a + ')';
    }
}
