package com.tencent.mm.plugin.appbrand.launching;

import java.util.Map;
import java.util.Set;
import wq4.ke;
import wq4.l53;

/* loaded from: classes8.dex */
public final class l3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ n3 f79884d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(n3 n3Var) {
        super(1);
        this.f79884d = n3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ke batchResp = (ke) obj;
        kotlin.jvm.internal.o.g(batchResp, "batchResp");
        Set<Map.Entry> setEntrySet = this.f79884d.f79923e.entrySet();
        kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
        for (Map.Entry entry : setEntrySet) {
            kotlin.jvm.internal.o.d(entry);
            x6 x6Var = (x6) entry.getKey();
            di5.l lVar = (di5.l) ((oh5.l) entry.getValue()).f319907d;
            kotlin.jvm.internal.o.d(x6Var);
            l53[] l53VarArrA = r4.a(batchResp, x6Var);
            kotlin.jvm.internal.o.d(l53VarArrA);
            lVar.invoke(l53VarArrA);
        }
        return oh5.f0.f319900a;
    }
}
