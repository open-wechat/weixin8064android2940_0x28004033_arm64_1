package com.tencent.mapsdk.internal;

import android.content.Context;
import android.util.Pair;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.ni;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.VectorOverlay;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public abstract class nh<T extends ni> implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    protected final tk f32006a;

    /* renamed from: i, reason: collision with root package name */
    private final AtomicInteger f32014i = new AtomicInteger(0);

    /* renamed from: b, reason: collision with root package name */
    protected final Map<Integer, ng<T>> f32007b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    protected final Map<Integer, ng<T>> f32008c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    protected final Map<Integer, ng<T>> f32009d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    protected final Map<Integer, ng<T>> f32010e = new ConcurrentHashMap();

    /* renamed from: f, reason: collision with root package name */
    protected final Map<Integer, ng<T>> f32011f = new ConcurrentHashMap();

    /* renamed from: g, reason: collision with root package name */
    protected final Map<Integer, ng<T>> f32012g = new ConcurrentHashMap();

    /* renamed from: h, reason: collision with root package name */
    protected final Map<Integer, ng<T>> f32013h = new ConcurrentHashMap();

    public static class a implements TencentMap.IClickedObject {

        /* renamed from: a, reason: collision with root package name */
        LatLng f32015a;

        /* renamed from: b, reason: collision with root package name */
        String f32016b;

        /* renamed from: c, reason: collision with root package name */
        String f32017c;

        public a(LatLng latLng, String str, String str2) {
            this.f32015a = latLng;
            this.f32016b = str;
            this.f32017c = str2;
        }

        @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap.IClickedObject
        public final String getIdentifier() {
            return this.f32016b;
        }

        @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap.IClickedObject
        public final String getName() {
            return this.f32017c;
        }

        @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap.IClickedObject
        public final LatLng getPosition() {
            return this.f32015a;
        }
    }

    public nh(tk tkVar) {
        this.f32006a = tkVar;
    }

    private synchronized void g() {
        this.f32013h.clear();
        this.f32009d.clear();
        this.f32011f.clear();
        this.f32007b.clear();
    }

    public synchronized ng<T> a(int i16) {
        return this.f32007b.get(Integer.valueOf(i16));
    }

    public abstract ng<T> a(T t16);

    public synchronized ng<T> b(T t16) {
        ng<T> ngVarA;
        ngVarA = a((nh<T>) t16);
        int iIncrementAndGet = this.f32014i.incrementAndGet();
        ngVarA.f32002a = iIncrementAndGet;
        this.f32007b.put(Integer.valueOf(iIncrementAndGet), ngVarA);
        this.f32009d.put(Integer.valueOf(ngVarA.f32002a), ngVarA);
        LogUtil.a("BufferingElement add mNextAdds " + ngVarA.f32002a + " size:" + this.f32009d.size() + " this:" + this);
        this.f32006a.i(true);
        return ngVarA;
    }

    public void c() {
    }

    public abstract void c(ng<T> ngVar);

    public final synchronized void d() {
        c();
        a(this.f32013h, this.f32012g);
        a(this.f32011f, this.f32010e);
        a(this.f32009d, this.f32008c);
        this.f32009d.clear();
        this.f32011f.clear();
        this.f32013h.clear();
        Iterator<Map.Entry<Integer, ng<T>>> it = this.f32008c.entrySet().iterator();
        while (it.hasNext()) {
            c(it.next().getValue());
        }
        Iterator<Map.Entry<Integer, ng<T>>> it5 = this.f32010e.entrySet().iterator();
        while (it5.hasNext()) {
            d(it5.next().getValue());
        }
        Iterator<Map.Entry<Integer, ng<T>>> it6 = this.f32012g.entrySet().iterator();
        while (it6.hasNext()) {
            e(it6.next().getValue());
        }
        this.f32012g.clear();
        this.f32010e.clear();
        this.f32008c.clear();
        e();
    }

    public abstract void d(ng<T> ngVar);

    public void e() {
    }

    public abstract void e(ng<T> ngVar);

    public abstract void f(ng<T> ngVar);

    public boolean f() {
        return false;
    }

    public final synchronized void a(ng<T> ngVar) {
        if (this.f32007b.get(Integer.valueOf(ngVar.f32002a)) == null) {
            return;
        }
        this.f32011f.put(Integer.valueOf(ngVar.f32002a), ngVar);
        this.f32006a.i(true);
    }

    public final Context a() {
        tk tkVar = this.f32006a;
        if (tkVar == null) {
            return null;
        }
        return tkVar.A();
    }

    public final synchronized void b(ng<T> ngVar) {
        f(ngVar);
        if (this.f32007b.get(Integer.valueOf(ngVar.f32002a)) == null) {
            return;
        }
        if (this.f32009d.get(Integer.valueOf(ngVar.f32002a)) == null) {
            this.f32013h.put(Integer.valueOf(ngVar.f32002a), ngVar);
        }
        this.f32007b.remove(Integer.valueOf(ngVar.f32002a));
        this.f32009d.remove(Integer.valueOf(ngVar.f32002a));
        this.f32011f.remove(Integer.valueOf(ngVar.f32002a));
        this.f32006a.i(true);
    }

    private static <A, B> void a(Map<A, B> map, Map<A, B> map2) {
        HashMap map3 = new HashMap(map2);
        map2.clear();
        map2.putAll(map);
        map.clear();
        map.putAll(map3);
    }

    public Pair<VectorOverlay, TencentMap.IClickedObject> a(LatLng latLng, long j16, String str, String str2) {
        return new Pair<>(null, null);
    }

    public final synchronized void b() {
        g();
    }
}
