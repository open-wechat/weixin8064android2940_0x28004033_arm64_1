package com.tencent.mm.plugin.appbrand;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import java.util.Iterator;

/* loaded from: classes8.dex */
public abstract class y extends com.tencent.mm.plugin.appbrand.jsapi.d0 {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.m, com.tencent.mm.plugin.appbrand.jsapi.l
    public final uc.b B(Class cls) {
        uc.b bVar;
        if (ICommLibReader.class == cls) {
            return super.B(cls);
        }
        AppBrandRuntime runtime = getRuntime();
        return (runtime == null || (bVar = (uc.b) runtime.i1(cls)) == null) ? super.B(cls) : bVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.m
    public com.tencent.mm.plugin.appbrand.jsapi.f0 T(Class cls) {
        AppBrandRuntime runtime = getRuntime();
        if (runtime != null) {
            return runtime.T(cls, false);
        }
        return null;
    }

    public final void c0(ICommLibReader iCommLibReader) {
        iCommLibReader.getClass();
        wg0.e eVar = this.f76751o;
        eVar.getClass();
        eVar.a(ICommLibReader.class, new wg0.f(iCommLibReader));
    }

    public com.tencent.mm.plugin.appbrand.appcache.y3 d0() {
        AppBrandRuntime runtime = getRuntime();
        if (runtime == null) {
            return null;
        }
        return com.tencent.mm.plugin.appbrand.appcache.u9.o(runtime, false);
    }

    public abstract nb1.g e0();

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public String getAppId() {
        if (getRuntime() == null) {
            return null;
        }
        return getRuntime().f70470m;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public r11.b getAppState() {
        return !isRunning() ? r11.b.DESTROYED : getRuntime().M.b();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    /* renamed from: getContext */
    public final Context getF139119d() {
        if (getRuntime() == null) {
            return com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        Activity activityU = getRuntime().U();
        if (activityU != null) {
            return activityU;
        }
        Context context = getRuntime().f70463d;
        return context != null ? context : com.tencent.mm.sdk.platformtools.a3.f181960a;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public wd1.g2 getDialogContainer() {
        if (isRunning()) {
            return getRuntime().W();
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandComponentImpl", "getDialogContainer return dummy impl", null);
        return wd1.g2.f390657g1;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public com.tencent.mm.plugin.appbrand.appstorage.t1 getFileSystem() {
        if (isRunning()) {
            return getRuntime().Z();
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandComponentImpl", "getFileSystem return dummy impl", null);
        return (com.tencent.mm.plugin.appbrand.appstorage.t1) this.f76748i.b();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public androidx.lifecycle.y getLifecycleOwner() {
        AppBrandRuntime runtime = getRuntime();
        if (runtime == null) {
            return null;
        }
        return runtime.N;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public com.tencent.mm.plugin.appbrand.jsapi.g0 m(Class cls) {
        com.tencent.mm.plugin.appbrand.jsapi.g0 g0VarY;
        if (isRunning() && (g0VarY = getRuntime().Y(cls)) != null) {
            return g0VarY;
        }
        com.tencent.mm.plugin.appbrand.jsapi.g0 g0Var = null;
        if (cls != null) {
            synchronized (this.f76750n) {
                Iterator it = this.f76750n.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    com.tencent.mm.plugin.appbrand.jsapi.g0 g0Var2 = (com.tencent.mm.plugin.appbrand.jsapi.g0) it.next();
                    if (cls.isInstance(g0Var2)) {
                        g0Var = g0Var2;
                        break;
                    }
                }
            }
        }
        return g0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean o(com.tencent.mm.plugin.appbrand.jsapi.g0 g0Var) {
        if (isRunning() && getRuntime().l(g0Var)) {
            return true;
        }
        if (g0Var == null) {
            return false;
        }
        synchronized (this.f76750n) {
            this.f76750n.add(g0Var);
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.c0
    public final ICommLibReader z() {
        return (ICommLibReader) B(ICommLibReader.class);
    }
}
