package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class h4 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f106811d;

    /* renamed from: e */
    public int f106812e;

    /* renamed from: f */
    public final /* synthetic */ t4 f106813f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(t4 t4Var, Continuation continuation) {
        super(2, continuation);
        this.f106813f = t4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h4(this.f106813f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f106812e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            t4 t4Var = this.f106813f;
            com.tencent.mm.ui.widget.dialog.r3 r3VarG = com.tencent.mm.ui.widget.dialog.r3.g(t4Var.f3734d.getContext(), t4Var.f3734d.getContext().getString(R.string.dt3), true, 2, null);
            vi0.t0 t0Var = vi0.t0.f382084a;
            vi0.h0 h0Var = vi0.h0.f381998e;
            this.f106811d = r3VarG;
            this.f106812e = 1;
            if (t0Var.a(h0Var, this) == aVar) {
                return aVar;
            }
            r3Var = r3VarG;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r3Var = (com.tencent.mm.ui.widget.dialog.r3) this.f106811d;
            ResultKt.throwOnFailure(obj);
        }
        if (r3Var.isShowing()) {
            r3Var.dismiss();
        }
        return oh5.f0.f319900a;
    }
}
