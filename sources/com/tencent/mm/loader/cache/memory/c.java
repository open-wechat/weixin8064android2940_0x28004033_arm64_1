package com.tencent.mm.loader.cache.memory;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.MMTrimMemoryEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import rj.j;
import rj0.f;
import rj0.g;

/* loaded from: classes9.dex */
public final class c extends e {

    /* renamed from: a */
    public final f f64637a = new f(50);

    public c() {
        final WeakReference weakReference = new WeakReference(this);
        new IListener<MMTrimMemoryEvent>(weakReference) { // from class: com.tencent.mm.loader.cache.memory.DefaultMemoryCache$MMTrimMemoryEventListener

            /* renamed from: d, reason: collision with root package name */
            public final WeakReference f64632d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(b0.f50648d);
                o.g(weakReference, "weakTarget");
                this.f64632d = weakReference;
                this.__eventId = 708811463;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int size;
                MMTrimMemoryEvent event = (MMTrimMemoryEvent) iEvent;
                o.g(event, "event");
                c cVar = (c) this.f64632d.get();
                if (cVar == null) {
                    m2.j("MicroMsg.Loader.DefaultImageMemoryCacheListener", "received MMTrimMemoryEvent: DefaultMemoryCache was gone", null);
                    dead();
                } else if (qy1.d.g().l("clicfg_matrix_trim_memory_defaultmemorycache_v2", true, false, true)) {
                    m2.e("MicroMsg.Loader.DefaultImageMemoryCacheListener", "received MMTrimMemoryEvent: DefaultMemoryCache", null);
                    Object[] objArr = new Object[1];
                    f fVar = cVar.f64637a;
                    synchronized (fVar) {
                        j jVar = fVar.f346458a;
                        if (jVar == null) {
                            throw new NullPointerException("mData == null");
                        }
                        size = ((on0.f) jVar).size();
                    }
                    objArr[0] = Integer.valueOf(size);
                    m2.e("MicroMsg.Loader.DefaultImageMemoryCacheListener", "received MMTrimMemoryEvent: clear [defaultImageMemoryCache][%s]", objArr);
                    j jVar2 = cVar.f64637a.f346458a;
                    if (jVar2 == null) {
                        throw new NullPointerException("mData == null");
                    }
                    ((on0.f) jVar2).c(-1);
                }
                return false;
            }
        }.alive();
    }

    @Override // com.tencent.mm.loader.cache.memory.e
    public g a(sj0.a url, nj0.a aVar) {
        o.g(url, "url");
        String strB = b(url, aVar);
        j jVar = this.f64637a.f346458a;
        if (jVar == null) {
            throw new NullPointerException("mData == null");
        }
        Object obj = ((on0.f) jVar).get(strB);
        if (obj != null) {
            return new g(obj);
        }
        return null;
    }

    @Override // com.tencent.mm.loader.cache.memory.e
    public void c(sj0.a url, nj0.a aVar, Object obj) {
        o.g(url, "url");
        this.f64637a.a(b(url, aVar), obj);
    }

    @Override // com.tencent.mm.loader.cache.memory.e
    public void d(sj0.a url, nj0.a aVar) {
        o.g(url, "url");
        String strB = b(url, aVar);
        j jVar = this.f64637a.f346458a;
        if (jVar == null) {
            throw new NullPointerException("mData == null");
        }
        ((on0.f) jVar).remove(strB);
    }
}
