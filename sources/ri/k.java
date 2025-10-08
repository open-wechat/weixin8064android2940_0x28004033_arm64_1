package ri;

import android.view.FrameMetrics;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f346053d;

    /* renamed from: e */
    public final /* synthetic */ FrameMetrics f346054e;

    /* renamed from: f */
    public final /* synthetic */ float f346055f;

    /* renamed from: g */
    public final /* synthetic */ float f346056g;

    /* renamed from: h */
    public final /* synthetic */ l f346057h;

    public k(l lVar, String str, FrameMetrics frameMetrics, float f16, float f17) {
        this.f346057h = lVar;
        this.f346053d = str;
        this.f346054e = frameMetrics;
        this.f346055f = f16;
        this.f346056g = f17;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f346057h) {
            j jVar = (j) this.f346057h.f346059b.get(this.f346053d);
            if (jVar != null) {
                jVar.a(this.f346053d, this.f346054e, this.f346055f, this.f346056g);
            }
            Iterator it = this.f346057h.f346060c.values().iterator();
            while (it.hasNext()) {
                ((j) it.next()).a(this.f346053d, this.f346054e, this.f346055f, this.f346056g);
            }
        }
    }
}
