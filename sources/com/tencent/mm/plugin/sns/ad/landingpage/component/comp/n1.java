package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import tw4.u7;

/* loaded from: classes4.dex */
public class n1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f153173d;

    public n1(p1 p1Var, Context context) {
        this.f153173d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$HBStatusReqCallback$1");
        Context context = this.f153173d;
        u7.n(context, context.getString(R.string.j7c));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$HBStatusReqCallback$1");
    }
}
