package com.tencent.mm.plugin.appbrand.jsapi.audio;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class o2 implements com.tencent.mm.plugin.appbrand.jsapi.w {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p5 f74800d;

    public o2(t2 t2Var, p5 p5Var) {
        this.f74800d = p5Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.w
    public void onDestroy() {
        if (!x8.K0(t2.f74821h)) {
            new JsApiStopPlayVoice$StopPlayVoice().d();
            t2.f74821h = null;
        }
        p5 p5Var = this.f74800d;
        p5Var.n(this);
        nt0.i2 i2VarE = nt0.k2.d().e("JsApi@" + p5Var.hashCode());
        if (i2VarE != null) {
            i2VarE.h();
        }
    }
}
