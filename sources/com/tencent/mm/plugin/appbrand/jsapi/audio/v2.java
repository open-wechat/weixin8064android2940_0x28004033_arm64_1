package com.tencent.mm.plugin.appbrand.jsapi.audio;

import com.tencent.mm.plugin.appbrand.t8;

/* loaded from: classes8.dex */
public class v2 implements com.tencent.mm.plugin.appbrand.jsapi.w {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t8 f74830d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b3 f74831e;

    public v2(b3 b3Var, t8 t8Var) {
        this.f74831e = b3Var;
        this.f74830d = t8Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.w
    public void onDestroy() {
        j3.C(this.f74830d);
        this.f74831e.f74708h.n(this);
    }
}
