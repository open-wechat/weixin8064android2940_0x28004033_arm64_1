package com.tencent.mm.plugin.appbrand.jsapi.audio;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class n2 implements com.tencent.mm.plugin.appbrand.jsapi.v {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p5 f74796d;

    public n2(t2 t2Var, p5 p5Var) {
        this.f74796d = p5Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.v
    public void c() {
        if (!x8.K0(t2.f74821h)) {
            new JsApiStopPlayVoice$StopPlayVoice().d();
            t2.f74821h = null;
        }
        this.f74796d.r(this);
    }
}
