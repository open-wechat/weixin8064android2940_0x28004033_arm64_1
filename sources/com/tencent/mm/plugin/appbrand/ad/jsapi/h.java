package com.tencent.mm.plugin.appbrand.ad.jsapi;

import com.tencent.mm.plugin.appbrand.fc;
import com.tencent.mm.plugin.appbrand.service.c0;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class h implements fc {

    /* renamed from: a */
    public final /* synthetic */ HashMap f70588a;

    /* renamed from: b */
    public final /* synthetic */ c0 f70589b;

    /* renamed from: c */
    public final /* synthetic */ i f70590c;

    public h(i iVar, HashMap map, c0 c0Var) {
        this.f70590c = iVar;
        this.f70588a = map;
        this.f70589b = c0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.fc
    public void a(com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var, oh5.l lVar, String str) {
        if (c0Var == null) {
            return;
        }
        HashMap map = this.f70588a;
        i iVar = this.f70590c;
        iVar.t(map);
        iVar.u(this.f70589b);
        iVar.n(c0Var);
    }
}
