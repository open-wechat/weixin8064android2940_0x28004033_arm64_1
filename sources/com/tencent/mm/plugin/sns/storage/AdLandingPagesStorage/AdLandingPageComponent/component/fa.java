package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class fa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f155454d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f155455e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f155456f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f155457g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.t4 f155458h;

    public fa(Context context, Intent intent, String str, int i16, com.tencent.mm.pluginsdk.model.app.t4 t4Var) {
        this.f155454d = context;
        this.f155455e = intent;
        this.f155456f = str;
        this.f155457g = i16;
        this.f155458h = t4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil$1");
        Context context = this.f155454d;
        Intent intent = this.f155455e;
        if (com.tencent.mm.sdk.platformtools.x8.I0(context, intent, true, false)) {
            com.tencent.mm.sdk.platformtools.m2.j("LandingPageUtil", "openApp, launchAppByWeChat, targetIntent=" + intent + ", appName=" + this.f155456f + ", showType=" + this.f155457g, null);
            ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ka(this.f155454d, this.f155455e, this.f155456f, this.f155457g, new ea(this), null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("LandingPageUtil", "openApp, isIntentAvailable==false, intent=" + intent, null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil$1");
    }
}
