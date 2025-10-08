package com.tencent.mm.xwebutil;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public class i0 implements Executor {
    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        m2.j("XWeb.MM.XWebDebugProxyUtil", "setProxyOverride success ip: %s, port: %d", k0.f201471a, Integer.valueOf(k0.f201472b));
    }
}
