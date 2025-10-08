package com.tencent.mm.model.newabtest;

import bv4.n0;
import ht4.o0;
import ht4.u0;

/* loaded from: classes8.dex */
public final class o implements o0 {
    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        if (kotlin.jvm.internal.o.b("event_updated", str)) {
            s sVar = (s) n0.c(s.class);
            com.tencent.mm.storage.e eVarDa = a0.da();
            kotlin.jvm.internal.o.f(eVarDa, "getABTestStorage(...)");
            sVar.da(eVarDa);
        }
    }
}
