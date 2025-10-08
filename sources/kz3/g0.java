package kz3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.rw;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class g0 extends g {

    /* renamed from: f */
    public final di5.a f294712f;

    /* renamed from: g */
    public final oh5.g f294713g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(Context context, di5.a aVar) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f294712f = aVar;
        this.f294713g = oh5.h.a(new f0(this, context));
    }

    @Override // kz3.g
    public void a(View view) {
        SnsMethodCalculate.markStartTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveFinderMediaClick");
        nz3.p pVarC = c();
        if (pVarC == null) {
            SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveFinderMediaClick");
            return;
        }
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveFinderMediaClick");
            return;
        }
        m2.j("MicroMsg.Improve.FinderMedia", "perform click", null);
        view.setTag(pVarC.m1());
        di5.a aVar = this.f294712f;
        if (aVar != null) {
            aVar.invoke();
        }
        rw.e(view, pVarC.c1());
        lq1.x xVar = (lq1.x) bv4.n0.c(lq1.x.class);
        String strF1 = pVarC.f1();
        gr1.f fVar = (gr1.f) xVar;
        fVar.fa(12076, "ClickFeedCount", 1);
        fVar.ga(12076, "ClickFeedId", strF1);
        fVar.ga(12076, "ClickFinderFeedCnt", strF1);
        fVar.ma(12076, "FinderFeedTime");
        oz3.b0 b0Var = oz3.b0.f323496a;
        b0Var.b(pVarC.f1());
        b0Var.c(pVarC.f1(), 1);
        SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveFinderMediaClick");
    }

    @Override // kz3.g
    public View.OnCreateContextMenuListener d() {
        SnsMethodCalculate.markStartTimeMs("getMenuListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveFinderMediaClick");
        SnsMethodCalculate.markStartTimeMs("getFinderMediaMenuListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveFinderMediaClick");
        com.tencent.mm.plugin.sns.ui.listener.h1 h1Var = (com.tencent.mm.plugin.sns.ui.listener.h1) ((oh5.n) this.f294713g).getValue();
        SnsMethodCalculate.markEndTimeMs("getFinderMediaMenuListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveFinderMediaClick");
        SnsMethodCalculate.markEndTimeMs("getMenuListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveFinderMediaClick");
        return h1Var;
    }
}
