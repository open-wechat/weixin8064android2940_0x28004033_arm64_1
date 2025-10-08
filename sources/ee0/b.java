package ee0;

import ce0.g;
import com.tencent.mm.graphics.ui.WxBaseImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashMap;

/* loaded from: classes13.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxBaseImageView f220583d;

    public b(WxBaseImageView wxBaseImageView) {
        this.f220583d = wxBaseImageView;
    }

    @Override // java.lang.Runnable
    public void run() {
        ce0.c cVar;
        ce0.b bVar;
        synchronized (this) {
            m2.j("MicroMsg.WxBaseImageView", "reportPerformanceInfo threadId: %d", Long.valueOf(Thread.currentThread().getId()));
            g gVar = g.INSTANCE;
            synchronized (gVar.f23168h) {
                HashMap map = gVar.f23165e;
                if (map == null || (bVar = (ce0.b) map.get(2)) == null || !(bVar instanceof ce0.c)) {
                    cVar = null;
                } else {
                    ((ce0.c) bVar).a();
                    cVar = (ce0.c) bVar;
                }
            }
            de0.b.INSTANCE.b(null, cVar);
            WxBaseImageView wxBaseImageView = this.f220583d;
            wxBaseImageView.f64233w = true;
            wxBaseImageView.getClass();
            try {
                q3 q3Var = wxBaseImageView.f64235y;
                if (q3Var != null) {
                    q3Var.quit();
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.WxBaseImageView", e16, "quitReportThread exception", new Object[0]);
            }
        }
    }
}
