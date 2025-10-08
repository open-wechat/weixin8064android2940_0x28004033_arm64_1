package ej;

import dj.g0;

/* loaded from: classes6.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final String f221725a;

    /* renamed from: b, reason: collision with root package name */
    public final String f221726b;

    /* renamed from: c, reason: collision with root package name */
    public final String f221727c;

    /* renamed from: d, reason: collision with root package name */
    public final String f221728d;

    /* renamed from: e, reason: collision with root package name */
    public final String f221729e;

    /* renamed from: f, reason: collision with root package name */
    public final g0 f221730f;

    /* renamed from: g, reason: collision with root package name */
    public final String f221731g;

    /* renamed from: h, reason: collision with root package name */
    public final Long f221732h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f221733i;

    public m(String aid, String hintText, String adDescText, String iconUrl, String iconUrlForDark, g0 showAdStrategy, String str, Long l16, boolean z16) {
        kotlin.jvm.internal.o.g(aid, "aid");
        kotlin.jvm.internal.o.g(hintText, "hintText");
        kotlin.jvm.internal.o.g(adDescText, "adDescText");
        kotlin.jvm.internal.o.g(iconUrl, "iconUrl");
        kotlin.jvm.internal.o.g(iconUrlForDark, "iconUrlForDark");
        kotlin.jvm.internal.o.g(showAdStrategy, "showAdStrategy");
        this.f221725a = aid;
        this.f221726b = hintText;
        this.f221727c = adDescText;
        this.f221728d = iconUrl;
        this.f221729e = iconUrlForDark;
        this.f221730f = showAdStrategy;
        this.f221731g = str;
        this.f221732h = l16;
        this.f221733i = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.o.b(this.f221725a, mVar.f221725a) && kotlin.jvm.internal.o.b(this.f221726b, mVar.f221726b) && kotlin.jvm.internal.o.b(this.f221727c, mVar.f221727c) && kotlin.jvm.internal.o.b(this.f221728d, mVar.f221728d) && kotlin.jvm.internal.o.b(this.f221729e, mVar.f221729e) && this.f221730f == mVar.f221730f && kotlin.jvm.internal.o.b(this.f221731g, mVar.f221731g) && kotlin.jvm.internal.o.b(this.f221732h, mVar.f221732h) && this.f221733i == mVar.f221733i;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.f221725a.hashCode() * 31) + this.f221726b.hashCode()) * 31) + this.f221727c.hashCode()) * 31) + this.f221728d.hashCode()) * 31) + this.f221729e.hashCode()) * 31) + this.f221730f.hashCode()) * 31;
        String str = this.f221731g;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l16 = this.f221732h;
        return ((iHashCode2 + (l16 != null ? l16.hashCode() : 0)) * 31) + Boolean.hashCode(this.f221733i);
    }

    public String toString() {
        return "MagicAdInfo(aid=" + this.f221725a + ", hintText=" + this.f221726b + ", adDescText=" + this.f221727c + ", iconUrl=" + this.f221728d + ", iconUrlForDark=" + this.f221729e + ", showAdStrategy=" + this.f221730f + ", pkgName=" + this.f221731g + ", applicationMinVersion=" + this.f221732h + ", matchLetActiveCondition=" + this.f221733i + ')';
    }
}
