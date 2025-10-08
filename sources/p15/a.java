package p15;

import java.util.HashMap;
import kotlin.jvm.internal.o;
import lf0.g;

/* loaded from: classes8.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    public static final a f323702e = new a("", 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final String f323703a;

    /* renamed from: b, reason: collision with root package name */
    public final long f323704b;

    /* renamed from: c, reason: collision with root package name */
    public final long f323705c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f323706d;

    public a(String keyword, long j16, long j17, boolean z16) {
        o.g(keyword, "keyword");
        this.f323703a = keyword;
        this.f323704b = j16;
        this.f323705c = j17;
        this.f323706d = z16;
    }

    public final String a() {
        HashMap map = new HashMap();
        map.put("keyword", this.f323703a);
        map.put("messageLocalId", Long.valueOf(this.f323704b));
        map.put("randomSeed", Long.valueOf(this.f323705c));
        map.put("resume", Boolean.valueOf(this.f323706d));
        String string = new g(map).toString();
        o.f(string, "toString(...)");
        return string;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f323703a, aVar.f323703a) && this.f323704b == aVar.f323704b && this.f323705c == aVar.f323705c && this.f323706d == aVar.f323706d;
    }

    public int hashCode() {
        return (((((this.f323703a.hashCode() * 31) + Long.hashCode(this.f323704b)) * 31) + Long.hashCode(this.f323705c)) * 31) + Boolean.hashCode(this.f323706d);
    }

    public String toString() {
        return "MagicEmojiEggExtData(keyword=" + this.f323703a + ", messageLocalId=" + this.f323704b + ", randomSeed=" + this.f323705c + ", resume=" + this.f323706d + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(String keyword, long j16, long j17) {
        this(keyword, j16, j17, false);
        o.g(keyword, "keyword");
    }
}
