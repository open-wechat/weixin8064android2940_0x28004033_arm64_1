package com.tencent.mm.plugin.appbrand.jsapi.video.jsapi;

import com.tencent.mm.plugin.appbrand.jsapi.v;
import com.tencent.mm.plugin.appbrand.jsapi.w;
import com.tencent.mm.plugin.appbrand.jsapi.x;
import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.plugin.appbrand.w0;

/* loaded from: classes8.dex */
public class e extends v0 {

    /* renamed from: d */
    public final /* synthetic */ v f78701d;

    /* renamed from: e */
    public final /* synthetic */ x f78702e;

    /* renamed from: f */
    public final /* synthetic */ w f78703f;

    public e(a aVar, v vVar, x xVar, w wVar) {
        this.f78701d = vVar;
        this.f78702e = xVar;
        this.f78703f = wVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        this.f78703f.onDestroy();
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void e(w0 w0Var) {
        super.e(w0Var);
        this.f78701d.c();
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void g() {
        super.g();
        this.f78702e.b();
    }
}
