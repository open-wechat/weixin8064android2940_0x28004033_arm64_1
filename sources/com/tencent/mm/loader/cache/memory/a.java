package com.tencent.mm.loader.cache.memory;

import android.graphics.Bitmap;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.MMTrimMemoryEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import mn0.h;
import rj0.g;

/* loaded from: classes9.dex */
public class a extends e {

    /* renamed from: a, reason: collision with root package name */
    public final h f64633a = new h(50, a.class);

    public a() {
        final WeakReference weakReference = new WeakReference(this);
        new IListener<MMTrimMemoryEvent>(weakReference) { // from class: com.tencent.mm.loader.cache.memory.DefaultBitmapMemoryCache$MMTrimMemoryEventListener

            /* renamed from: d, reason: collision with root package name */
            public final WeakReference f64630d;

            {
                super(b0.f50648d);
                this.f64630d = weakReference;
                this.__eventId = 708811463;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MMTrimMemoryEvent event = (MMTrimMemoryEvent) iEvent;
                o.g(event, "event");
                WeakReference weakReference2 = this.f64630d;
                a aVar = weakReference2 != null ? (a) weakReference2.get() : null;
                if (aVar == null) {
                    m2.j("MicroMsg.Loader.DefaultImageMemoryCacheListener", "received MMTrimMemoryEvent: DefaultBitmapMemoryCache was gone", null);
                    dead();
                } else if (qy1.d.g().l("clicfg_matrix_trim_memory_defaultbitmapmemorycache_v2", true, false, true)) {
                    m2.e("MicroMsg.Loader.DefaultImageMemoryCacheListener", "received MMTrimMemoryEvent: DefaultBitmapMemoryCache", null);
                    h hVar = aVar.f64633a;
                    m2.e("MicroMsg.Loader.DefaultImageMemoryCacheListener", "received MMTrimMemoryEvent: clear [defaultImageMemoryCache][%s]", Integer.valueOf(hVar.size()));
                    hVar.clear();
                }
                return false;
            }
        }.alive();
    }

    @Override // com.tencent.mm.loader.cache.memory.e
    public g a(sj0.a url, nj0.a aVar) {
        o.g(url, "url");
        Bitmap bitmap = (Bitmap) this.f64633a.get(b(url, aVar));
        if (bitmap != null) {
            return new g(bitmap);
        }
        return null;
    }

    @Override // com.tencent.mm.loader.cache.memory.e
    public void c(sj0.a url, nj0.a aVar, Object obj) {
        Bitmap value = (Bitmap) obj;
        o.g(url, "url");
        o.g(value, "value");
        this.f64633a.put(b(url, aVar), value);
    }

    @Override // com.tencent.mm.loader.cache.memory.e
    public void d(sj0.a url, nj0.a aVar) {
        o.g(url, "url");
        this.f64633a.remove(b(url, aVar));
    }
}
