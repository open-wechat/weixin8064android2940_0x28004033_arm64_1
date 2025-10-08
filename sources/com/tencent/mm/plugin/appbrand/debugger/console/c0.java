package com.tencent.mm.plugin.appbrand.debugger.console;

import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes2.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c0 f73227d = new c0();

    public c0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = a3.f181960a.getSystemService("window");
        if (systemService instanceof WindowManager) {
            return (WindowManager) systemService;
        }
        return null;
    }
}
