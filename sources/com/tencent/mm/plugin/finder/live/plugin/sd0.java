package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class sd0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f108253d;

    /* renamed from: e, reason: collision with root package name */
    public int f108254e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ be0 f108255f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd0(be0 be0Var, Continuation continuation) {
        super(2, continuation);
        this.f108255f = be0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new sd0(this.f108255f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((sd0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f108254e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            be0 be0Var = this.f108255f;
            com.tencent.mm.ui.widget.dialog.r3 r3VarG = com.tencent.mm.ui.widget.dialog.r3.g(be0Var.f3734d.getContext(), be0Var.f3734d.getContext().getString(R.string.f47545dt3), true, 2, null);
            vi0.t0 t0Var = vi0.t0.f382084a;
            vi0.h0 h0Var = vi0.h0.f381998e;
            this.f108253d = r3VarG;
            this.f108254e = 1;
            if (t0Var.a(h0Var, this) == aVar) {
                return aVar;
            }
            r3Var = r3VarG;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r3Var = (com.tencent.mm.ui.widget.dialog.r3) this.f108253d;
            ResultKt.throwOnFailure(obj);
        }
        if (r3Var.isShowing()) {
            r3Var.dismiss();
        }
        return oh5.f0.f319900a;
    }
}
