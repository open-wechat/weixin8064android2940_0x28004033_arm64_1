package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class d1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e1 f306666d;

    public d1(e1 e1Var) {
        this.f306666d = e1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr$2$1");
        e1 e1Var = this.f306666d;
        i1 i1Var = e1Var.f306671d;
        SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        i1Var.f306701h = false;
        SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        e1Var.f306671d.p();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr$2$1");
    }
}
