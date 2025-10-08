package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f156065d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f156066e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v0 f156067f;

    public x0(v0 v0Var, boolean z16, String str) {
        this.f156067f = v0Var;
        this.f156065d = z16;
        this.f156066e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$11");
        try {
            HashMap map = new HashMap();
            boolean z16 = this.f156065d;
            map.put("ret", Integer.valueOf(z16 ? 1 : 2));
            v0.S(this.f156067f, this.f156066e, z16 ? "ok" : "fail", map);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingNewH5Comp", "callbackQRResultToJS exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$11");
    }
}
