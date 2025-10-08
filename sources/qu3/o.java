package qu3;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.storage.w6;
import wq4.q84;

/* loaded from: classes4.dex */
public final class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q84 f340349d;

    /* renamed from: e */
    public final /* synthetic */ String f340350e;

    /* renamed from: f */
    public final /* synthetic */ String f340351f;

    /* renamed from: g */
    public final /* synthetic */ di5.p f340352g;

    /* renamed from: h */
    public final /* synthetic */ String f340353h;

    public o(q84 q84Var, String str, String str2, di5.p pVar, String str3) {
        this.f340349d = q84Var;
        this.f340350e = str;
        this.f340351f = str2;
        this.f340352g = pVar;
        this.f340353h = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper$downloadVideoForAdResource$3");
        l4.Zb().c(new n(this.f340352g, this.f340353h));
        com.tencent.mm.plugin.sns.model.m0 m0VarZb = l4.Zb();
        q84 q84Var = this.f340349d;
        w6 w6VarD = w6.d();
        w6VarD.f183871b = (int) (System.currentTimeMillis() / 1000);
        m0VarZb.g(q84Var, 4, null, w6VarD, this.f340350e, this.f340351f);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdDownloadResourceHelper$downloadVideoForAdResource$3");
    }
}
