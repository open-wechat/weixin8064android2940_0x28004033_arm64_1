package com.tencent.mm.plugin.appbrand.ad.jsapi;

import com.tencent.mm.plugin.appbrand.fc;
import com.tencent.mm.plugin.appbrand.service.c0;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class l implements fc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HashMap f70596a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0 f70597b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f70598c;

    public l(m mVar, HashMap map, c0 c0Var) {
        this.f70598c = mVar;
        this.f70596a = map;
        this.f70597b = c0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.fc
    public void a(com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var, oh5.l lVar, String str) {
        if (c0Var == null) {
            return;
        }
        HashMap map = this.f70596a;
        m mVar = this.f70598c;
        mVar.t(map);
        mVar.u(this.f70597b);
        mVar.n(c0Var);
    }
}
