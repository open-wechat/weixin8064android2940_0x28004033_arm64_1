package g73;

import java.util.Objects;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: c, reason: collision with root package name */
    public static final a f236579c = new a(0, null);

    /* renamed from: a, reason: collision with root package name */
    public final long f236580a;

    /* renamed from: b, reason: collision with root package name */
    public final String f236581b;

    public a(long j16, String str) {
        this.f236580a = j16;
        this.f236581b = str;
    }

    public final String a() {
        String str = this.f236581b;
        return str == null ? "" : str;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f236580a == aVar.f236580a && o.b(a(), aVar.a());
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.f236580a), a());
    }

    public String toString() {
        return this.f236580a + ", " + this.f236581b;
    }
}
