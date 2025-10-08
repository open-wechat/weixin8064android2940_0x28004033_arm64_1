package cr1;

import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes14.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public String f205525a;

    /* renamed from: b, reason: collision with root package name */
    public String f205526b;

    /* renamed from: e, reason: collision with root package name */
    public WeakReference f205529e;

    /* renamed from: c, reason: collision with root package name */
    public final Map f205527c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final Map f205528d = new ConcurrentHashMap();

    /* renamed from: f, reason: collision with root package name */
    public final List f205530f = new CopyOnWriteArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final List f205531g = new CopyOnWriteArrayList();

    /* renamed from: h, reason: collision with root package name */
    public final Map f205532h = new ConcurrentHashMap();

    /* renamed from: i, reason: collision with root package name */
    public final Map f205533i = new ConcurrentHashMap();

    /* renamed from: j, reason: collision with root package name */
    public final Map f205534j = new ConcurrentHashMap();

    /* renamed from: k, reason: collision with root package name */
    public final Map f205535k = new ConcurrentHashMap();

    public void a() {
        this.f205525a = null;
        this.f205526b = null;
        ((ConcurrentHashMap) this.f205527c).clear();
        ((ConcurrentHashMap) this.f205528d).clear();
        this.f205529e = null;
        ((CopyOnWriteArrayList) this.f205530f).clear();
        ((CopyOnWriteArrayList) this.f205531g).clear();
        ((ConcurrentHashMap) this.f205532h).clear();
        ((ConcurrentHashMap) this.f205533i).clear();
        ((ConcurrentHashMap) this.f205534j).clear();
        ((ConcurrentHashMap) this.f205535k).clear();
    }

    public String toString() {
        return "ViewDataEntity{viewId='" + this.f205525a + "', viewUniqueId='" + this.f205526b + "', lastReportTimes='" + this.f205535k + "', reportIntervals='" + this.f205534j + "', viewParams=" + this.f205527c + "', viewEventParams=" + this.f205528d + "', innerProperty='" + this.f205532h + '}';
    }
}
