package com.tencent.mm.plugin.appbrand.appcache;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;

@ve0.a
/* loaded from: classes8.dex */
final class a7 implements com.tencent.mm.ipcinvoker.i<ICommLibReader, IPCVoid> {
    private a7() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void invoke(final ICommLibReader iCommLibReader, com.tencent.mm.ipcinvoker.r rVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WxaCommLibPreloadNotify", "IPC_resetAppBrandCommLibReader#invoke(), process[%s], pkgInfo[%s]", com.tencent.mm.app.z.f51272c, iCommLibReader);
        if (iCommLibReader == null) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.appcache.a7$$a
            @Override // java.lang.Runnable
            public final void run() {
                final ICommLibReader iCommLibReader2 = iCommLibReader;
                final je.c cVar = new je.c(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.appcache.a7$$b
                    @Override // java.lang.Runnable
                    public final void run() {
                        new b7(iCommLibReader2).run();
                    }
                }, 2);
                ma5.g gVar = (ma5.g) com.tencent.mm.plugin.appbrand.task.q.p(com.tencent.mm.plugin.appbrand.task.v0.WASERVICE);
                gVar.u(new a65.a() { // from class: com.tencent.mm.plugin.appbrand.appcache.a7$$c
                    @Override // a65.a
                    public final Object call(Object obj) {
                        cVar.a();
                        return null;
                    }
                });
                gVar.B();
                ma5.g gVar2 = (ma5.g) com.tencent.mm.plugin.appbrand.task.q.p(com.tencent.mm.plugin.appbrand.task.v0.WAGAME);
                gVar2.u(new a65.a() { // from class: com.tencent.mm.plugin.appbrand.appcache.a7$$d
                    @Override // a65.a
                    public final Object call(Object obj) {
                        cVar.a();
                        return null;
                    }
                });
                gVar2.B();
            }
        });
    }
}
