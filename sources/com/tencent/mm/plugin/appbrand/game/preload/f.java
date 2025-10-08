package com.tencent.mm.plugin.appbrand.game.preload;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.appbrand.jsapi.c0;
import com.tencent.mm.plugin.appbrand.jsapi.f0;
import com.tencent.mm.plugin.appbrand.jsapi.g0;
import com.tencent.mm.plugin.appbrand.jsapi.k;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.plugin.appbrand.jsruntime.t;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.Iterator;
import java.util.LinkedHashSet;
import wd1.g2;

/* loaded from: classes6.dex */
public final class f implements c0 {

    /* renamed from: d */
    public final AppBrandRuntime f73762d;

    /* renamed from: e */
    public final LinkedHashSet f73763e = new LinkedHashSet();

    public f(AppBrandRuntime appBrandRuntime) {
        this.f73762d = appBrandRuntime;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public uc.b B(Class cls) {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void a(int i16, String str) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public f0 b(Class cls) {
        f0 f0Var;
        Iterator it = this.f73763e.iterator();
        while (true) {
            if (!it.hasNext()) {
                f0Var = null;
                break;
            }
            f0Var = (f0) it.next();
            if (cls.isInstance(f0Var)) {
                break;
            }
        }
        if (f0Var == null) {
            try {
                f0Var = (f0) cls.newInstance();
            } catch (Exception unused) {
                m2.e("MicroMsg.WAGamePreloadComponent", "Make sure %s has default constructor", cls.getName());
            }
        }
        nh5.a.g(null, f0Var != null);
        return f0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean c(String str, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void d(String str, String str2, int[] iArr) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void e(String str, String str2, int i16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void g(String str, String str2) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public String getAppId() {
        return this.f73762d.f70470m;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public r11.b getAppState() {
        AppBrandRuntime appBrandRuntime = this.f73762d;
        return appBrandRuntime == null ? r11.b.DESTROYED : appBrandRuntime.M.b();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public int getComponentId() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    /* renamed from: getContext */
    public Context getF139119d() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public g2 getDialogContainer() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public t1 getFileSystem() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public k getInterceptor() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    /* renamed from: getJsRuntime */
    public t getF139120e() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.c0
    public AppBrandRuntime getRuntime() {
        return this.f73762d;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean isRunning() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void j(m5 m5Var, int[] iArr) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void k(Runnable runnable, long j16) {
        if (runnable == null) {
            return;
        }
        if (j16 < 0) {
            j16 = 0;
        }
        x3.i(runnable, j16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public g0 m(Class cls) {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean o(g0 g0Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void p(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        x3.h(runnable);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void w(m5 m5Var) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.c0
    public ICommLibReader z() {
        return null;
    }
}
