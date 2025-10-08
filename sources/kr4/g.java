package kr4;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes9.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final long f293784a;

    /* renamed from: b, reason: collision with root package name */
    public final int f293785b;

    /* renamed from: c, reason: collision with root package name */
    public final String f293786c;

    /* renamed from: d, reason: collision with root package name */
    public final int f293787d;

    /* renamed from: e, reason: collision with root package name */
    public final String f293788e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f293789f;

    /* renamed from: g, reason: collision with root package name */
    public long f293790g;

    /* renamed from: h, reason: collision with root package name */
    public long f293791h;

    /* renamed from: i, reason: collision with root package name */
    public long f293792i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f293793j;

    /* renamed from: k, reason: collision with root package name */
    public long f293794k;

    /* renamed from: l, reason: collision with root package name */
    public long f293795l;

    /* renamed from: m, reason: collision with root package name */
    public long f293796m;

    /* renamed from: n, reason: collision with root package name */
    public long f293797n;

    /* renamed from: o, reason: collision with root package name */
    public int f293798o;

    /* renamed from: p, reason: collision with root package name */
    public long f293799p;

    /* renamed from: q, reason: collision with root package name */
    public long f293800q;

    /* renamed from: r, reason: collision with root package name */
    public long f293801r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f293802s;

    public g(long j16, int i16, String pageName, int i17, String clickEntryKey) {
        o.g(pageName, "pageName");
        o.g(clickEntryKey, "clickEntryKey");
        this.f293784a = j16;
        this.f293785b = i16;
        this.f293786c = pageName;
        this.f293787d = i17;
        this.f293788e = clickEntryKey;
        this.f293789f = new LinkedHashMap();
    }

    public final void a(long j16, int i16) {
        if (this.f293790g == 0) {
            this.f293790g = j16;
        }
        this.f293794k = 0L;
        long j17 = this.f293801r;
        if (j17 == 0 || j16 <= j17 || i16 != 1) {
            return;
        }
        long j18 = j16 - j17;
        this.f293799p = j18;
        this.f293800q += j18;
        this.f293801r = 0L;
    }

    public final void b(long j16, int i16) {
        long j17 = this.f293790g;
        if (j16 <= j17 || j17 == 0) {
            return;
        }
        if (!this.f293793j) {
            this.f293791h += j16 - j17;
            this.f293793j = true;
        }
        if (i16 == 1) {
            this.f293801r = j16;
        }
        this.f293794k = j16 - j17;
        this.f293796m += j16 - j17;
        this.f293790g = 0L;
        this.f293792i = j16;
        this.f293798o++;
    }

    public final Map c() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.f293789f);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("in_time", Long.valueOf(this.f293784a));
        linkedHashMap2.put("out_time", Long.valueOf(this.f293792i));
        if (this.f293802s) {
            linkedHashMap2.put("red_dot_consumption_time", Long.valueOf(this.f293791h));
        }
        linkedHashMap2.put("first_page_stay_time", Long.valueOf(this.f293795l));
        linkedHashMap2.put("all_stay_time", Long.valueOf(this.f293796m));
        linkedHashMap2.put("page_id", Integer.valueOf(this.f293785b));
        linkedHashMap2.put("page_name", this.f293786c);
        linkedHashMap2.put("entry_key", this.f293788e);
        linkedHashMap2.put("out_num", Integer.valueOf(this.f293798o));
        linkedHashMap2.put("cur_stay_time", Long.valueOf(this.f293794k));
        linkedHashMap2.put("cur_app_out_stay_time", Long.valueOf(this.f293799p));
        linkedHashMap2.put("all_app_out_stay_time", Long.valueOf(this.f293800q));
        linkedHashMap2.put("is_red_dot", Integer.valueOf(this.f293802s ? 1 : 0));
        linkedHashMap.putAll(linkedHashMap2);
        return linkedHashMap;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f293784a == gVar.f293784a && this.f293785b == gVar.f293785b && o.b(this.f293786c, gVar.f293786c) && this.f293787d == gVar.f293787d && o.b(this.f293788e, gVar.f293788e);
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.f293784a) * 31) + Integer.hashCode(this.f293785b)) * 31) + this.f293786c.hashCode()) * 31) + Integer.hashCode(this.f293787d)) * 31) + this.f293788e.hashCode();
    }

    public String toString() {
        return "pageId = " + this.f293785b + "\npageName = " + this.f293786c + "\nleaveTime = " + this.f293784a + "\noutTime = " + this.f293792i + "\nstayTime = " + this.f293791h + "\nfirstPageStayTime = " + this.f293795l + "\ncurPageStayTime = " + this.f293794k + "\nallStayTime = " + this.f293796m + "\nentryKey = " + this.f293788e + "\nparams: " + n0.e0(((LinkedHashMap) this.f293789f).entrySet(), ",", "{", "}", 0, null, f.f293783d, 24, null);
    }
}
