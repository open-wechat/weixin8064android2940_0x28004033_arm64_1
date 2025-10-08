package com.tencent.mm.plugin.ringtone.uic;

import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class j1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f149101d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k1 f149102e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r3 f149103f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(k1 k1Var, r3 r3Var, Continuation continuation) {
        super(2, continuation);
        this.f149102e = k1Var;
        this.f149103f = r3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j1(this.f149102e, this.f149103f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f149101d;
        k1 k1Var = this.f149102e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f149101d = 1;
            k1Var.getClass();
            th5.n nVar = new th5.n(uh5.f.b(this));
            kotlinx.coroutines.l.d(k1Var.getLifecycleScope(), null, null, new e1(k1Var, nVar, null), 3, null);
            obj = nVar.a();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ah0.v.V(new i1(this.f149103f, ((Boolean) obj).booleanValue(), k1Var));
        return oh5.f0.f319900a;
    }
}
