package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.jsapi.c0;
import com.tencent.mm.plugin.appbrand.jsapi.db;

/* loaded from: classes8.dex */
public final class y extends db {

    @Deprecated
    public static final int CTRL_INDEX = 406;

    @Deprecated
    public static final String NAME = "private_openUrl";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.db
    public void C(Context context, Intent intent, c0 component, int i16) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(component, "component");
        d.a(context, new x(intent, this, component, i16));
    }
}
