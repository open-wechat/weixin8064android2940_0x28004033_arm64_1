package com.tencent.mapsdk.internal;

import com.tencent.tencentmap.mapsdk.maps.model.Arc;
import com.tencent.tencentmap.mapsdk.maps.model.ArcOptions;
import com.tencent.tencentmap.mapsdk.maps.model.Circle;
import com.tencent.tencentmap.mapsdk.maps.model.CircleOptions;
import com.tencent.tencentmap.mapsdk.maps.model.IndoorBuilding;
import com.tencent.tencentmap.mapsdk.maps.model.Marker;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerOptions;
import com.tencent.tencentmap.mapsdk.maps.model.Polygon;
import com.tencent.tencentmap.mapsdk.maps.model.PolygonOptions;
import com.tencent.tencentmap.mapsdk.maps.model.Polyline;
import com.tencent.tencentmap.mapsdk.maps.model.PolylineOptions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes11.dex */
public final class bh {

    /* renamed from: l */
    private static final Comparator<ez> f30382l = new Comparator<ez>() { // from class: com.tencent.mapsdk.internal.bh.1
        private static int a(ez ezVar, ez ezVar2) {
            return ezVar.getLevel() != ezVar2.getLevel() ? Float.compare(ezVar.getLevel(), ezVar2.getLevel()) : ezVar.getZIndex() != ezVar2.getZIndex() ? Float.compare(ezVar.getZIndex(), ezVar2.getZIndex()) : Long.compare(ezVar.o(), ezVar2.o());
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(ez ezVar, ez ezVar2) {
            ez ezVar3 = ezVar;
            ez ezVar4 = ezVar2;
            return ezVar3.getLevel() != ezVar4.getLevel() ? Float.compare(ezVar3.getLevel(), ezVar4.getLevel()) : ezVar3.getZIndex() != ezVar4.getZIndex() ? Float.compare(ezVar3.getZIndex(), ezVar4.getZIndex()) : Long.compare(ezVar3.o(), ezVar4.o());
        }
    };

    /* renamed from: m */
    private static final Comparator<ez> f30383m = new Comparator<ez>() { // from class: com.tencent.mapsdk.internal.bh.2
        private static int a(ez ezVar, ez ezVar2) {
            return ezVar.getLevel() != ezVar2.getLevel() ? Float.compare(ezVar2.getLevel(), ezVar.getLevel()) : ezVar.getZIndex() != ezVar2.getZIndex() ? Float.compare(ezVar2.getZIndex(), ezVar.getZIndex()) : Long.compare(ezVar2.o(), ezVar.o());
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(ez ezVar, ez ezVar2) {
            ez ezVar3 = ezVar;
            ez ezVar4 = ezVar2;
            return ezVar3.getLevel() != ezVar4.getLevel() ? Float.compare(ezVar4.getLevel(), ezVar3.getLevel()) : ezVar3.getZIndex() != ezVar4.getZIndex() ? Float.compare(ezVar4.getZIndex(), ezVar3.getZIndex()) : Long.compare(ezVar4.o(), ezVar3.o());
        }
    };

    /* renamed from: a */
    public final Map<String, ez> f30384a = new ConcurrentHashMap();

    /* renamed from: b */
    public final List<ez> f30385b = new CopyOnWriteArrayList();

    /* renamed from: c */
    public final List<ez> f30386c = new CopyOnWriteArrayList();

    /* renamed from: d */
    public final List<ez> f30387d = new CopyOnWriteArrayList();

    /* renamed from: e */
    public final List<ez> f30388e = new CopyOnWriteArrayList();

    /* renamed from: f */
    public final List<ez> f30389f = new CopyOnWriteArrayList();

    /* renamed from: g */
    public final List<ez> f30390g = new CopyOnWriteArrayList();

    /* renamed from: h */
    public final List<ev> f30391h = new CopyOnWriteArrayList();

    /* renamed from: i */
    public final az f30392i;

    /* renamed from: j */
    public final be f30393j;

    /* renamed from: k */
    private IndoorBuilding f30394k;

    /* renamed from: com.tencent.mapsdk.internal.bh$1 */
    public static class AnonymousClass1 implements Comparator<ez> {
        private static int a(ez ezVar, ez ezVar2) {
            return ezVar.getLevel() != ezVar2.getLevel() ? Float.compare(ezVar.getLevel(), ezVar2.getLevel()) : ezVar.getZIndex() != ezVar2.getZIndex() ? Float.compare(ezVar.getZIndex(), ezVar2.getZIndex()) : Long.compare(ezVar.o(), ezVar2.o());
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(ez ezVar, ez ezVar2) {
            ez ezVar3 = ezVar;
            ez ezVar4 = ezVar2;
            return ezVar3.getLevel() != ezVar4.getLevel() ? Float.compare(ezVar3.getLevel(), ezVar4.getLevel()) : ezVar3.getZIndex() != ezVar4.getZIndex() ? Float.compare(ezVar3.getZIndex(), ezVar4.getZIndex()) : Long.compare(ezVar3.o(), ezVar4.o());
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.bh$2 */
    public static class AnonymousClass2 implements Comparator<ez> {
        private static int a(ez ezVar, ez ezVar2) {
            return ezVar.getLevel() != ezVar2.getLevel() ? Float.compare(ezVar2.getLevel(), ezVar.getLevel()) : ezVar.getZIndex() != ezVar2.getZIndex() ? Float.compare(ezVar2.getZIndex(), ezVar.getZIndex()) : Long.compare(ezVar2.o(), ezVar.o());
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(ez ezVar, ez ezVar2) {
            ez ezVar3 = ezVar;
            ez ezVar4 = ezVar2;
            return ezVar3.getLevel() != ezVar4.getLevel() ? Float.compare(ezVar4.getLevel(), ezVar3.getLevel()) : ezVar3.getZIndex() != ezVar4.getZIndex() ? Float.compare(ezVar4.getZIndex(), ezVar3.getZIndex()) : Long.compare(ezVar4.o(), ezVar3.o());
        }
    }

    public enum a {
        ASC(bh.f30382l),
        DESC(bh.f30383m);


        /* renamed from: c */
        public final Comparator<ez> f30398c;

        a(Comparator comparator) {
            this.f30398c = comparator;
        }

        private Comparator<ez> a() {
            return this.f30398c;
        }
    }

    public bh(az azVar, bd bdVar) {
        this.f30392i = azVar;
        this.f30393j = new be(bdVar);
    }

    private Arc a(ArcOptions arcOptions) {
        pl plVar = new pl(arcOptions, this.f30392i);
        ar arVar = new ar(plVar);
        this.f30384a.put(plVar.getId(), arVar);
        this.f30387d.add(arVar);
        a((ev) plVar);
        return arVar;
    }

    private ew b(pp ppVar) {
        ps psVar = new ps((tr) this.f30392i, ppVar);
        this.f30386c.add(psVar);
        return psVar;
    }

    private List<ez> c(a aVar) {
        ArrayList arrayList = new ArrayList(this.f30389f);
        arrayList.addAll(this.f30390g);
        Collections.sort(arrayList, aVar.f30398c);
        return arrayList;
    }

    private List<ez> f() {
        return c(a.ASC);
    }

    private List<ez> g() {
        return c(a.ASC);
    }

    private List<ez> h() {
        return c(a.ASC);
    }

    private List<Arc> i() {
        a aVar = a.ASC;
        ArrayList arrayList = new ArrayList();
        for (ez ezVar : this.f30387d) {
            if (ezVar instanceof ar) {
                arrayList.add((ar) ezVar);
            }
        }
        Collections.sort(arrayList, aVar.f30398c);
        return new ArrayList(arrayList);
    }

    private List<ew> j() {
        a aVar = a.ASC;
        ArrayList arrayList = new ArrayList();
        for (ez ezVar : this.f30386c) {
            if (ezVar instanceof am) {
                arrayList.add((am) ezVar);
            }
        }
        Collections.sort(arrayList, aVar.f30398c);
        return new ArrayList(arrayList);
    }

    private List<Polyline> k() {
        a aVar = a.ASC;
        ArrayList arrayList = new ArrayList();
        for (ez ezVar : this.f30388e) {
            if (ezVar instanceof ax) {
                arrayList.add((ax) ezVar);
            }
        }
        Collections.sort(arrayList, aVar.f30398c);
        return new ArrayList(arrayList);
    }

    private List<Circle> l() {
        a aVar = a.ASC;
        ArrayList arrayList = new ArrayList();
        for (ez ezVar : this.f30390g) {
            if (ezVar instanceof as) {
                arrayList.add((as) ezVar);
            }
        }
        Collections.sort(arrayList, aVar.f30398c);
        return new ArrayList(arrayList);
    }

    private void m() {
        Iterator<ez> it = this.f30384a.values().iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    private Iterable<ez> n() {
        ArrayList arrayList = new ArrayList(this.f30384a.values());
        Collections.sort(arrayList, a.ASC.f30398c);
        return arrayList;
    }

    private Iterable<ez> o() {
        return this.f30384a.values();
    }

    private List<Arc> d(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (ez ezVar : this.f30387d) {
            if (ezVar instanceof ar) {
                arrayList.add((ar) ezVar);
            }
        }
        Collections.sort(arrayList, aVar.f30398c);
        return new ArrayList(arrayList);
    }

    private List<ew> e(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (ez ezVar : this.f30386c) {
            if (ezVar instanceof am) {
                arrayList.add((am) ezVar);
            }
        }
        Collections.sort(arrayList, aVar.f30398c);
        return new ArrayList(arrayList);
    }

    private List<Marker> f(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (ez ezVar : this.f30385b) {
            if (ezVar instanceof av) {
                arrayList.add((av) ezVar);
            }
        }
        Collections.sort(arrayList, aVar.f30398c);
        return new ArrayList(arrayList);
    }

    private List<Polyline> g(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (ez ezVar : this.f30388e) {
            if (ezVar instanceof ax) {
                arrayList.add((ax) ezVar);
            }
        }
        Collections.sort(arrayList, aVar.f30398c);
        return new ArrayList(arrayList);
    }

    private List<Polygon> h(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (ez ezVar : this.f30389f) {
            if (ezVar instanceof aw) {
                arrayList.add((aw) ezVar);
            }
        }
        Collections.sort(arrayList, aVar.f30398c);
        return new ArrayList(arrayList);
    }

    private boolean b(String str) {
        ao aoVarF_;
        ez ezVarRemove = this.f30384a.remove(str);
        if (ezVarRemove != null) {
            if (ezVarRemove instanceof av) {
                this.f30385b.remove(ezVarRemove);
            } else if (ezVarRemove instanceof ar) {
                this.f30387d.remove(ezVarRemove);
            } else if (ezVarRemove instanceof ax) {
                this.f30388e.remove(ezVarRemove);
            } else if (ezVarRemove instanceof as) {
                this.f30390g.remove(ezVarRemove);
            } else if (ezVarRemove instanceof am) {
                this.f30386c.remove(ezVarRemove);
            } else if (ezVarRemove instanceof aw) {
                this.f30389f.remove(ezVarRemove);
            }
            if ((ezVarRemove instanceof au) && (aoVarF_ = ((au) ezVarRemove).f_()) != null) {
                this.f30391h.remove(aoVarF_);
            }
        }
        return ezVarRemove != null;
    }

    public final List<Polygon> c() {
        a aVar = a.ASC;
        ArrayList arrayList = new ArrayList();
        for (ez ezVar : this.f30389f) {
            if (ezVar instanceof aw) {
                arrayList.add((aw) ezVar);
            }
        }
        Collections.sort(arrayList, aVar.f30398c);
        return new ArrayList(arrayList);
    }

    public final Circle a(CircleOptions circleOptions) {
        pm pmVar = new pm(this.f30392i);
        pmVar.a(circleOptions);
        as asVar = new as(pmVar);
        this.f30384a.put(pmVar.getId(), asVar);
        this.f30390g.add(asVar);
        a((ev) pmVar);
        return asVar;
    }

    private List<Circle> i(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (ez ezVar : this.f30390g) {
            if (ezVar instanceof as) {
                arrayList.add((as) ezVar);
            }
        }
        Collections.sort(arrayList, aVar.f30398c);
        return new ArrayList(arrayList);
    }

    private Polygon a(PolygonOptions polygonOptions) {
        pq pqVar = new pq(this.f30392i, polygonOptions);
        aw awVar = new aw(pqVar);
        this.f30384a.put(pqVar.getId(), awVar);
        this.f30389f.add(awVar);
        a((ev) pqVar);
        return awVar;
    }

    public final Polyline a(PolylineOptions polylineOptions) {
        pr prVar = new pr(this.f30392i);
        prVar.setPolylineOptions(polylineOptions);
        ax axVar = new ax(prVar);
        this.f30384a.put(prVar.getId(), axVar);
        this.f30388e.add(axVar);
        a((ev) prVar);
        return axVar;
    }

    private List<ez> b(a aVar) {
        ArrayList arrayList = new ArrayList(this.f30388e);
        arrayList.addAll(this.f30387d);
        Collections.sort(arrayList, aVar.f30398c);
        return arrayList;
    }

    public final Marker a(MarkerOptions markerOptions) {
        tr trVar = (tr) this.f30392i;
        pp ppVar = new pp(trVar, markerOptions);
        av avVar = new av(ppVar);
        this.f30384a.put(ppVar.getId(), avVar);
        this.f30385b.add(avVar);
        pt ptVar = trVar.f33601af;
        if (ptVar != null) {
            ptVar.a(ppVar);
        }
        a((ev) ppVar);
        return avVar;
    }

    public final List<Marker> b() {
        a aVar = a.ASC;
        ArrayList arrayList = new ArrayList();
        for (ez ezVar : this.f30385b) {
            if (ezVar instanceof av) {
                arrayList.add((av) ezVar);
            }
        }
        Collections.sort(arrayList, aVar.f30398c);
        return new ArrayList(arrayList);
    }

    private ew a(pp ppVar) {
        pn pnVar = new pn((tr) this.f30392i, ppVar);
        this.f30384a.put(pnVar.getId(), pnVar);
        this.f30386c.add(pnVar);
        return pnVar;
    }

    private void b(ez ezVar) {
        be beVar = this.f30393j;
        if (ezVar != null) {
            synchronized (beVar.f30316a) {
                beVar.f30316a.remove(ezVar);
                beVar.f30317b.add(ezVar);
            }
        }
    }

    public final void a(ev evVar) {
        if (evVar == null || evVar.s() == null) {
            return;
        }
        IndoorBuilding indoorBuilding = this.f30394k;
        if (indoorBuilding != null) {
            evVar.a(indoorBuilding);
        } else {
            evVar.u();
        }
        this.f30391h.add(evVar);
    }

    public final ez a(String str) {
        return this.f30384a.get(str);
    }

    public final <T extends ez> T a(String str, Class<T> cls) {
        T t16 = (T) this.f30384a.get(str);
        if (t16 == null || t16.getClass() != cls) {
            return null;
        }
        return t16;
    }

    public final void a() {
        synchronized (this) {
            Iterator<ez> it = this.f30384a.values().iterator();
            while (it.hasNext()) {
                ez next = it.next();
                if (next != null) {
                    next.remove();
                    it.remove();
                }
            }
        }
        this.f30385b.clear();
        this.f30386c.clear();
        this.f30387d.clear();
        this.f30390g.clear();
        this.f30388e.clear();
        this.f30389f.clear();
    }

    public final List<ez> a(a aVar) {
        ArrayList arrayList = new ArrayList(this.f30385b);
        Collections.sort(arrayList, aVar.f30398c);
        return arrayList;
    }

    public final boolean a(IndoorBuilding indoorBuilding) {
        this.f30394k = indoorBuilding;
        boolean z16 = false;
        for (ev evVar : this.f30391h) {
            if (evVar.s() != null) {
                z16 = true;
                if (indoorBuilding != null) {
                    evVar.a(indoorBuilding);
                } else {
                    evVar.u();
                }
            }
        }
        return z16;
    }

    private void a(ez ezVar) {
        be beVar = this.f30393j;
        synchronized (beVar.f30316a) {
            if (!beVar.f30316a.contains(ezVar)) {
                beVar.f30316a.add(ezVar);
            }
        }
        if (ezVar instanceof ev) {
            a((ev) ezVar);
        }
    }

    private void a(GL10 gl10) {
        this.f30393j.a(gl10);
    }

    private boolean a(float f16, float f17) {
        return this.f30393j.a(f16, f17);
    }
}
