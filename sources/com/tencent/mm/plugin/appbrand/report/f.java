package com.tencent.mm.plugin.appbrand.report;

import android.media.AudioManager;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appcache.IPkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import wq4.fj3;
import wq4.gj3;
import wq4.k17;
import wq4.l17;
import wq4.m17;

/* loaded from: classes8.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f82764d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f82765e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f82766f;

    public f(i iVar, AppBrandRuntime appBrandRuntime, h hVar) {
        this.f82766f = iVar;
        this.f82764d = appBrandRuntime;
        this.f82765e = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandRuntime appBrandRuntime = this.f82764d;
        if (appBrandRuntime == null || appBrandRuntime.g0() == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandGameExtraConfigMgr", "hy: runtime is null!", null);
            h hVar = this.f82765e;
            if (hVar != null) {
                ((b31.f) hVar).a(false, null);
                return;
            }
            return;
        }
        AppBrandRuntime appBrandRuntime2 = this.f82764d;
        int i16 = appBrandRuntime2 instanceof ge.n ? ((ge.n) appBrandRuntime2).a0().f28816z : 4;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandGameExtraConfigMgr", "hy: trigger wxa game config update, appServiceType:%d", Integer.valueOf(i16));
        i iVar = this.f82766f;
        iVar.f82786c = null;
        iVar.f82787d = null;
        iVar.f82788e = null;
        iVar.f82789f = null;
        iVar.f82790g = null;
        if (i16 == 19) {
            return;
        }
        AppBrandRuntime appBrandRuntime3 = this.f82764d;
        iVar.getClass();
        cd.c cVar = new cd.c();
        if (appBrandRuntime3.g0().z() != null && appBrandRuntime3.g0().z().getF85410d() != null) {
            IPkgInfo f85410d = appBrandRuntime3.g0().z().getF85410d();
            l17 l17Var = new l17();
            iVar.f82784a = l17Var;
            l17Var.f403665d = f85410d.pkgVersion();
            iVar.f82784a.f403666e = f85410d.lastModified();
            iVar.f82784a.f403667f = 0;
        }
        if (appBrandRuntime3.i0() != null && appBrandRuntime3.i0().f258277r != null) {
            WxaPkgWrappingInfo wxaPkgWrappingInfo = appBrandRuntime3.i0().f258277r;
            k17 k17Var = new k17();
            iVar.f82785b = k17Var;
            k17Var.f402818d = wxaPkgWrappingInfo.f71036d;
            k17Var.f402819e = wxaPkgWrappingInfo.pkgVersion;
            AppBrandStatObject appBrandStatObjectH1 = ((ge.n) appBrandRuntime3).H1();
            if (appBrandStatObjectH1 != null) {
                k17 k17Var2 = iVar.f82785b;
                k17Var2.f402820f = appBrandStatObjectH1.f82713f;
                k17Var2.f402822h = appBrandStatObjectH1.f82711d;
                k17Var2.f402821g = 0;
            }
        }
        int streamVolume = ((AudioManager) appBrandRuntime3.f70463d.getSystemService("audio")).getStreamVolume(3);
        m17 m17Var = new m17();
        m17Var.f404595d = streamVolume == 0;
        fj3 fj3Var = cVar.f22927a;
        fj3Var.f399119d = appBrandRuntime3.f70470m;
        fj3Var.f399121f = iVar.f82784a;
        fj3Var.f399120e = iVar.f82785b;
        fj3Var.f399122g = m17Var;
        e eVar = new e(this, cVar);
        uc.b bVarA = uc.f.a(com.tencent.mm.plugin.appbrand.networking.c0.class);
        kotlin.jvm.internal.o.d(bVarA);
        ((e65.q) ((com.tencent.mm.plugin.appbrand.networking.c0) bVarA).z0("/cgi-bin/mmgame-bin/getwxagameconfig", null, cVar.f22927a, gj3.class).b(new cd.a(cVar, eVar))).p(new cd.b(eVar));
    }
}
