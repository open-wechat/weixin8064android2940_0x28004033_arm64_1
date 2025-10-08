package com.tencent.mm.minigame;

import com.tencent.mm.plugin.appbrand.jsapi.m5;
import ph5.c1;

/* loaded from: classes8.dex */
public final class u extends m5 {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "WVAAppEvent";

    public u(String appId, String event, String data) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(data, "data");
        t(c1.j(new oh5.l("appId", appId), new oh5.l("event", event), new oh5.l("data", data)));
    }
}
