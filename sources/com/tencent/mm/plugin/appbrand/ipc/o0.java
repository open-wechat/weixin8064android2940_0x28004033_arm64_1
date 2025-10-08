package com.tencent.mm.plugin.appbrand.ipc;

import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;

/* loaded from: classes13.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f74015d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MainProcessTask f74016e;

    public o0(MainProcessTask.a aVar, com.tencent.mm.ipcinvoker.r rVar, MainProcessTask mainProcessTask) {
        this.f74015d = rVar;
        this.f74016e = mainProcessTask;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.ipcinvoker.r rVar = this.f74015d;
        if (rVar == null) {
            return;
        }
        rVar.a(this.f74016e);
    }
}
