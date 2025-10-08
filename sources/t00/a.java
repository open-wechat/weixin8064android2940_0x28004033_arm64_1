package t00;

import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f360080a;

    /* renamed from: b, reason: collision with root package name */
    public final int f360081b;

    public a(String str, int i16) {
        this.f360080a = str;
        this.f360081b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f360080a, aVar.f360080a) && this.f360081b == aVar.f360081b;
    }

    public int hashCode() {
        String str = this.f360080a;
        return ((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.f360081b);
    }

    public String toString() {
        return "AuthIconParams(authInfoIconUrl=" + this.f360080a + ", authIconType=" + this.f360081b + ')';
    }
}
