package com.tencent.mm.plugin.appbrand.debugger.console;

import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes2.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final n f73264d = new n();

    public n() {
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
