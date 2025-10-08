package com.tencent.mm.plugin.finder.storage;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class my extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final my f120061d = new my();

    public my() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        p32.d dVar = new p32.d(1.0f, "\u89c6\u9891\u53f7\u64ad\u653e\u5668\u753b\u8d28\u589e\u5f3a\u673a\u578b\u5bf9\u5e94\u5f3a\u5ea6");
        o32.g.d(dVar, iw1.d0.clicfg_channel_sharpen_deviceratio, false, 2, null);
        dVar.a("RENDERER_SHARPEN_DEVICERATIO", new ArrayList(ph5.c0.i(Float.valueOf(0.0f), Float.valueOf(0.5f), Float.valueOf(1.0f))), ph5.c0.i("0.0", "0.5", "1.0"));
        return dVar;
    }
}
