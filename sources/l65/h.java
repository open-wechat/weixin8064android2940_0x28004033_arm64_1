package l65;

import android.graphics.Bitmap;
import android.util.LruCache;
import com.tencent.tav.core.AssetImageGenerator;
import com.tencent.tav.coremedia.CGSize;
import com.tencent.tavkit.component.TAVSourceImageGenerator;
import com.tencent.tavkit.composition.TAVSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ph5.d0;
import ph5.h0;
import ph5.n0;

/* loaded from: classes13.dex */
public final class h implements k {

    /* renamed from: h */
    public static final c f296176h = new c(null);

    /* renamed from: i */
    public static final LruCache f296177i = new LruCache(200);

    /* renamed from: a */
    public final di5.a f296178a;

    /* renamed from: b */
    public final String f296179b;

    /* renamed from: c */
    public TAVSourceImageGenerator f296180c;

    /* renamed from: f */
    public boolean f296183f;

    /* renamed from: d */
    public final CGSize f296181d = new CGSize(300.0f, 300.0f);

    /* renamed from: e */
    public final LinkedList f296182e = new LinkedList();

    /* renamed from: g */
    public final AssetImageGenerator.ImageGeneratorListener f296184g = new g(this);

    public h(di5.a aVar, String str) {
        this.f296178a = aVar;
        this.f296179b = str;
        r65.b.c("MicroMsg.VLogCompositionCoverGenerator", "init: " + hashCode(), new Object[0]);
    }

    @Override // l65.k
    public void a(List times, di5.p callback) {
        kotlin.jvm.internal.o.g(times, "times");
        kotlin.jvm.internal.o.g(callback, "callback");
        ArrayList arrayList = new ArrayList();
        Iterator it = times.iterator();
        while (true) {
            boolean z16 = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            long jLongValue = ((Number) next).longValue();
            r65.b.c("MicroMsg.VLogCompositionCoverGenerator", "requestFrames: " + jLongValue, new Object[0]);
            Bitmap bitmap = (Bitmap) f296177i.get(this.f296179b + '-' + jLongValue);
            if (bitmap != null) {
                callback.invoke(Long.valueOf(jLongValue), bitmap);
            } else {
                z16 = true;
            }
            if (z16) {
                arrayList.add(next);
            }
        }
        List listO = n0.O(arrayList);
        ArrayList arrayList2 = new ArrayList(d0.q(listO, 10));
        Iterator it5 = listO.iterator();
        while (it5.hasNext()) {
            arrayList2.add(new d(((Number) it5.next()).longValue(), callback, null, 4, null));
        }
        if (arrayList2.isEmpty()) {
            r65.b.c("MicroMsg.VLogCompositionCoverGenerator", "requestFrames: no new request", new Object[0]);
            return;
        }
        synchronized (this.f296182e) {
            this.f296182e.addAll(arrayList2);
        }
        e();
    }

    @Override // l65.k
    public void b(long j16) {
        synchronized (this.f296182e) {
            h0.A(this.f296182e, new e(j16));
        }
    }

    public final void c() {
        AssetImageGenerator assetImageGenerator;
        if (this.f296180c != null) {
            r65.b.c("MicroMsg.VLogCompositionCoverGenerator", "destroy generator: " + this.f296180c, new Object[0]);
            TAVSourceImageGenerator tAVSourceImageGenerator = this.f296180c;
            if (tAVSourceImageGenerator != null && (assetImageGenerator = tAVSourceImageGenerator.getAssetImageGenerator()) != null) {
                assetImageGenerator.release();
            }
            this.f296180c = null;
        }
    }

    public final void d() {
        AssetImageGenerator assetImageGenerator;
        if (this.f296180c == null) {
            this.f296180c = new TAVSourceImageGenerator((TAVSource) this.f296178a.invoke(), this.f296181d);
            r65.b.c("MicroMsg.VLogCompositionCoverGenerator", "create generator " + this.f296180c, new Object[0]);
            TAVSourceImageGenerator tAVSourceImageGenerator = this.f296180c;
            if (tAVSourceImageGenerator == null || (assetImageGenerator = tAVSourceImageGenerator.getAssetImageGenerator()) == null) {
                return;
            }
            assetImageGenerator.setApertureMode(AssetImageGenerator.ApertureMode.aspectFill);
        }
    }

    @Override // l65.k
    public void destroy() {
        r65.b.c("MicroMsg.VLogCompositionCoverGenerator", "destroy: " + hashCode(), new Object[0]);
        synchronized (this.f296182e) {
            this.f296182e.clear();
        }
        c();
    }

    public final void e() {
        synchronized (this.f296182e) {
            if (this.f296183f) {
                return;
            }
            if (!this.f296182e.isEmpty()) {
                Object obj = this.f296182e.get(0);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                d dVar = (d) obj;
                d();
                this.f296183f = true;
                TAVSourceImageGenerator tAVSourceImageGenerator = this.f296180c;
                if (tAVSourceImageGenerator != null) {
                    tAVSourceImageGenerator.generateThumbnailAtTime(dVar.f296170c, this.f296184g);
                }
            } else {
                c();
            }
        }
    }

    @Override // l65.k
    public void setSize(int i16, int i17) {
        CGSize cGSize = this.f296181d;
        cGSize.width = i16;
        cGSize.height = i17;
    }
}
