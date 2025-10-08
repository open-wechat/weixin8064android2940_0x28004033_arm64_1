package wj0;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.o;
import mj0.n;
import pj0.u;
import rj0.i;

/* loaded from: classes15.dex */
public abstract class h extends pj0.d {

    /* renamed from: f */
    public final sj0.a f392479f;

    /* renamed from: g */
    public final mj0.f f392480g;

    /* renamed from: h */
    public final fj0.h f392481h;

    /* renamed from: i */
    public final w1 f392482i;

    /* renamed from: m */
    public final String f392483m;

    /* renamed from: n */
    public u f392484n;

    /* renamed from: o */
    public final ConcurrentLinkedQueue f392485o;

    /* renamed from: p */
    public final ConcurrentLinkedQueue f392486p;

    /* renamed from: q */
    public rj0.e f392487q;

    public h(sj0.a url, mj0.f target, fj0.h REAPER, w1 w1Var) {
        o.g(url, "url");
        o.g(target, "target");
        o.g(REAPER, "REAPER");
        this.f392479f = url;
        this.f392480g = target;
        this.f392481h = REAPER;
        this.f392482i = w1Var;
        this.f392483m = "MicroMsg.Loader.ImageLoader.ImageLoadTask";
        this.f392484n = u.f327772d;
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        this.f392485o = concurrentLinkedQueue;
        ConcurrentLinkedQueue concurrentLinkedQueue2 = new ConcurrentLinkedQueue();
        this.f392486p = concurrentLinkedQueue2;
        oj0.c cVar = REAPER.f229631g;
        if (cVar != null) {
            concurrentLinkedQueue.add(cVar);
        }
        concurrentLinkedQueue2.add(REAPER.f229628d);
    }

    @Override // pj0.d
    public void a() {
        System.currentTimeMillis();
        ij0.h fileType = this.f392481h.f229626b.f270488d;
        g gVar = new g(this);
        e eVar = (e) this;
        o.g(fileType, "fileType");
        try {
            eVar.h(fileType, gVar);
        } catch (Exception e16) {
            m2.n("MicroMsg.Loader.ImageLoadWorkTask", e16, "[ImageLoader execute] " + e16.getMessage() + " run error " + eVar.f392479f + " [debug info null]", new Object[0]);
            gVar.b();
        }
    }

    @Override // pj0.d
    public boolean c(pj0.d newTask) {
        o.g(newTask, "newTask");
        boolean z16 = !(this.f392480g instanceof mj0.a);
        synchronized (this) {
            if (!z16) {
                if (newTask instanceof h) {
                    if (this.f392487q != null) {
                        m2.j(this.f392483m, "[isCanReplaceCallback] task has end! url=" + this.f392479f, null);
                        ConcurrentLinkedQueue concurrentLinkedQueue = ((h) newTask).f392485o;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : concurrentLinkedQueue) {
                            if (obj instanceof oj0.c) {
                                arrayList.add(obj);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((oj0.c) it.next()).a(this.f392479f, this.f392480g.f305578a, this.f392487q);
                        }
                        ConcurrentLinkedQueue concurrentLinkedQueue2 = ((h) newTask).f392486p;
                        ArrayList<oj0.e> arrayList2 = new ArrayList();
                        for (Object obj2 : concurrentLinkedQueue2) {
                            if (obj2 instanceof oj0.e) {
                                arrayList2.add(obj2);
                            }
                        }
                        for (oj0.e eVar : arrayList2) {
                            sj0.a aVar = this.f392479f;
                            n nVar = this.f392480g.f305578a;
                            rj0.e eVar2 = this.f392487q;
                            eVar.a(aVar, nVar, eVar2 != null ? eVar2.f346457b : null);
                        }
                    } else {
                        ConcurrentLinkedQueue concurrentLinkedQueue3 = this.f392485o;
                        ConcurrentLinkedQueue concurrentLinkedQueue4 = ((h) newTask).f392485o;
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj3 : concurrentLinkedQueue4) {
                            if (obj3 instanceof oj0.c) {
                                arrayList3.add(obj3);
                            }
                        }
                        concurrentLinkedQueue3.addAll(arrayList3);
                        ConcurrentLinkedQueue concurrentLinkedQueue5 = this.f392486p;
                        ConcurrentLinkedQueue concurrentLinkedQueue6 = ((h) newTask).f392486p;
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj4 : concurrentLinkedQueue6) {
                            if (obj4 instanceof oj0.e) {
                                arrayList4.add(obj4);
                            }
                        }
                        concurrentLinkedQueue5.addAll(arrayList4);
                    }
                }
            }
        }
        return z16;
    }

    @Override // pj0.d
    public String d() {
        String string = this.f392479f.toString();
        o.f(string, "toString(...)");
        return string;
    }

    public final void e(i httpResponse, rj0.g source, rj0.g gVar, h task) {
        o.g(httpResponse, "httpResponse");
        o.g(source, "source");
        o.g(task, "task");
        fj0.h hVar = this.f392481h;
        ij0.i iVar = hVar.f229626b;
        if (iVar.f270486b) {
            hVar.f229634j.f(this.f392479f, httpResponse, source, gVar, iVar, hVar);
        }
    }

    public final void f(rj0.e eVar) {
        synchronized (this) {
            this.f392487q = eVar;
            Iterator it = this.f392485o.iterator();
            while (it.hasNext()) {
                ((oj0.c) it.next()).a(this.f392479f, this.f392480g.f305578a, eVar);
            }
            Iterator it5 = this.f392486p.iterator();
            while (it5.hasNext()) {
                ((oj0.e) it5.next()).a(this.f392479f, this.f392480g.f305578a, eVar != null ? eVar.f346457b : null);
            }
        }
    }

    public final void g(rj0.e resultData) {
        fj0.h hVar;
        oj0.d dVar;
        o.g(resultData, "resultData");
        if (!resultData.a()) {
            resultData = null;
        }
        if (resultData == null || (dVar = (hVar = this.f392481h).f229629e) == null) {
            return;
        }
        v.V(new kj0.f((kj0.g) dVar, hVar.a().f305578a));
    }
}
