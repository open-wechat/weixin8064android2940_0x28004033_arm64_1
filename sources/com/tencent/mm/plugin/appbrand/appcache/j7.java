package com.tencent.mm.plugin.appbrand.appcache;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import java.util.concurrent.Callable;

/* loaded from: classes8.dex */
public class j7 implements Callable {
    @Override // java.util.concurrent.Callable
    public Object call() {
        try {
            boolean zQ = com.tencent.mm.sdk.platformtools.a3.q();
            IPCVoid iPCVoid = IPCVoid.f64407d;
            return zQ ? new n7().invoke(iPCVoid) : com.tencent.mm.ipcinvoker.extension.l.b(com.tencent.mm.sdk.platformtools.z9.f182649a, iPCVoid, n7.class);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WxaCommLibRuntimeReader", e16, "load() ipc read lib", new Object[0]);
            return e16;
        }
    }
}
