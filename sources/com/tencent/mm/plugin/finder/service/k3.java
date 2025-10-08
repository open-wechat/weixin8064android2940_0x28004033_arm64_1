package com.tencent.mm.plugin.finder.service;

import android.os.PowerManager;

/* loaded from: classes3.dex */
public final class k3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final k3 f118662d = new k3();

    public k3() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("power");
        if (systemService instanceof PowerManager) {
            return (PowerManager) systemService;
        }
        return null;
    }
}
