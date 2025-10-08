package com.tencent.mm.plugin.appbrand.weishi;

import c71.b2;
import com.tencent.mm.ipcinvoker.extension.l;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes6.dex */
public abstract class c {
    public static boolean a(AppBrandRuntime appBrandRuntime) {
        if (appBrandRuntime != null) {
            b2.a(appBrandRuntime.f70470m);
        }
        return false;
    }

    public static void b() {
        if (a3.q()) {
            new AppBrandWeishiUIReadyEvent().e();
        } else {
            l.a(z9.f182649a, new IPCString("wxfe02ecfe70800f46"), b.class, new a());
        }
    }
}
