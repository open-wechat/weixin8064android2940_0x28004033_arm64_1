package com.tencent.mm.plugin.appbrand.weishi;

import com.tencent.mm.plugin.appbrand.jsapi.w;
import com.tencent.mm.plugin.appbrand.page.h7;

/* loaded from: classes6.dex */
public class h implements w {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h7 f85713d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f85714e;

    public h(i iVar, h7 h7Var) {
        this.f85714e = iVar;
        this.f85713d = h7Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.w
    public void onDestroy() {
        i.C(this.f85714e);
        this.f85713d.n(this);
    }
}
