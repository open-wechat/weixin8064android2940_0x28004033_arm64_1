package com.tencent.mm.plugin.appbrand.task;

import com.tencent.luggage.sdk.processes.LuggageServiceType;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class w0 extends x0 {

    /* renamed from: o, reason: collision with root package name */
    public final j[] f84000o;

    public w0() {
        ArrayList arrayList = new ArrayList(10);
        arrayList.add(new m());
        P(arrayList);
        this.f84000o = (j[]) arrayList.toArray(new j[0]);
    }

    @Override // com.tencent.mm.plugin.appbrand.task.x0, com.tencent.mm.plugin.appbrand.task.s0
    public j F(LuggageServiceType serviceType) {
        kotlin.jvm.internal.o.g(serviceType, "serviceType");
        if (LuggageServiceType.f29142e == serviceType) {
            return null;
        }
        return super.F(serviceType);
    }

    @Override // com.tencent.mm.plugin.appbrand.task.x0
    /* renamed from: Q */
    public j[] o() {
        return this.f84000o;
    }

    @Override // com.tencent.mm.plugin.appbrand.task.x0, com.tencent.luggage.sdk.processes.r
    public com.tencent.luggage.sdk.processes.h[] o() {
        return this.f84000o;
    }
}
