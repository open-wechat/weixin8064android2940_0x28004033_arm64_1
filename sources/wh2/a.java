package wh2;

import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import wq4.dr2;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f392063a;

    /* renamed from: b, reason: collision with root package name */
    public final String f392064b;

    /* renamed from: c, reason: collision with root package name */
    public List f392065c;

    /* renamed from: d, reason: collision with root package name */
    public List f392066d;

    /* renamed from: e, reason: collision with root package name */
    public int f392067e;

    /* renamed from: f, reason: collision with root package name */
    public int f392068f;

    /* renamed from: g, reason: collision with root package name */
    public long f392069g;

    /* renamed from: h, reason: collision with root package name */
    public dr2 f392070h;

    public a(String themeId, String themeTag) {
        o.g(themeId, "themeId");
        o.g(themeTag, "themeTag");
        this.f392063a = themeId;
        this.f392064b = themeTag;
        this.f392065c = new LinkedList();
        this.f392066d = new LinkedList();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f392063a, aVar.f392063a) && o.b(this.f392064b, aVar.f392064b);
    }

    public int hashCode() {
        return (this.f392063a.hashCode() * 31) + this.f392064b.hashCode();
    }

    public String toString() {
        return "Cache(themeId=" + this.f392063a + ", themeTag=" + this.f392064b + ')';
    }
}
