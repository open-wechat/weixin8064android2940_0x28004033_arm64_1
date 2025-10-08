package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class vl extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cm f128124d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vl(cm cmVar, Continuation continuation) {
        super(2, continuation);
        this.f128124d = cmVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new vl(this.f128124d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        vl vlVar = (vl) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        vlVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        cm cmVar = this.f128124d;
        if (cmVar.f125993f.f115399a.size() > 0) {
            com.tencent.mm.plugin.finder.feed.zk zkVar = cmVar.f125992e;
            if (zkVar == null) {
                kotlin.jvm.internal.o.o("longVideoShareContract");
                throw null;
            }
            zkVar.g().c(new ti2.a(cmVar.f125993f.f115399a));
        }
        return oh5.f0.f319900a;
    }
}
