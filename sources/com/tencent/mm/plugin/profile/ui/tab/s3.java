package com.tencent.mm.plugin.profile.ui.tab;

/* loaded from: classes9.dex */
public final class s3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ContactWidgetTabBizInfo f145327d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.storage.d3 f145328e;

    public s3(ContactWidgetTabBizInfo contactWidgetTabBizInfo, com.tencent.mm.storage.d3 d3Var) {
        this.f145327d = contactWidgetTabBizInfo;
        this.f145328e = d3Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        v2 v2Var;
        v vVar = this.f145327d.f145160w;
        if (vVar == null || (v2Var = vVar.f145379r) == null) {
            return;
        }
        v2Var.f145398f = this.f145328e;
        v2Var.q("");
        vVar.f145379r.p();
        vVar.f145379r.t();
    }
}
