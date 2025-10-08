package com.tencent.mm.plugin.webview.luggage;

import java.io.PipedOutputStream;

/* loaded from: classes8.dex */
public class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LuggageMMLocalResourceProvider$GetLocalResourceInfoTask f172104d;

    /* renamed from: e */
    public final /* synthetic */ PipedOutputStream f172105e;

    public a0(c0 c0Var, LuggageMMLocalResourceProvider$GetLocalResourceInfoTask luggageMMLocalResourceProvider$GetLocalResourceInfoTask, PipedOutputStream pipedOutputStream) {
        this.f172104d = luggageMMLocalResourceProvider$GetLocalResourceInfoTask;
        this.f172105e = pipedOutputStream;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((rd5.t0) rd5.t0.f344539d).g(new z(this));
    }
}
