package com.tencent.mm.plugin.appbrand.ui;

import android.content.Context;
import android.os.PowerManager;

/* loaded from: classes3.dex */
public final class na implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f84656d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f84657e;

    public na(Context context, di5.l lVar) {
        this.f84656d = context;
        this.f84657e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object systemService = this.f84656d.getSystemService("power");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        this.f84657e.invoke(Boolean.valueOf(((PowerManager) systemService).isInteractive()));
    }
}
