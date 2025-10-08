package au3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import oh5.f0;

/* loaded from: classes4.dex */
public class e implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f9318d;

    public e(n nVar) {
        this.f9318d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler$2");
        n nVar = this.f9318d;
        String str = n.a(nVar).f152833h;
        String str2 = n.a(nVar).f152835i;
        String str3 = n.a(nVar).f152837j + "";
        SnsInfo snsInfoB = n.b(nVar);
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
        com.tencent.mm.plugin.sns.ui.listener.i.z(str, str2, str3, snsInfoB, nVar.f9334b);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler$2");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler$2");
        return f0Var;
    }
}
