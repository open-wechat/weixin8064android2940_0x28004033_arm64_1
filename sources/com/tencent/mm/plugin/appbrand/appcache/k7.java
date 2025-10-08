package com.tencent.mm.plugin.appbrand.appcache;

import com.tencent.mm.ipcinvoker.type.IPCVoid;

/* loaded from: classes8.dex */
public class k7 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        try {
            if (com.tencent.mm.sdk.platformtools.a3.q()) {
                e7.b(p7.f71324a);
            } else {
                com.tencent.mm.ipcinvoker.extension.l.b(com.tencent.mm.sdk.platformtools.z9.f182649a, IPCVoid.f64407d, n7.class);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WxaCommLibRuntimeReader", e16, "load() ipc read lib", new Object[0]);
        }
    }
}
