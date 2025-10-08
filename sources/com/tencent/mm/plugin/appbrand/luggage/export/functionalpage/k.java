package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage;

import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.l5;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.qd;
import com.tencent.mm.plugin.appbrand.page.u2;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class k extends l5 {

    /* renamed from: p1, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.report.model.s f80752p1;

    public k(t tVar) {
        super(tVar.f70463d, tVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.l5, com.tencent.mm.plugin.appbrand.page.o4
    public p5 a(g3 g3Var, String str) {
        return new n();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.l5, com.tencent.mm.plugin.appbrand.page.g3
    public boolean f0(qd qdVar) {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.l5, com.tencent.mm.plugin.appbrand.page.g3
    public boolean g0(u2 u2Var) {
        return false;
    }

    @Override // de.a
    public com.tencent.mm.plugin.appbrand.report.model.s getReporter() {
        com.tencent.mm.plugin.appbrand.report.model.s sVar = this.f80752p1;
        if (sVar != null) {
            return sVar;
        }
        j jVar = new j(this);
        this.f80752p1 = jVar;
        return jVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.l5
    /* renamed from: p0 */
    public h7 a(g3 g3Var, String str) {
        return new n();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.l5, com.tencent.mm.plugin.appbrand.page.g3
    public final void v(String str) throws JSONException {
        super.v(str);
    }
}
