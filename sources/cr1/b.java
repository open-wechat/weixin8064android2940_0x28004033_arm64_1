package cr1;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes14.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public int f205504a;

    /* renamed from: b, reason: collision with root package name */
    public String f205505b;

    /* renamed from: c, reason: collision with root package name */
    public String f205506c;

    /* renamed from: d, reason: collision with root package name */
    public int f205507d;

    /* renamed from: f, reason: collision with root package name */
    public b f205509f;

    /* renamed from: g, reason: collision with root package name */
    public b f205510g;

    /* renamed from: p, reason: collision with root package name */
    public long f205519p;

    /* renamed from: q, reason: collision with root package name */
    public long f205520q;

    /* renamed from: r, reason: collision with root package name */
    public String f205521r;

    /* renamed from: e, reason: collision with root package name */
    public final Map f205508e = new ConcurrentHashMap();

    /* renamed from: h, reason: collision with root package name */
    public final Map f205511h = new ConcurrentHashMap();

    /* renamed from: i, reason: collision with root package name */
    public final List f205512i = new CopyOnWriteArrayList();

    /* renamed from: j, reason: collision with root package name */
    public final List f205513j = new CopyOnWriteArrayList();

    /* renamed from: k, reason: collision with root package name */
    public final Map f205514k = new ConcurrentHashMap();

    /* renamed from: l, reason: collision with root package name */
    public final Map f205515l = new ConcurrentHashMap();

    /* renamed from: m, reason: collision with root package name */
    public final Map f205516m = new ConcurrentHashMap();

    /* renamed from: n, reason: collision with root package name */
    public final Map f205517n = new ConcurrentHashMap();

    /* renamed from: o, reason: collision with root package name */
    public int f205518o = -1;

    /* renamed from: s, reason: collision with root package name */
    public final Map f205522s = new ConcurrentHashMap();

    /* renamed from: t, reason: collision with root package name */
    public final Map f205523t = new ConcurrentHashMap();

    /* renamed from: u, reason: collision with root package name */
    public final Map f205524u = new ConcurrentHashMap();

    public void a() {
        this.f205504a = 0;
        this.f205507d = 0;
        this.f205505b = null;
        this.f205506c = null;
        ((ConcurrentHashMap) this.f205516m).clear();
        ((ConcurrentHashMap) this.f205517n).clear();
        ((ConcurrentHashMap) this.f205508e).clear();
        this.f205509f = null;
        this.f205510g = null;
        ((ConcurrentHashMap) this.f205511h).clear();
        ((CopyOnWriteArrayList) this.f205512i).clear();
        ((CopyOnWriteArrayList) this.f205513j).clear();
        ((ConcurrentHashMap) this.f205514k).clear();
        ((ConcurrentHashMap) this.f205515l).clear();
        this.f205518o = -1;
        this.f205519p = 0L;
        this.f205520q = 0L;
        this.f205521r = null;
        ((ConcurrentHashMap) this.f205522s).clear();
        ((ConcurrentHashMap) this.f205523t).clear();
        ((ConcurrentHashMap) this.f205524u).clear();
    }

    public String toString() {
        return "PageDataEntity{pageId='" + this.f205504a + "', bizGroupId='" + this.f205507d + "', pageName='" + this.f205505b + "', pageTitle='" + this.f205506c + "', pageStep='" + this.f205518o + "', lastReportTimes='" + this.f205517n + "', reportIntervals='" + this.f205516m + "', pageInTime='" + this.f205519p + "', sessionInTime='" + this.f205520q + "', innerProperty='" + this.f205514k + "', pageEventParams='" + this.f205511h + "', sourceViewId='" + this.f205521r + "', pageParams=" + this.f205508e + '}';
    }
}
