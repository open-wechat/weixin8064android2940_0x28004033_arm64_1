package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ha implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f155506d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f155507e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f155508f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f155509g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.t4 f155510h;

    public ha(Context context, Intent intent, String str, int i16, com.tencent.mm.pluginsdk.model.app.t4 t4Var) {
        this.f155506d = context;
        this.f155507e = intent;
        this.f155508f = str;
        this.f155509g = i16;
        this.f155510h = t4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil$2");
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ka(this.f155506d, this.f155507e, this.f155508f, this.f155509g, new ga(this), null);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil$2");
    }
}
