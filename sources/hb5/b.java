package hb5;

import java.util.List;
import java.util.Set;
import s.n;

/* loaded from: classes11.dex */
public final class b {

    /* renamed from: a */
    public final int f260467a;

    /* renamed from: b */
    public final String f260468b;

    /* renamed from: c */
    public final n f260469c;

    /* renamed from: d */
    public final int f260470d;

    /* renamed from: e */
    public final Set f260471e;

    /* renamed from: f */
    public final Set f260472f;

    /* renamed from: g */
    public final Set f260473g;

    /* renamed from: h */
    public final boolean f260474h;

    /* renamed from: i */
    public final String f260475i;

    /* renamed from: j */
    public boolean f260476j;

    /* renamed from: k */
    public final boolean f260477k;

    /* renamed from: l */
    public final int f260478l;

    /* renamed from: m */
    public final List f260479m;

    /* renamed from: n */
    public final List f260480n;

    /* renamed from: o */
    public final boolean f260481o;

    /* renamed from: p */
    public final boolean f260482p;

    /* renamed from: q */
    public boolean f260483q = false;

    /* renamed from: r */
    public final String f260484r;

    public b(int i16, String str, String str2, boolean z16, String str3, String str4, String str5, int i17, Set set, Set set2, boolean z17, Set set3, Set set4, String str6, boolean z18, boolean z19, int i18, ib5.a aVar, k kVar, List list, List list2, boolean z26, boolean z27, String str7, a aVar2) {
        this.f260467a = i16;
        this.f260468b = str;
        this.f260469c = new n(str3, str4, str5);
        this.f260470d = i17;
        this.f260471e = set;
        this.f260472f = set2;
        this.f260474h = z17;
        this.f260473g = set3;
        this.f260475i = str6;
        this.f260476j = z18;
        this.f260477k = z19;
        this.f260478l = i18;
        this.f260479m = list;
        this.f260480n = list2;
        this.f260481o = z26;
        this.f260482p = z27;
        this.f260484r = str7;
    }

    public String toString() {
        return "DnsConfig{logLevel=" + this.f260467a + ", appId='" + this.f260468b + "', userId='', lookupExtra=" + this.f260469c + ", timeoutMills=" + this.f260470d + ", protectedDomains=" + c.a.d(this.f260471e) + ", preLookupDomains=" + c.a.d(this.f260472f) + ", enablePersistentCache=" + this.f260474h + ", persistentCacheDomains=" + c.a.d(this.f260473g) + ", IpRankItems=" + c.a.d(null) + ", channel='" + this.f260475i + "', enableReport='" + this.f260476j + "', blockFirst=" + this.f260477k + ", customNetStack=" + this.f260478l + ", executorSupplier=null, lookedUpListener=null, logNodes=" + c.a.d(this.f260479m) + ", reporters=" + c.a.d(this.f260480n) + ", useExpiredIpEnable=" + this.f260481o + ", cachedIpEnable=" + this.f260482p + ", enableDomainServer=" + this.f260483q + ", routeIp=" + this.f260484r + '}';
    }
}
