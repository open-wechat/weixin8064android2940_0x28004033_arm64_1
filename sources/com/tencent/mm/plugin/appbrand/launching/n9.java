package com.tencent.mm.plugin.appbrand.launching;

import java.util.Map;
import wq4.ke;
import wq4.l53;

/* loaded from: classes8.dex */
public final class n9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ p9 f79946d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n9(p9 p9Var) {
        super(1);
        this.f79946d = p9Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ke resp = (ke) obj;
        kotlin.jvm.internal.o.g(resp, "resp");
        for (Map.Entry entry : this.f79946d.f80012c.entrySet()) {
            kotlin.jvm.internal.o.g(entry, "<this>");
            x6 x6Var = (x6) entry.getKey();
            di5.l lVar = (di5.l) ((oh5.l) entry.getValue()).f319907d;
            l53[] l53VarArrA = r4.a(resp, x6Var);
            kotlin.jvm.internal.o.d(l53VarArrA);
            lVar.invoke(l53VarArrA);
        }
        return oh5.f0.f319900a;
    }
}
