package com.tencent.mm.plugin.appbrand.jsapi;

import java.util.HashMap;

/* loaded from: classes6.dex */
public final class s0 extends n0 {
    public static final int CTRL_INDEX = 754;
    public static final String NAME = "onCopyUrl";

    /* renamed from: i, reason: collision with root package name */
    public final boolean f78002i;

    public s0(boolean z16) {
        this.f78002i = z16;
    }

    public final void x(int i16, com.tencent.luggage.sdk.jsapi.component.service.x service) {
        kotlin.jvm.internal.o.g(service, "service");
        HashMap map = new HashMap();
        map.put("webviewId", Integer.valueOf(i16));
        map.put("shortLinkEnable", Boolean.valueOf(this.f78002i));
        u(service);
        t(map);
        m();
    }
}
