package l;

import android.content.Context;
import java.util.Arrays;

/* loaded from: classes11.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final Context f294820a;

    /* renamed from: b, reason: collision with root package name */
    public final String f294821b;

    /* renamed from: c, reason: collision with root package name */
    public final int f294822c;

    /* renamed from: d, reason: collision with root package name */
    public final String f294823d;

    /* renamed from: e, reason: collision with root package name */
    public final l f294824e;

    /* renamed from: f, reason: collision with root package name */
    public final String f294825f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f294826g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f294827h;

    /* renamed from: i, reason: collision with root package name */
    public final int f294828i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f294829j;

    /* renamed from: k, reason: collision with root package name */
    public final int f294830k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f294831l;

    /* renamed from: m, reason: collision with root package name */
    public final int f294832m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f294833n;

    /* renamed from: o, reason: collision with root package name */
    public String f294834o;

    public w(Context context, String str, int i16, String str2, l lVar, String str3, boolean z16, boolean z17, int i17, boolean z18, int i18, boolean z19, int i19, boolean z26) {
        this.f294820a = context;
        this.f294821b = str;
        this.f294822c = i16;
        this.f294823d = str2;
        this.f294824e = lVar;
        this.f294825f = str3;
        this.f294826g = z16;
        this.f294827h = z17;
        this.f294828i = i17;
        this.f294829j = z18;
        this.f294830k = i18;
        this.f294831l = z19;
        this.f294832m = i19;
        this.f294833n = z26;
        this.f294834o = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w.class != obj.getClass()) {
            return false;
        }
        w wVar = (w) obj;
        return this.f294822c == wVar.f294822c && this.f294826g == wVar.f294826g && this.f294827h == wVar.f294827h && this.f294828i == wVar.f294828i && this.f294829j == wVar.f294829j && this.f294830k == wVar.f294830k && this.f294831l == wVar.f294831l && this.f294832m == wVar.f294832m && this.f294833n == wVar.f294833n && c.a.k(this.f294820a, wVar.f294820a) && c.a.k(this.f294821b, wVar.f294821b) && c.a.k(this.f294823d, wVar.f294823d) && c.a.k(this.f294824e, wVar.f294824e) && c.a.k(this.f294825f, wVar.f294825f);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f294820a, this.f294821b, Integer.valueOf(this.f294822c), this.f294823d, this.f294824e, this.f294825f, Boolean.valueOf(this.f294826g), Boolean.valueOf(this.f294827h), Integer.valueOf(this.f294828i), Boolean.valueOf(this.f294829j), Integer.valueOf(this.f294830k), Boolean.valueOf(this.f294831l), Integer.valueOf(this.f294832m), Boolean.valueOf(this.f294833n)});
    }

    public String toString() {
        return "LookupParameters{appContext=" + this.f294820a + ", hostname='" + this.f294821b + "', timeoutMills=" + this.f294822c + ", dnsIp=" + this.f294823d + ", lookupExtra=" + this.f294824e + ", channel='" + this.f294825f + "', fallback2Local=" + this.f294826g + ", blockFirst=" + this.f294827h + ", family=" + this.f294828i + ", ignoreCurNetStack=" + this.f294829j + ", customNetStack=" + this.f294830k + ", enableAsyncLookup=" + this.f294831l + ", curRetryTime=" + this.f294832m + ", netChangeLookup=" + this.f294833n + '}';
    }
}
