package com.tencent.mm.plugin.appbrand.utils;

import android.app.Activity;
import android.view.Window;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.util.Iterator;
import java.util.concurrent.ConcurrentSkipListSet;

/* loaded from: classes6.dex */
public final class n4 {

    /* renamed from: a, reason: collision with root package name */
    public final AppBrandRuntime f85266a;

    /* renamed from: b, reason: collision with root package name */
    public final String f85267b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f85268c;

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentSkipListSet f85269d;

    public n4(AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f85266a = runtime;
        String str = "MicroMsg.AppBrand.SafeScreenShotRecordSwitcher#" + hashCode();
        this.f85267b = str;
        this.f85269d = new ConcurrentSkipListSet(m4.f85262d);
        String str2 = runtime.f70470m;
        com.tencent.mm.sdk.platformtools.m2.j(str, "<init>, appId: " + str2, null);
        runtime.E.f73846a.add(new k4(this));
        com.tencent.mm.plugin.appbrand.x0.a(str2, new l4(this));
    }

    public final boolean a() {
        Activity activityU = this.f85266a.U();
        Window window = activityU != null ? activityU.getWindow() : null;
        com.tencent.mm.sdk.platformtools.m2.j(this.f85267b, "disableSafeScreenShotRecordInner, window: " + window, null);
        if (window == null) {
            return false;
        }
        window.clearFlags(8192);
        return true;
    }

    public final boolean b() {
        Activity activityU = this.f85266a.U();
        Window window = activityU != null ? activityU.getWindow() : null;
        com.tencent.mm.sdk.platformtools.m2.j(this.f85267b, "enableSafeScreenShotRecordInner, window: " + window, null);
        if (window == null) {
            return false;
        }
        window.addFlags(8192);
        return true;
    }

    public final void c(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f85267b, "runtimeSwitch.set " + this.f85268c + " -> " + z16, null);
        this.f85268c = z16;
        Iterator it = this.f85269d.iterator();
        while (it.hasNext()) {
            ((di5.l) it.next()).invoke(Boolean.valueOf(this.f85268c));
        }
    }
}
