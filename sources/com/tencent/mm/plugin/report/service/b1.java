package com.tencent.mm.plugin.report.service;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.Map;
import wq4.yf;

/* loaded from: classes6.dex */
public final class b1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f148816a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ yf f148817b;

    public b1(Map.Entry entry, yf yfVar) {
        this.f148816a = entry;
        this.f148817b = yfVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66521b == 0 && fVar.f66520a == 0) {
            m2.j("MicroMsg.UserDataOperationReporter", "upload succ. day " + ((Number) this.f148816a.getKey()).longValue() + ", size " + ((LinkedList) this.f148816a.getValue()).size(), null);
            return oh5.f0.f319900a;
        }
        m2.e("MicroMsg.UserDataOperationReporter", "upload err. day " + ((Number) this.f148816a.getKey()).longValue() + ". errCode:" + fVar.f66521b + " errType:" + fVar.f66520a + " errMsg:" + fVar.f66522c, null);
        rd5.u0 u0Var = rd5.t0.f344539d;
        a1 a1Var = new a1(this.f148817b, this.f148816a);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        return t0Var.k(a1Var, 0L, "MicroMsg.UserDataOperationReporter");
    }
}
