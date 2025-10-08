package com.tencent.mm.plugin.appbrand.task;

import android.util.Log;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class i implements com.tencent.mm.ipcinvoker.s {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f83830d;

    public i(j jVar) {
        this.f83830d = jVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        m2.j("MicroMsg.AppBrandMiniProgramProcess", "preLoad by ipc invoke, callback received, targetProcess[%s]", this.f83830d.i());
    }

    @Override // com.tencent.mm.ipcinvoker.s
    public void b(Exception exc) {
        m2.e("MicroMsg.AppBrandMiniProgramProcess", "onCaughtInvokeException: %s, process %s", Log.getStackTraceString(exc), this.f83830d.i());
    }

    @Override // com.tencent.mm.ipcinvoker.s
    public void d() {
        m2.s("MicroMsg.AppBrandMiniProgramProcess", "onBridgeNotFound: proc [%s]", this.f83830d.i());
    }
}
