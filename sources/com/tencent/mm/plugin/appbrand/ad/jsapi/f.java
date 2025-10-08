package com.tencent.mm.plugin.appbrand.ad.jsapi;

import com.tencent.mm.plugin.appbrand.fc;
import com.tencent.mm.plugin.appbrand.service.c0;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class f implements fc {

    /* renamed from: a */
    public final /* synthetic */ HashMap f70583a;

    /* renamed from: b */
    public final /* synthetic */ c0 f70584b;

    /* renamed from: c */
    public final /* synthetic */ g f70585c;

    public f(g gVar, HashMap map, c0 c0Var) {
        this.f70585c = gVar;
        this.f70583a = map;
        this.f70584b = c0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.fc
    public void a(com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var, oh5.l lVar, String str) {
        if (c0Var == null) {
            return;
        }
        HashMap map = this.f70583a;
        g gVar = this.f70585c;
        gVar.t(map);
        gVar.u(this.f70584b);
        gVar.n(c0Var);
    }
}
