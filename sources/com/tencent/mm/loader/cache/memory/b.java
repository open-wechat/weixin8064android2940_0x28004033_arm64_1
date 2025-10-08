package com.tencent.mm.loader.cache.memory;

import android.graphics.Bitmap;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.MMTrimMemoryEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import mn0.h;
import on0.f;
import rj.j;
import rj0.g;

/* loaded from: classes9.dex */
public class b extends e {

    /* renamed from: c */
    public static final int f64634c;

    /* renamed from: a */
    public final j f64635a;

    /* renamed from: b */
    public final j f64636b;

    static {
        h hVar = d.f64638a;
        f64634c = 524288;
    }

    public b() {
        h hVar = d.f64638a;
        this.f64635a = d.f64638a;
        this.f64636b = d.f64639b;
        new IListener<MMTrimMemoryEvent>(this) { // from class: com.tencent.mm.loader.cache.memory.DefaultImageMemoryCache$MMTrimMemoryEventListener

            /* renamed from: d, reason: collision with root package name */
            public final WeakReference f64631d;

            {
                super(b0.f50648d);
                this.f64631d = new WeakReference(this);
                this.__eventId = 708811463;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                b bVar = (b) this.f64631d.get();
                if (bVar == null) {
                    m2.j("MicroMsg.Loader.DefaultImageMemoryCacheListener", "received MMTrimMemoryEvent: DefaultImageMemoryCache was gone", null);
                    dead();
                } else if (qy1.d.g().l("clicfg_matrix_trim_memory_defaultimagememorycache_v2", true, false, true)) {
                    m2.e("MicroMsg.Loader.DefaultImageMemoryCacheListener", "received MMTrimMemoryEvent: DefaultImageMemoryCache", null);
                    j jVar = bVar.f64635a;
                    if (jVar != null) {
                        f fVar = (f) jVar;
                        m2.e("MicroMsg.Loader.DefaultImageMemoryCacheListener", "received MMTrimMemoryEvent: clear [defaultImageMemoryCache][%s]", Integer.valueOf(fVar.size()));
                        fVar.clear();
                    }
                }
                return false;
            }
        }.alive();
    }

    @Override // com.tencent.mm.loader.cache.memory.e
    public g a(sj0.a aVar, nj0.a aVar2) {
        if (x8.K0((String) aVar.f356742a)) {
            return null;
        }
        String strB = b(aVar, aVar2);
        Bitmap bitmap = (Bitmap) ((h) this.f64635a).get(strB);
        if (bitmap == null) {
            bitmap = (Bitmap) ((h) this.f64636b).get(strB);
        }
        if (bitmap != null) {
            return new g(bitmap);
        }
        return null;
    }

    @Override // com.tencent.mm.loader.cache.memory.e
    public void c(sj0.a aVar, nj0.a aVar2, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (aVar == null) {
            return;
        }
        if (x8.K0((String) aVar.f356742a)) {
            m2.s("MicroMsg.Loader.DefaultImageMemoryCacheListener", "[cpan] put failed. key is null.", null);
            return;
        }
        if (bitmap == null) {
            m2.s("MicroMsg.Loader.DefaultImageMemoryCacheListener", "[cpan] put failed.value is null.", null);
            return;
        }
        long jA = xj0.a.a(bitmap);
        x8.e0(jA);
        if (jA > f64634c) {
            ((h) this.f64636b).put(b(aVar, aVar2), bitmap);
        } else {
            ((h) this.f64635a).put(b(aVar, aVar2), bitmap);
        }
    }

    @Override // com.tencent.mm.loader.cache.memory.e
    public void d(sj0.a aVar, nj0.a aVar2) {
        ((h) this.f64635a).remove((String) aVar.f356742a);
        ((h) this.f64636b).remove((String) aVar.f356742a);
    }
}
