package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class px implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f160303a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f160304b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f160305c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i2 f160306d;

    public px(com.tencent.mm.ui.widget.dialog.r3 r3Var, boolean z16, Context context, i2 i2Var) {
        this.f160303a = r3Var;
        this.f160304b = z16;
        this.f160305c = context;
        this.f160306d = i2Var;
    }

    @Override // i40.f0
    public void fail() {
        SnsMethodCalculate.markStartTimeMs("fail", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$30");
        boolean z16 = this.f160304b;
        Context context = this.f160305c;
        if (z16) {
            View view = new View(context);
            view.setTag(this.f160306d);
            rw.D.onClick(view);
        } else {
            tw4.u7.makeText(context, R.string.ggb, 0).show();
        }
        this.f160303a.cancel();
        SnsMethodCalculate.markEndTimeMs("fail", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$30");
    }

    @Override // i40.f0
    public void success() {
        SnsMethodCalculate.markStartTimeMs(oa.b.SUCCESS, "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$30");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1293L, 33L, 1L);
        this.f160303a.cancel();
        SnsMethodCalculate.markEndTimeMs(oa.b.SUCCESS, "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$30");
    }
}
