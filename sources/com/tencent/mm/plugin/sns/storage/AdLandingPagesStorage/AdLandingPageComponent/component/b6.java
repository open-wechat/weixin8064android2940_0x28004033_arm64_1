package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public class b6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f155345d;

    /* renamed from: e */
    public final /* synthetic */ Intent f155346e;

    /* renamed from: f */
    public final /* synthetic */ String f155347f;

    public b6(c6 c6Var, Context context, Intent intent, String str) {
        this.f155345d = context;
        this.f155346e = intent;
        this.f155347f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageOpenAppBtnComp$1");
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        com.tencent.mm.pluginsdk.model.app.w.u(this.f155345d, this.f155346e, this.f155347f, null, null);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageOpenAppBtnComp$1");
    }
}
