package fa4;

import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f227642a;

    /* renamed from: b, reason: collision with root package name */
    public final String f227643b;

    public b(int i16, String TranslatedText) {
        o.g(TranslatedText, "TranslatedText");
        this.f227642a = i16;
        this.f227643b = TranslatedText;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f227642a == bVar.f227642a && o.b(this.f227643b, bVar.f227643b);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f227642a) * 31) + this.f227643b.hashCode();
    }

    public String toString() {
        return "TransResult(clientMsgId=" + this.f227642a + ", TranslatedText=" + this.f227643b + ')';
    }
}
