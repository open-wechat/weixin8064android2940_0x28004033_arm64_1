package mb5;

import android.os.SystemClock;
import android.text.TextUtils;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public class a extends nb5.a implements Serializable {

    /* renamed from: v, reason: collision with root package name */
    public static final a f303797v;

    /* renamed from: h, reason: collision with root package name */
    public boolean f303798h;

    /* renamed from: i, reason: collision with root package name */
    public int f303799i;

    /* renamed from: m, reason: collision with root package name */
    public String f303800m;

    /* renamed from: n, reason: collision with root package name */
    public String f303801n;

    /* renamed from: o, reason: collision with root package name */
    public transient Map f303802o;

    /* renamed from: p, reason: collision with root package name */
    public long f303803p;

    /* renamed from: q, reason: collision with root package name */
    public int f303804q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f303805r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f303806s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f303807t;

    /* renamed from: u, reason: collision with root package name */
    public int f303808u;

    static {
        a aVar = new a();
        f303797v = aVar;
        aVar.f303799i = 1;
    }

    public a() {
        this.f303798h = false;
        this.f303799i = 2;
        this.f303800m = " ";
        this.f303801n = "0";
        this.f303802o = new HashMap();
        this.f303803p = 0L;
        this.f303804q = 0;
        this.f303805r = false;
        this.f303806s = false;
        this.f303807t = false;
    }

    @Override // nb5.a, l.o
    public boolean d() {
        return l.a.f294774a != this.f309752d;
    }

    @Override // l.o
    public boolean f() {
        return this.f303798h;
    }

    public long i(Map map) {
        if (map.isEmpty()) {
            return 0L;
        }
        Iterator it = map.keySet().iterator();
        int iMin = 6000;
        while (it.hasNext()) {
            int iIntValue = ((Integer) map.get((String) it.next())).intValue();
            t.a aVar = t.a.f360024d;
            if (!(iIntValue < 0)) {
                iMin = Math.min(iIntValue, iMin);
            }
        }
        return SystemClock.elapsedRealtime() + (iMin * 1000);
    }

    public String toString() {
        return "Statistics{errorCode=" + this.f303799i + ", errorMsg='" + this.f303800m + "', statusCode=" + this.f303808u + ", clientIp='" + this.f303801n + "', ttl=" + this.f303802o + ", expiredTime=" + this.f303803p + ", retryTimes=" + this.f303804q + ", cached=" + this.f303805r + ", asyncLookup=" + this.f303806s + ", netChangeLookup=" + this.f303807t + ", ips=" + Arrays.toString(this.f309752d) + ", costTimeMills=" + this.f309754f + ", startLookupTimeMills=" + this.f309755g + '}';
    }

    public a(String[] strArr, String str, Map map) {
        this.f303798h = false;
        this.f303799i = 2;
        this.f303800m = " ";
        this.f303801n = "0";
        this.f303802o = new HashMap();
        this.f303803p = 0L;
        this.f303804q = 0;
        this.f303805r = false;
        this.f303806s = false;
        this.f303807t = false;
        if (strArr != null) {
            if (!TextUtils.isEmpty(str)) {
                if (!map.isEmpty()) {
                    this.f309752d = strArr;
                    this.f303801n = str;
                    this.f303802o = map;
                    this.f303803p = i(map);
                    return;
                }
                throw new IllegalArgumentException("ttl".concat(" is invalid"));
            }
            throw new IllegalArgumentException("clientIp".concat(" can not be empty"));
        }
        throw new IllegalArgumentException("ips".concat(" can not be null"));
    }
}
