package cr1;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes14.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final Map f205498a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Map f205499b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final List f205500c = new CopyOnWriteArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final Map f205501d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    public final Map f205502e = new ConcurrentHashMap();

    /* renamed from: f, reason: collision with root package name */
    public final Map f205503f = new ConcurrentHashMap();

    public String toString() {
        return "ObjectDataEntity{objectParams=" + this.f205498a + "', objectEventParams='" + this.f205499b + "', lastReportTimes='" + this.f205503f + "', reportIntervals='" + this.f205502e + '}';
    }
}
