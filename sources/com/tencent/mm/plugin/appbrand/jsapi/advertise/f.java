package com.tencent.mm.plugin.appbrand.jsapi.advertise;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class f extends e {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.advertise.e
    public void C(int i16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.advertise.e
    public void D(l lVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.advertise.e
    public void E(l service, Intent intent, int i16) {
        o.g(service, "service");
        o.g(intent, "intent");
        oq4.l.j(service.getF139119d(), "sns", ".ui.SnsAdNativeLandingPagesPreviewUI", intent, null);
        service.a(i16, o("ok"));
    }
}
