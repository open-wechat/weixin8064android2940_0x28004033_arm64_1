package com.tencent.mm.plugin.appbrand.task;

import com.tencent.mm.plugin.appbrand.config.GetOnLineInfoInfoResult;
import com.tencent.mm.plugin.appbrand.service.v4;
import java.util.ArrayList;
import nt0.n8;

/* loaded from: classes6.dex */
class b implements com.tencent.mm.ipcinvoker.j {
    private b() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        v4 v4Var = (v4) bv4.n0.c(v4.class);
        if (v4Var == null) {
            return;
        }
        GetOnLineInfoInfoResult getOnLineInfoInfoResult = new GetOnLineInfoInfoResult();
        com.tencent.mm.modelsimple.t tVar = (com.tencent.mm.modelsimple.t) v4Var;
        ArrayList arrayList = (ArrayList) tVar.aa();
        if (arrayList.contains(1)) {
            getOnLineInfoInfoResult.f72930d = 1;
        } else if (arrayList.contains(2)) {
            getOnLineInfoInfoResult.f72930d = 2;
        } else {
            getOnLineInfoInfoResult.f72930d = -1;
        }
        getOnLineInfoInfoResult.f72931e = q53.i.f333335q;
        getOnLineInfoInfoResult.f72932f = n8.b().G();
        getOnLineInfoInfoResult.f72933g = tVar.fa();
        getOnLineInfoInfoResult.f72934h = tVar.ga();
        rVar.a(getOnLineInfoInfoResult);
    }
}
