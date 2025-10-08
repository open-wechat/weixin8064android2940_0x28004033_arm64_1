package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class c7 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f154341a = true;

    public void a(String str, boolean z16, int i16, long j16, int i17) {
        SnsMethodCalculate.markStartTimeMs("doSpecificFetch", "com.tencent.mm.plugin.sns.model.SnsUpDownServerHelper");
        if (i17 == 2) {
            this.f154341a = false;
            s5.f154915c = 0L;
            rg0.j1.i();
            rg0.j1.n().f345592b.g(new n3(str, j16, z16, i16, 0, 0, z16 ? 4 : 8, 2));
        } else if (i17 == 1) {
            rg0.j1.i();
            rg0.j1.u().d().w(68377, "");
            rg0.j1.i();
            rg0.j1.n().f345592b.g(new h3(j16, 0L, 0));
        }
        SnsMethodCalculate.markEndTimeMs("doSpecificFetch", "com.tencent.mm.plugin.sns.model.SnsUpDownServerHelper");
    }

    public void b(String str, boolean z16, int i16, long j16, int i17) {
        SnsMethodCalculate.markStartTimeMs("doUpFetch", "com.tencent.mm.plugin.sns.model.SnsUpDownServerHelper");
        if (i17 == 2) {
            s5.f154915c = s5.f154913a;
            rg0.j1.i();
            rg0.j1.n().f345592b.g(new n3(str, s5.f154913a, z16, i16, 1, 0, z16 ? 4 : 8, 2));
        } else if (i17 == 1) {
            rg0.j1.i();
            rg0.j1.u().d().w(68377, "");
            rg0.j1.i();
            rg0.j1.n().f345592b.g(new h3(0L, j16, 1));
        }
        SnsMethodCalculate.markEndTimeMs("doUpFetch", "com.tencent.mm.plugin.sns.model.SnsUpDownServerHelper");
    }
}
