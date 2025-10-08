package com.tencent.mm.plugin.performance.watchdogs;

import android.app.ActivityManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.tinker.loader.hotplug.EnvConsts;

/* loaded from: classes6.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final q0 f144311d = new q0();

    public q0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        return (ActivityManager) systemService;
    }
}
