package hk;

import java.util.LinkedList;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f262303a;

    /* renamed from: b, reason: collision with root package name */
    public final String f262304b;

    /* renamed from: c, reason: collision with root package name */
    public final String f262305c;

    /* renamed from: d, reason: collision with root package name */
    public final String f262306d;

    /* renamed from: e, reason: collision with root package name */
    public final int f262307e;

    /* renamed from: f, reason: collision with root package name */
    public final int f262308f;

    /* renamed from: g, reason: collision with root package name */
    public final String f262309g;

    /* renamed from: h, reason: collision with root package name */
    public final String f262310h;

    /* renamed from: i, reason: collision with root package name */
    public final int f262311i;

    /* renamed from: j, reason: collision with root package name */
    public final String f262312j;

    /* renamed from: k, reason: collision with root package name */
    public final String f262313k;

    /* renamed from: l, reason: collision with root package name */
    public final String f262314l;

    /* renamed from: m, reason: collision with root package name */
    public final String f262315m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f262316n;

    /* renamed from: o, reason: collision with root package name */
    public final String f262317o;

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f262318p;

    /* renamed from: q, reason: collision with root package name */
    public final int f262319q;

    public g(String appId, String title, String desc, String identifier, int i16, int i17, String url, String nickName, int i18, String page, String query, String thumbUrl, String transferCtx, boolean z16, String srcId, LinkedList excerptList, int i19) {
        o.g(appId, "appId");
        o.g(title, "title");
        o.g(desc, "desc");
        o.g(identifier, "identifier");
        o.g(url, "url");
        o.g(nickName, "nickName");
        o.g(page, "page");
        o.g(query, "query");
        o.g(thumbUrl, "thumbUrl");
        o.g(transferCtx, "transferCtx");
        o.g(srcId, "srcId");
        o.g(excerptList, "excerptList");
        this.f262303a = appId;
        this.f262304b = title;
        this.f262305c = desc;
        this.f262306d = identifier;
        this.f262307e = i16;
        this.f262308f = i17;
        this.f262309g = url;
        this.f262310h = nickName;
        this.f262311i = i18;
        this.f262312j = page;
        this.f262313k = query;
        this.f262314l = thumbUrl;
        this.f262315m = transferCtx;
        this.f262316n = z16;
        this.f262317o = srcId;
        this.f262318p = excerptList;
        this.f262319q = i19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return o.b(this.f262303a, gVar.f262303a) && o.b(this.f262304b, gVar.f262304b) && o.b(this.f262305c, gVar.f262305c) && o.b(this.f262306d, gVar.f262306d) && this.f262307e == gVar.f262307e && this.f262308f == gVar.f262308f && o.b(this.f262309g, gVar.f262309g) && o.b(this.f262310h, gVar.f262310h) && this.f262311i == gVar.f262311i && o.b(this.f262312j, gVar.f262312j) && o.b(this.f262313k, gVar.f262313k) && o.b(this.f262314l, gVar.f262314l) && o.b(this.f262315m, gVar.f262315m) && this.f262316n == gVar.f262316n && o.b(this.f262317o, gVar.f262317o) && o.b(this.f262318p, gVar.f262318p) && this.f262319q == gVar.f262319q;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((this.f262303a.hashCode() * 31) + this.f262304b.hashCode()) * 31) + this.f262305c.hashCode()) * 31) + this.f262306d.hashCode()) * 31) + Integer.hashCode(this.f262307e)) * 31) + Integer.hashCode(this.f262308f)) * 31) + this.f262309g.hashCode()) * 31) + this.f262310h.hashCode()) * 31) + Integer.hashCode(this.f262311i)) * 31) + this.f262312j.hashCode()) * 31) + this.f262313k.hashCode()) * 31) + this.f262314l.hashCode()) * 31) + this.f262315m.hashCode()) * 31) + Boolean.hashCode(this.f262316n)) * 31) + this.f262317o.hashCode()) * 31) + this.f262318p.hashCode()) * 31) + Integer.hashCode(this.f262319q);
    }

    public String toString() {
        return "LiteAppFavoriteAction(appId=" + this.f262303a + ", title=" + this.f262304b + ", desc=" + this.f262305c + ", identifier=" + this.f262306d + ", bizId=" + this.f262307e + ", mediaType=" + this.f262308f + ", url=" + this.f262309g + ", nickName=" + this.f262310h + ", jumpType=" + this.f262311i + ", page=" + this.f262312j + ", query=" + this.f262313k + ", thumbUrl=" + this.f262314l + ", transferCtx=" + this.f262315m + ", isTransparent=" + this.f262316n + ", srcId=" + this.f262317o + ", excerptList=" + this.f262318p + ", actionType=" + this.f262319q + ')';
    }
}
