package qu3;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.storage.w6;
import wq4.q84;

/* loaded from: classes4.dex */
public final class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p f340337d;

    /* renamed from: e */
    public final /* synthetic */ q84 f340338e;

    /* renamed from: f */
    public final /* synthetic */ String f340339f;

    /* renamed from: g */
    public final /* synthetic */ String f340340g;

    public m(p pVar, q84 q84Var, String str, String str2) {
        this.f340337d = pVar;
        this.f340338e = q84Var;
        this.f340339f = str;
        this.f340340g = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper$downloadVideoForAdResource$2");
        l4.Zb().c(this.f340337d);
        com.tencent.mm.plugin.sns.model.m0 m0VarZb = l4.Zb();
        q84 q84Var = this.f340338e;
        w6 w6VarD = w6.d();
        w6VarD.f183871b = (int) (System.currentTimeMillis() / 1000);
        m0VarZb.g(q84Var, 4, null, w6VarD, this.f340339f, this.f340340g);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper$downloadVideoForAdResource$2");
    }
}
