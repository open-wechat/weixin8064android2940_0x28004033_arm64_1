package kz3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.i2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.rw;
import com.tencent.mm.protocal.protobuf.TimeLineObject;

/* loaded from: classes4.dex */
public final class v0 extends u0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // kz3.u0
    public i2 n() {
        SnsMethodCalculate.markStartTimeMs("buildTag", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveMusicTingCategoryClick");
        nz3.p pVarC = c();
        TimeLineObject timeLineObjectM1 = pVarC != null ? pVarC.m1() : null;
        nz3.p pVarC2 = c();
        i2 i2Var = new i2(timeLineObjectM1, pVarC2 != null ? pVarC2.c1() : "");
        SnsMethodCalculate.markEndTimeMs("buildTag", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveMusicTingCategoryClick");
        return i2Var;
    }

    @Override // kz3.u0
    public void o(View view) {
        SnsMethodCalculate.markStartTimeMs("onMusicItemClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveMusicTingCategoryClick");
        nz3.p pVarC = c();
        if (pVarC == null) {
            SnsMethodCalculate.markEndTimeMs("onMusicItemClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveMusicTingCategoryClick");
            return;
        }
        oz3.b0 b0Var = oz3.b0.f323496a;
        b0Var.b(pVarC.f1());
        b0Var.c(pVarC.f1(), 1);
        rw.g(view);
        SnsMethodCalculate.markEndTimeMs("onMusicItemClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveMusicTingCategoryClick");
    }
}
