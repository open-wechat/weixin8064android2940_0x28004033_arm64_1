package com.tencent.mm.plugin.appbrand;

import android.content.res.Configuration;
import android.os.MessageQueue;

/* loaded from: classes8.dex */
public class a2 implements MessageQueue.IdleHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Configuration f70558d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f70559e;

    public a2(AppBrandRuntime appBrandRuntime, Configuration configuration) {
        this.f70559e = appBrandRuntime;
        this.f70558d = configuration;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        AppBrandRuntime.i(this.f70559e, this.f70558d);
        return false;
    }
}
