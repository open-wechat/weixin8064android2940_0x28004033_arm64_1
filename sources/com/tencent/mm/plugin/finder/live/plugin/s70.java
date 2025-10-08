package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.b15;

/* loaded from: classes3.dex */
public final class s70 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ y70 f108226d;

    /* renamed from: e */
    public final /* synthetic */ sf2.j5 f108227e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s70(y70 y70Var, sf2.j5 j5Var, Continuation continuation) {
        super(2, continuation);
        this.f108226d = y70Var;
        this.f108227e = j5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s70(this.f108226d, this.f108227e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s70 s70Var = (s70) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        s70Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Context context = this.f108226d.f3734d.getContext();
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b15 b15VarJ = ((qd2.m0) this.f108227e).j();
        b4Var.f198353c = b15VarJ != null ? b15VarJ.getString(7) : null;
        b4Var.c();
        return oh5.f0.f319900a;
    }
}
