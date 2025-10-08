package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.b15;

/* loaded from: classes3.dex */
public final class fc extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jc f106619d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b15 f106620e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc(jc jcVar, b15 b15Var, Continuation continuation) {
        super(2, continuation);
        this.f106619d = jcVar;
        this.f106620e = b15Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new fc(this.f106619d, this.f106620e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        fc fcVar = (fc) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        fcVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Context context = this.f106619d.f107068d;
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.f198353c = this.f106620e.getString(7);
        b4Var.c();
        return oh5.f0.f319900a;
    }
}
