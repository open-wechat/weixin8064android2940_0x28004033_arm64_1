package com.tencent.mm.plugin.appbrand;

import android.text.TextUtils;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class l2 implements com.tencent.mm.ipcinvoker.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f79348a;

    public l2(AppBrandRuntime appBrandRuntime) {
        this.f79348a = appBrandRuntime;
    }

    @Override // com.tencent.mm.ipcinvoker.u0
    public void P() {
        if (this.f79348a.B.getAndSet(false)) {
            AppBrandRuntime appBrandRuntime = this.f79348a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "onServiceReconnected: %s", appBrandRuntime.f70470m);
            if (!appBrandRuntime.o0()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntime", "Main Process Restarted, start prepare again", null);
                appBrandRuntime.g1(new h2(appBrandRuntime));
                return;
            }
            appBrandRuntime.T0();
            String str = appBrandRuntime.f70470m;
            Iterator it = x0.f86860a;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Iterator itC = x0.c(str);
            while (itC.hasNext()) {
                ((v0) itC.next()).f();
            }
        }
    }
}
