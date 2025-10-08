package mn2;

import android.graphics.Bitmap;
import android.util.LruCache;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ph5.d0;
import ph5.h0;
import ph5.n0;
import rd5.t0;
import y64.v;

/* loaded from: classes10.dex */
public final class j implements l65.k {

    /* renamed from: j, reason: collision with root package name */
    public static final LruCache f305966j = new LruCache(200);

    /* renamed from: a, reason: collision with root package name */
    public final k f305967a;

    /* renamed from: b, reason: collision with root package name */
    public final String f305968b;

    /* renamed from: c, reason: collision with root package name */
    public final String f305969c;

    /* renamed from: d, reason: collision with root package name */
    public final t f305970d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f305971e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f305972f;

    /* renamed from: g, reason: collision with root package name */
    public v f305973g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f305974h;

    /* renamed from: i, reason: collision with root package name */
    public Bitmap f305975i;

    public j(k trackInfo, y64.h hVar) {
        kotlin.jvm.internal.o.g(trackInfo, "trackInfo");
        this.f305967a = trackInfo;
        this.f305968b = trackInfo.f305976n.f342885u;
        String str = "MicroMsg.TPTrackThumbFetcher@" + hashCode();
        this.f305969c = str;
        this.f305970d = new t(trackInfo.f22827a, trackInfo.f22828b);
        this.f305971e = new LinkedList();
        if (w6.k(trackInfo.f305976n.f342874j)) {
            d();
            m2.j(str, "init check first thumb exist", null);
        } else {
            String thumbPath = trackInfo.f305976n.f342874j;
            kotlin.jvm.internal.o.f(thumbPath, "thumbPath");
            if (thumbPath.length() > 0) {
                String thumbUrl = trackInfo.f305976n.f342872h;
                kotlin.jvm.internal.o.f(thumbUrl, "thumbUrl");
                if (thumbUrl.length() > 0) {
                    wu0.f fVar = new wu0.f();
                    fVar.f417285f = trackInfo.f305976n.f342874j;
                    fVar.f417281b = true;
                    fVar.f417280a = true;
                    vu0.a.b().d(trackInfo.f305976n.f342872h, fVar.a(), new b(this));
                }
            }
        }
        Object obj = new Object();
        ((t0) t0.f344539d).B(new f(this, hVar, obj));
        synchronized (obj) {
            try {
                obj.wait();
            } catch (Exception e16) {
                m2.n(this.f305969c, e16, "wait init thumb fetcher error", new Object[0]);
            }
        }
        m2.j(this.f305969c, "init thumb fetcher finished", null);
    }

    @Override // l65.k
    public void a(List times, di5.p callback) {
        boolean z16;
        kotlin.jvm.internal.o.g(times, "times");
        kotlin.jvm.internal.o.g(callback, "callback");
        ArrayList arrayList = new ArrayList();
        for (Object obj : times) {
            long jLongValue = ((Number) obj).longValue();
            m2.j(this.f305969c, "requestFrames: " + jLongValue, null);
            Bitmap bitmap = (Bitmap) f305966j.get(this.f305968b + '-' + jLongValue);
            if (bitmap != null) {
                callback.invoke(Long.valueOf(jLongValue), bitmap);
                z16 = false;
            } else {
                if (this.f305975i != null && jLongValue == 0) {
                    callback.invoke(Long.valueOf(jLongValue), this.f305975i);
                }
                z16 = true;
            }
            if (z16) {
                arrayList.add(obj);
            }
        }
        List listO = n0.O(arrayList);
        ArrayList arrayList2 = new ArrayList(d0.q(listO, 10));
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            arrayList2.add(new g(((Number) it.next()).longValue(), callback, null, 4, null));
        }
        if (arrayList2.isEmpty()) {
            m2.j(this.f305969c, "requestFrames: no new request", null);
            return;
        }
        synchronized (this.f305971e) {
            this.f305971e.addAll(arrayList2);
        }
        c();
    }

    @Override // l65.k
    public void b(long j16) {
        synchronized (this.f305971e) {
            h0.A(this.f305971e, new h(j16));
        }
    }

    public final void c() {
        v vVar;
        synchronized (this.f305971e) {
            if (this.f305972f) {
                return;
            }
            if (!this.f305971e.isEmpty()) {
                Object obj = this.f305971e.get(0);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                long j16 = ((g) obj).f305958a;
                this.f305970d.f306001p = j16;
                if (this.f305974h && (vVar = this.f305973g) != null) {
                    y64.b.g(vVar, (int) j16, true, null, 4, null);
                }
                this.f305972f = true;
            } else {
                m2.j(this.f305969c, "finished request all frames", null);
                destroy();
            }
        }
    }

    public final void d() {
        Bitmap bitmapC = com.tencent.mm.graphics.e.c(this.f305967a.f305976n.f342874j);
        if (bitmapC != null) {
            this.f305975i = Bitmap.createScaledBitmap(bitmapC, (int) (120 * (bitmapC.getWidth() / bitmapC.getHeight())), 120, true);
            bitmapC.recycle();
        }
    }

    @Override // l65.k
    public void destroy() {
        m2.j(this.f305969c, "destroy", null);
        v vVar = this.f305973g;
        y64.h hVar = vVar != null ? vVar.f432463f : null;
        if (hVar != null) {
            hVar.f432432m = null;
        }
        if (vVar != null) {
            vVar.P();
            vVar.recycle();
        }
        this.f305973g = null;
        t tVar = this.f305970d;
        tVar.getClass();
        tVar.b(new q(tVar));
    }

    @Override // l65.k
    public void setSize(int i16, int i17) {
        t tVar = this.f305970d;
        if (tVar.f305986a != i16 || tVar.f305987b != i17) {
            tVar.f305999n = true;
        }
        tVar.f305986a = i16;
        tVar.f305987b = i17;
    }
}
