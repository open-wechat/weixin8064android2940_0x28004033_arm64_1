package com.tencent.mm.plugin.appbrand.service;

import com.tencent.mm.ipcinvoker.type.IPCVoid;

/* loaded from: classes6.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f83499d;

    public f(com.tencent.mm.ipcinvoker.r rVar) {
        this.f83499d = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.ipcinvoker.r rVar = this.f83499d;
        if (rVar != null) {
            rVar.a(IPCVoid.f64407d);
        }
    }
}
