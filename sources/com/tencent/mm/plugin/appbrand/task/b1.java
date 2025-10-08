package com.tencent.mm.plugin.appbrand.task;

import com.tencent.luggage.sdk.processes.LuggageServiceType;

/* loaded from: classes8.dex */
public final class b1 extends o {

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f83796n = oh5.h.a(new a1(this));

    @Override // com.tencent.mm.plugin.appbrand.task.o, com.tencent.luggage.sdk.processes.r
    /* renamed from: P */
    public j[] o() {
        j[] jVarArr = (j[]) ((oh5.n) this.f83796n).getValue();
        for (j jVar : jVarArr) {
            if (!jVar.u(LuggageServiceType.f29142e) || !jVar.u(LuggageServiceType.f29143f)) {
                throw new IllegalStateException(("Incorrect declaration(" + jVar + ") for AppBrandThreeProcessesManager").toString());
            }
        }
        return jVarArr;
    }
}
