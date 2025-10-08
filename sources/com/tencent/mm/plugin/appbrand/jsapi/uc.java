package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;

/* loaded from: classes6.dex */
public final class uc implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f78577d;

    /* renamed from: e */
    public final /* synthetic */ int f78578e;

    /* renamed from: f */
    public final /* synthetic */ vc f78579f;

    public uc(com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16, vc vcVar) {
        this.f78577d = c0Var;
        this.f78578e = i16;
        this.f78579f = vcVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        this.f78577d.a(this.f78578e, this.f78579f.q(null, ((IPCBoolean) obj).f64400d ? f51.f.f225946a : f51.f.f225949d, null));
    }
}
