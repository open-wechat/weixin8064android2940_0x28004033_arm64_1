package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class rx implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f160529a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f160530b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i2 f160531c;

    public rx(Context context, boolean z16, i2 i2Var) {
        this.f160529a = context;
        this.f160530b = z16;
        this.f160531c = i2Var;
    }

    @Override // i40.f0
    public void fail() {
        SnsMethodCalculate.markStartTimeMs("fail", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$32");
        boolean z16 = this.f160530b;
        Context context = this.f160529a;
        if (z16) {
            View view = new View(context);
            view.setTag(this.f160531c);
            rw.D.onClick(view);
        } else {
            tw4.u7.makeText(context, R.string.ggb, 0).show();
        }
        SnsMethodCalculate.markEndTimeMs("fail", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$32");
    }

    @Override // i40.f0
    public void success() {
        SnsMethodCalculate.markStartTimeMs(oa.b.SUCCESS, "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$32");
        tw4.u7.makeText(this.f160529a, R.string.ggd, 0).show();
        SnsMethodCalculate.markEndTimeMs(oa.b.SUCCESS, "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent$32");
    }
}
