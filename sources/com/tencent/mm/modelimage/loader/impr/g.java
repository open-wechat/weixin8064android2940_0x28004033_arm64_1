package com.tencent.mm.modelimage.loader.impr;

import android.graphics.Bitmap;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.MMTrimMemoryEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import xu0.o;

/* loaded from: classes9.dex */
public class g implements o {

    /* renamed from: a */
    public final rj.j f66976a = new mn0.h(50, g.class);

    /* renamed from: b */
    public final rj.j f66977b = new mn0.h(10, g.class);

    public g() {
        new IListener<MMTrimMemoryEvent>(this) { // from class: com.tencent.mm.modelimage.loader.impr.DefaultImageMemoryCacheListener$MMTrimMemoryEventListener

            /* renamed from: d, reason: collision with root package name */
            public final WeakReference f66974d;

            {
                super(b0.f50648d);
                this.f66974d = new WeakReference(this);
                this.__eventId = 708811463;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                g gVar = (g) this.f66974d.get();
                if (gVar == null) {
                    m2.j("MicroMsg.imageloader.DefaultImageMemoryCacheListener", "received MMTrimMemoryEvent: DefaultImageMemoryCacheListener was gone", null);
                    dead();
                } else if (qy1.d.g().l("clicfg_matrix_trim_memory_defaultimagememorycachelistener_v2", true, false, true)) {
                    m2.e("MicroMsg.imageloader.DefaultImageMemoryCacheListener", "received MMTrimMemoryEvent: DefaultImageMemoryCacheListener", null);
                    rj.j jVar = gVar.f66976a;
                    if (jVar != null) {
                        on0.f fVar = (on0.f) jVar;
                        m2.e("MicroMsg.imageloader.DefaultImageMemoryCacheListener", "received MMTrimMemoryEvent: clear [defaultImageMemoryCache][%s]", Integer.valueOf(fVar.size()));
                        fVar.clear();
                    }
                    rj.j jVar2 = gVar.f66977b;
                    if (jVar2 != null) {
                        on0.f fVar2 = (on0.f) jVar2;
                        m2.e("MicroMsg.imageloader.DefaultImageMemoryCacheListener", "received MMTrimMemoryEvent: clear [bigImageMemoryCache][%s]", Integer.valueOf(fVar2.size()));
                        fVar2.clear();
                    }
                }
                return false;
            }
        }.alive();
    }

    @Override // xu0.o
    public void a(String str, Bitmap bitmap) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.imageloader.DefaultImageMemoryCacheListener", "[cpan] put failed. key is null.", null);
            return;
        }
        if (bitmap == null) {
            m2.s("MicroMsg.imageloader.DefaultImageMemoryCacheListener", "[cpan] put failed.value is null.", null);
            return;
        }
        long byteCount = bitmap.getByteCount();
        x8.e0(byteCount);
        if (byteCount > 524288) {
            ((mn0.h) this.f66977b).put(str, bitmap);
        } else {
            ((mn0.h) this.f66976a).put(str, bitmap);
        }
    }

    @Override // xu0.o
    public void clear() {
        synchronized (this) {
            rj.j jVar = this.f66976a;
            if (jVar != null) {
                Map mapL = ((mn0.h) jVar).l();
                if (!mapL.isEmpty() && mapL.size() > 0) {
                    Iterator it = mapL.entrySet().iterator();
                    while (it.hasNext()) {
                        Bitmap bitmap = (Bitmap) ((Map.Entry) it.next()).getValue();
                        if (bitmap != null && !bitmap.isRecycled()) {
                            m2.j("MicroMsg.imageloader.DefaultImageMemoryCacheListener", "recycle bitmap:%s, not need", bitmap.toString());
                        }
                    }
                }
                ((on0.f) this.f66976a).clear();
            }
            rj.j jVar2 = this.f66977b;
            if (jVar2 != null) {
                Map mapL2 = ((mn0.h) jVar2).l();
                if (!mapL2.isEmpty() && mapL2.size() > 0) {
                    Iterator it5 = mapL2.entrySet().iterator();
                    while (it5.hasNext()) {
                        Bitmap bitmap2 = (Bitmap) ((Map.Entry) it5.next()).getValue();
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            m2.j("MicroMsg.imageloader.DefaultImageMemoryCacheListener", "recycle bitmap:%s. not need", bitmap2.toString());
                        }
                    }
                }
                ((on0.f) this.f66977b).clear();
            }
        }
    }

    @Override // xu0.o
    public Bitmap get(String str) {
        if (x8.K0(str)) {
            return null;
        }
        rj.j jVar = this.f66976a;
        if (((mn0.h) jVar).get(str) == null) {
            jVar = this.f66977b;
        }
        return (Bitmap) ((mn0.h) jVar).get(str);
    }

    @Override // xu0.o
    public void remove(String str) {
        ((mn0.h) this.f66976a).remove(str);
        ((mn0.h) this.f66977b).remove(str);
    }
}
