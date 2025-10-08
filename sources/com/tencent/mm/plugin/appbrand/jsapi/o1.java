package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes8.dex */
public final class o1 extends n0 {
    public static final int CTRL_INDEX = 590;
    public static final String NAME = "onKeyboardHeightChange";

    public final void x(int i16, com.tencent.mm.plugin.appbrand.t8 service, com.tencent.mm.plugin.appbrand.page.p5 page, Integer num) {
        kotlin.jvm.internal.o.g(service, "service");
        kotlin.jvm.internal.o.g(page, "page");
        s("height", Integer.valueOf(zc1.z.e(i16)));
        if (num != null) {
            s("inputId", Integer.valueOf(num.intValue()));
        }
        u(service);
        m();
        u(page);
        m();
    }
}
