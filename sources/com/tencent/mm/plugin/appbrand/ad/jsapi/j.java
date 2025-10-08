package com.tencent.mm.plugin.appbrand.ad.jsapi;

import com.tencent.mm.plugin.appbrand.fc;
import com.tencent.mm.plugin.appbrand.service.c0;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class j implements fc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HashMap f70592a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0 f70593b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f70594c;

    public j(k kVar, HashMap map, c0 c0Var) {
        this.f70594c = kVar;
        this.f70592a = map;
        this.f70593b = c0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.fc
    public void a(com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var, oh5.l lVar, String str) {
        if (c0Var == null) {
            return;
        }
        HashMap map = this.f70592a;
        k kVar = this.f70594c;
        kVar.t(map);
        kVar.u(this.f70593b);
        kVar.n(c0Var);
    }
}
