package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ja implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f155555d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f155556e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f155557f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f155558g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.t4 f155559h;

    public ja(Context context, String str, String str2, int i16, com.tencent.mm.pluginsdk.model.app.t4 t4Var) {
        this.f155555d = context;
        this.f155556e = str;
        this.f155557f = str2;
        this.f155558g = i16;
        this.f155559h = t4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil$3");
        Intent launchIntentForPackage = this.f155555d.getPackageManager().getLaunchIntentForPackage(this.f155556e);
        com.tencent.mm.sdk.platformtools.m2.j("LandingPageUtil", "openApp, default, launchAppByWeChat, intent=" + launchIntentForPackage + ", appName=" + this.f155557f + ", showType=" + this.f155558g, null);
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ka(this.f155555d, launchIntentForPackage, this.f155557f, this.f155558g, new ia(this), null);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil$3");
    }
}
