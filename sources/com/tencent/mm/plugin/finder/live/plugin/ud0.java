package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ud0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f108531d;

    /* renamed from: e, reason: collision with root package name */
    public int f108532e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ be0 f108533f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud0(be0 be0Var, Continuation continuation) {
        super(2, continuation);
        this.f108533f = be0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ud0(this.f108533f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ud0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f108532e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            be0 be0Var = this.f108533f;
            com.tencent.mm.ui.widget.dialog.r3 r3VarG = com.tencent.mm.ui.widget.dialog.r3.g(be0Var.f3734d.getContext(), be0Var.f3734d.getContext().getString(R.string.f47545dt3), true, 2, null);
            vi0.i1 i1Var = vi0.i1.f382029a;
            vi0.v0 v0Var = vi0.v0.f382097e;
            this.f108531d = r3VarG;
            this.f108532e = 1;
            if (i1Var.a(v0Var, this) == aVar) {
                return aVar;
            }
            r3Var = r3VarG;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r3Var = (com.tencent.mm.ui.widget.dialog.r3) this.f108531d;
            ResultKt.throwOnFailure(obj);
        }
        if (r3Var.isShowing()) {
            r3Var.dismiss();
        }
        return oh5.f0.f319900a;
    }
}
