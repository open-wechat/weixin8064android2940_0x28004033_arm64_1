package l81;

import af.w;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.backgroundrunning.h1;
import com.tencent.mm.plugin.appbrand.jsapi.xwebplugin.live.AppBrandBackgroundRunningOperationEvent;
import com.tencent.mm.sdk.platformtools.m2;
import ff.i0;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class i extends h1 {

    /* renamed from: d */
    public final String f296579d;

    /* renamed from: f */
    public volatile w f296581f;

    /* renamed from: e */
    public boolean f296580e = true;

    /* renamed from: g */
    public final Set f296582g = Collections.newSetFromMap(new ConcurrentHashMap());

    public i(AppBrandRuntime appBrandRuntime) {
        this.f296579d = "MicroMsg.AppBrandRuntimeLiveVOIPStateManager";
        this.f296579d = "MicroMsg.AppBrandRuntimeLiveVOIPStateManager#" + hashCode() + "Runtime#" + appBrandRuntime.hashCode();
    }

    @Override // com.tencent.mm.plugin.appbrand.backgroundrunning.h1
    public boolean a() {
        return (this.f296581f == null || this.f296582g.isEmpty()) ? false : true;
    }

    public void b(AppBrandRuntime appBrandRuntime, boolean z16) {
        boolean zA = a();
        m2.j(this.f296579d, "enableMic, enable:%s, isVOIPing: %b", Boolean.valueOf(z16), Boolean.valueOf(zA));
        if (zA) {
            boolean z17 = this.f296580e;
            this.f296580e = z16;
            if (z17 != z16) {
                c(appBrandRuntime, 1);
            }
        }
    }

    public final void c(AppBrandRuntime appBrandRuntime, int i16) {
        AppBrandBackgroundRunningOperationEvent appBrandBackgroundRunningOperationEvent = new AppBrandBackgroundRunningOperationEvent();
        appBrandBackgroundRunningOperationEvent.f79004g.f296564a = appBrandRuntime.f70470m;
        a aVar = appBrandBackgroundRunningOperationEvent.f79004g;
        aVar.f296565b = 4;
        aVar.f296566c = i16;
        appBrandBackgroundRunningOperationEvent.e();
    }

    public boolean d(w wVar, int i16) {
        boolean zContains = false;
        if (a() && i16 != 3) {
            if (wVar instanceof i0) {
                if (this.f296581f == wVar) {
                    zContains = true;
                }
            } else if (wVar instanceof df.b) {
                zContains = this.f296582g.contains(wVar);
            }
        }
        m2.j(this.f296579d, "shouldInterceptEnterBackground, result:%s, isVOIPing:%s, type:%s", Boolean.valueOf(zContains), Boolean.valueOf(a()), Integer.valueOf(i16));
        return zContains;
    }
}
