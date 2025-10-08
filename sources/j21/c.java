package j21;

import com.tencent.mm.plugin.appbrand.appcache.g0;

/* loaded from: classes8.dex */
public final class c implements Comparable {

    /* renamed from: m */
    public static final b f276179m = new b(null);

    /* renamed from: d */
    public final String f276180d;

    /* renamed from: e */
    public final String f276181e;

    /* renamed from: f */
    public final int f276182f;

    /* renamed from: g */
    public final int f276183g;

    /* renamed from: h */
    public final int f276184h;

    /* renamed from: i */
    public final int f276185i;

    public c(String appId, String appName, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(appName, "appName");
        this.f276180d = appId;
        this.f276181e = appName;
        this.f276182f = i16;
        this.f276183g = i17;
        this.f276184h = i18;
        this.f276185i = i19;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(c other) {
        kotlin.jvm.internal.o.g(other, "other");
        int iCompareTo = this.f276180d.compareTo(other.f276180d);
        int i16 = this.f276182f;
        if (iCompareTo == 0) {
            iCompareTo = i16 - other.f276182f;
        }
        return (iCompareTo == 0 && g0.b(i16)) ? this.f276183g - other.f276183g : iCompareTo;
    }

    public boolean equals(Object obj) {
        return (obj instanceof c) && compareTo((c) obj) == 0;
    }

    public int hashCode() {
        return ("[" + this.f276180d + "::" + this.f276182f + "::" + this.f276183g + ']').hashCode();
    }
}
