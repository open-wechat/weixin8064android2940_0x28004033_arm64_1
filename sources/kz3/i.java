package kz3;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.service.p3;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import pp2.f5;
import pp2.l8;
import wq4.i24;
import wq4.kw5;

/* loaded from: classes4.dex */
public final class i extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // kz3.g
    public void a(View view) {
        SnsMethodCalculate.markStartTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAddressClick");
        nz3.p pVarC = c();
        if (pVarC == null) {
            SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAddressClick");
            return;
        }
        SnsInfo snsInfoG1 = pVarC.g1();
        TimeLineObject timeLine = snsInfoG1.getTimeLine();
        kotlin.jvm.internal.o.f(timeLine, "getTimeLine(...)");
        i24 i24Var = timeLine.Location;
        tv0.w.d(724);
        pw3.x0.V(snsInfoG1);
        snsInfoG1.isAd();
        snsInfoG1.getUxinfo();
        String str = i24Var.f401275i;
        Intent intent = new Intent();
        kw5 kw5Var = new kw5();
        kw5Var.set(0, Float.valueOf(i24Var.f401270d));
        kw5Var.set(1, Float.valueOf(i24Var.f401271e));
        kw5Var.set(2, i24Var.f401272f);
        kw5Var.set(3, i24Var.f401273g);
        kw5Var.set(4, i24Var.f401274h);
        kw5Var.set(5, i24Var.f401275i);
        kw5Var.set(6, Integer.valueOf(i24Var.f401276m));
        kw5Var.set(7, i24Var.f401277n);
        kw5Var.set(8, Integer.valueOf(i24Var.f401278o));
        kw5Var.set(9, Integer.valueOf(i24Var.f401279p));
        kw5Var.set(10, Integer.valueOf(i24Var.f401280q));
        kw5Var.set(15, i24Var.f401285v);
        ((f5) bv4.n0.c(f5.class)).getClass();
        p3.f118731a.b(b(), kw5Var, l8.f329501e, 7, timeLine.Id, new h(kw5Var, intent, this, timeLine));
        SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAddressClick");
    }
}
