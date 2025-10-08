package kz3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.rw;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class d0 extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // kz3.g
    public void a(View view) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveFinderLiveClick");
        nz3.p pVarC = c();
        if (pVarC == null) {
            SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveFinderLiveClick");
            return;
        }
        View viewH = h();
        if (viewH == null) {
            SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveFinderLiveClick");
            return;
        }
        g.g();
        vc5.g.c("MicroMsg.Improve.Click", "ImproveFinderLiveClick");
        viewH.setTag(pVarC.m1());
        rw.A(viewH);
        lq1.x xVar = (lq1.x) bv4.n0.c(lq1.x.class);
        String strF1 = pVarC.f1();
        gr1.f fVar = (gr1.f) xVar;
        fVar.fa(12076, "ClickFeedCount", 1);
        fVar.ga(12076, "ClickFeedId", strF1);
        oz3.b0 b0Var = oz3.b0.f323496a;
        b0Var.b(pVarC.f1());
        b0Var.c(pVarC.f1(), 1);
        SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveFinderLiveClick");
    }
}
