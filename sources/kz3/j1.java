package kz3;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.WechatWorkSnsStruct;
import com.tencent.mm.plugin.sns.model.q2;
import com.tencent.mm.plugin.sns.ui.m7;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class j1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f294727d;

    public j1(l1 l1Var) {
        this.f294727d = l1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveWeTagClick$openimTagUnlikeClickListener$2$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/item/click/ImproveWeTagClick$openimTagUnlikeClickListener$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsMethodCalculate.markStartTimeMs("access$getOpenIMUnlikeHelper", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveWeTagClick");
        l1 l1Var = this.f294727d;
        m7 m7VarN = l1Var.n();
        SnsMethodCalculate.markEndTimeMs("access$getOpenIMUnlikeHelper", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveWeTagClick");
        m7VarN.c();
        if (view.getTag() != null && (view.getTag() instanceof pw3.m)) {
            nz3.p pVarC = l1Var.c();
            if (pVarC == null) {
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/item/click/ImproveWeTagClick$openimTagUnlikeClickListener$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveWeTagClick$openimTagUnlikeClickListener$2$1");
                return;
            }
            com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
            String userName = pVarC.getUserName();
            l0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("reportWechatWorkUnlike", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            WechatWorkSnsStruct wechatWorkSnsStruct = new WechatWorkSnsStruct();
            wechatWorkSnsStruct.f60075f = wechatWorkSnsStruct.b("OpenimUsername", userName, true);
            wechatWorkSnsStruct.f60073d = 1L;
            wechatWorkSnsStruct.f60074e = 1L;
            wechatWorkSnsStruct.k();
            SnsMethodCalculate.markEndTimeMs("reportWechatWorkUnlike", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            rg0.j1.n().f345592b.g(new q2(pVarC.G0(), 9));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/item/click/ImproveWeTagClick$openimTagUnlikeClickListener$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveWeTagClick$openimTagUnlikeClickListener$2$1");
    }
}
