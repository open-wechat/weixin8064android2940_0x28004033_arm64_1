package com.tencent.mm.plugin.appbrand.launching.precondition;

import android.os.SystemClock;
import com.tencent.mm.plugin.appbrand.launching.AppBrandLaunchProxyUI;
import com.tencent.mm.plugin.appbrand.launching.b1;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.launching.w0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LaunchParcel f80085d;

    /* renamed from: e */
    public final /* synthetic */ String f80086e;

    /* renamed from: f */
    public final /* synthetic */ a f80087f;

    public e(a aVar, LaunchParcel launchParcel, String str) {
        this.f80087f = aVar;
        this.f80085d = launchParcel;
        this.f80086e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        final LaunchParcel launchParcel = this.f80085d;
        new w0(launchParcel, this.f80086e, false, new f(this, jElapsedRealtime), new b1() { // from class: com.tencent.mm.plugin.appbrand.launching.precondition.e$$a
            @Override // com.tencent.mm.plugin.appbrand.launching.b1
            public final void a() {
                final e eVar = this.f80088a;
                eVar.getClass();
                LaunchParcel launchParcel2 = launchParcel;
                String str = launchParcel2.f80015d;
                String str2 = launchParcel2.f80016e;
                a aVar = eVar.f80087f;
                m2.j("MicroMsg.AppBrand.Precondition.AbstractLaunchPreconditionProcess", "AppBrandPreLaunchProcessWC showPrompt, username[%s] appId[%s] currentInUiEnv[%b]", str, str2, Boolean.valueOf(aVar.c()));
                aVar.j(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.launching.precondition.e$$b
                    @Override // java.lang.Runnable
                    public final void run() {
                        a aVar2 = eVar.f80087f;
                        if (aVar2.getBaseContext() instanceof AppBrandLaunchProxyUI) {
                            ((AppBrandLaunchProxyUI) aVar2.getBaseContext()).U6();
                        }
                    }
                }, true);
            }
        }).run();
    }
}
