package com.tencent.mm.plugin.appbrand.appusage;

import com.tencent.mm.plugin.appbrand.app.h9;

/* loaded from: classes8.dex */
public final class s5 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ u5 f72153a;

    /* renamed from: b */
    public final /* synthetic */ int f72154b;

    /* renamed from: c */
    public final /* synthetic */ long f72155c;

    public s5(u5 u5Var, int i16, long j16) {
        this.f72153a = u5Var;
        this.f72154b = i16;
        this.f72155c = j16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        w2 w2Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (this.f72153a != null && !ha1.a.b(fVar) && (w2Var = (w2) h9.Ma(w2.class)) != null) {
            w2Var.doNotify("batch", 3, null);
        }
        if (fVar == null) {
            return null;
        }
        int i16 = this.f72154b;
        int i17 = fVar.f66520a;
        int i18 = fVar.f66521b;
        String str = fVar.f66522c;
        com.tencent.mm.modelbase.n1 n1Var = fVar.f66524e;
        Object reqResp = n1Var != null ? n1Var.getReqResp() : null;
        x2.i(i16, i17, i18, str, reqResp instanceof com.tencent.mm.modelbase.o ? (com.tencent.mm.modelbase.o) reqResp : null, Long.valueOf(this.f72155c));
        return fVar;
    }
}
