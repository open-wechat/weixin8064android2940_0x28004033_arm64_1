package c14;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.sns.model.d6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.m0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import cw3.i0;
import java.util.concurrent.ConcurrentHashMap;
import rg0.j1;

/* loaded from: classes4.dex */
public class c extends y55.f implements u0 {

    /* renamed from: q */
    public String f19040q;

    /* renamed from: r */
    public String f19041r;

    /* renamed from: s */
    public boolean f19042s;

    /* renamed from: t */
    public boolean f19043t;

    /* renamed from: u */
    public int f19044u;

    /* renamed from: v */
    public volatile d6 f19045v;

    /* renamed from: w */
    public volatile hy3.b f19046w;

    /* renamed from: x */
    public i0 f19047x;

    @Override // y55.f
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractor");
        super.d();
        a aVar = new a(this);
        b();
        ((ConcurrentHashMap) this.f430110f).put(i.class, aVar);
        b bVar = new b(this);
        b();
        ((ConcurrentHashMap) this.f430110f).put(h.class, bVar);
        m2.j("MicroMsg.SnsTimelineInteractor", "SnsTimelineInteractor onCreate %s", this);
        m0 m0VarZb = l4.Zb();
        m0VarZb.getClass();
        SnsMethodCalculate.markStartTimeMs("cleanHasDownloadList", "com.tencent.mm.plugin.sns.model.DownloadManager");
        synchronized (m0VarZb.f154686g) {
            try {
                m0VarZb.f154685f.clear();
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("cleanHasDownloadList", "com.tencent.mm.plugin.sns.model.DownloadManager");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("cleanHasDownloadList", "com.tencent.mm.plugin.sns.model.DownloadManager");
        l4.Zb().getClass();
        SnsMethodCalculate.markStartTimeMs("checkAdDonwload", "com.tencent.mm.plugin.sns.model.DownloadManager");
        SnsMethodCalculate.markEndTimeMs("checkAdDonwload", "com.tencent.mm.plugin.sns.model.DownloadManager");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractor");
    }

    @Override // y55.f
    public void e() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractor");
        m2.j("MicroMsg.SnsTimelineInteractor", "SnsTimelineInteractor onDestroy %s", this);
        j1.i();
        if (j1.b().m() && this.f19045v != null && this.f19047x != null) {
            this.f19045v.c(this.f19047x, 1);
        }
        super.e();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractor");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractor");
        m2.j("MicroMsg.SnsTimelineInteractor", "SnsTimelineInteractor onSceneEnd  errType %d %d %s %s", Integer.valueOf(i16), Integer.valueOf(i17), str, n1Var.toString());
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractor");
    }
}
