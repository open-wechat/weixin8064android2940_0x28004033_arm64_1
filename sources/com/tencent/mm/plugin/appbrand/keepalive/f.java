package com.tencent.mm.plugin.appbrand.keepalive;

import com.tencent.mm.app.z;
import com.tencent.mm.ipcinvoker.extension.l;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.w0;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes6.dex */
public class f implements r11.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f79221d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f79222e;

    public f(j jVar, AppBrandRuntime appBrandRuntime) {
        this.f79222e = jVar;
        this.f79221d = appBrandRuntime;
    }

    @Override // r11.f
    public void a(String str, r11.b bVar) {
        int iOrdinal = bVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                j jVar = this.f79222e;
                AppBrandRuntime appBrandRuntime = this.f79221d;
                jVar.getClass();
                if (appBrandRuntime.M.d() && x0.d(appBrandRuntime.f70470m) != w0.LAUNCH_MINI_PROGRAM && jVar.f79226d.add(appBrandRuntime)) {
                    String str2 = z.f51272c;
                    m2.j("MicroMsg.AppBrandKeepAliveManager", "keepAlive processName:%s, rt:%s", str2, appBrandRuntime.f70470m);
                    l.a(z9.f182649a, new IPCString(str2), h.class, null);
                    return;
                }
                return;
            }
            if (iOrdinal != 2 && iOrdinal != 3) {
                return;
            }
        }
        j jVar2 = this.f79222e;
        AppBrandRuntime appBrandRuntime2 = this.f79221d;
        if (jVar2.f79226d.remove(appBrandRuntime2)) {
            String str3 = z.f51272c;
            m2.j("MicroMsg.AppBrandKeepAliveManager", "stopKeepAlive processName:%s, rt:%s", str3, appBrandRuntime2.f70470m);
            l.a(z9.f182649a, new IPCString(str3), i.class, null);
        }
    }
}
