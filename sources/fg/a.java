package fg;

import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes8.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public float f228768a = 0.0f;

    /* renamed from: b, reason: collision with root package name */
    public float f228769b = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    public int f228770c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f228771d = 0;

    /* renamed from: e, reason: collision with root package name */
    public float f228772e = 0.0f;

    /* renamed from: f, reason: collision with root package name */
    public int f228773f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f228774g = 0;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f228768a, aVar.f228768a) == 0 && Float.compare(this.f228769b, aVar.f228769b) == 0 && this.f228770c == aVar.f228770c && this.f228771d == aVar.f228771d && Float.compare(this.f228772e, aVar.f228772e) == 0 && this.f228773f == aVar.f228773f && this.f228774g == aVar.f228774g;
    }

    public int hashCode() {
        return (((((((((((Float.hashCode(this.f228768a) * 31) + Float.hashCode(this.f228769b)) * 31) + Integer.hashCode(this.f228770c)) * 31) + Integer.hashCode(this.f228771d)) * 31) + Float.hashCode(this.f228772e)) * 31) + Integer.hashCode(this.f228773f)) * 31) + Integer.hashCode(this.f228774g);
    }

    public String toString() {
        String str = String.format(Locale.ENGLISH, "fps(%.2f, %.2f, %d, %d, %.2f%%)", Arrays.copyOf(new Object[]{Float.valueOf(this.f228768a), Float.valueOf(this.f228769b), Integer.valueOf(this.f228770c), Integer.valueOf(this.f228771d), Float.valueOf(this.f228772e * 100)}, 5));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return str;
    }
}
