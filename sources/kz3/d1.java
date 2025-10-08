package kz3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import pq3.c5;
import pq3.j4;
import pq3.k4;
import pq3.x4;

/* loaded from: classes3.dex */
public final class d1 extends g {

    /* renamed from: f, reason: collision with root package name */
    public final c5 f294692f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f294692f = new c5();
    }

    @Override // kz3.g
    public void a(View view) {
        SnsMethodCalculate.markStartTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveStarClick");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveStarClick");
            return;
        }
        nz3.p pVarC = c();
        if (pVarC == null) {
            SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveStarClick");
            return;
        }
        SnsInfo snsInfo = pVarC.g1();
        Context context = b();
        c5 c5Var = this.f294692f;
        c5Var.getClass();
        SnsMethodCalculate.markStartTimeMs("cancelStar", "com.tencent.mm.plugin.sns.TimelineStarHelper");
        kotlin.jvm.internal.o.g(snsInfo, "snsInfo");
        kotlin.jvm.internal.o.g(context, "context");
        x4 x4Var = new x4(c5Var, snsInfo, view, context);
        SnsMethodCalculate.markStartTimeMs("showCancelStarAlbert", "com.tencent.mm.plugin.sns.SnsStarUIHelper");
        tw4.e1.B(context, is4.a.r(context, R.string.jew), "", is4.a.r(context, R.string.jev), is4.a.r(context, R.string.jex), false, new j4(x4Var), k4.f329994d);
        SnsMethodCalculate.markEndTimeMs("showCancelStarAlbert", "com.tencent.mm.plugin.sns.SnsStarUIHelper");
        SnsMethodCalculate.markEndTimeMs("cancelStar", "com.tencent.mm.plugin.sns.TimelineStarHelper");
        SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveStarClick");
    }
}
