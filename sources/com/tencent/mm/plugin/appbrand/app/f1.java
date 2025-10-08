package com.tencent.mm.plugin.appbrand.app;

import com.tencent.mm.ipcinvoker.type.IPCString;

/* loaded from: classes8.dex */
public final class f1 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ ie.h f70744d;

    public f1(g1 g1Var, ie.h hVar) {
        this.f70744d = hVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        oh5.f0 f0Var;
        String str;
        IPCString iPCString = (IPCString) obj;
        ie.h hVar = this.f70744d;
        if (iPCString == null || (str = iPCString.f64406d) == null) {
            f0Var = null;
        } else {
            ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).getClass();
            hVar.a(com.tencent.mm.modelavatar.y.e(str, null, false));
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            hVar.a(null);
        }
    }
}
