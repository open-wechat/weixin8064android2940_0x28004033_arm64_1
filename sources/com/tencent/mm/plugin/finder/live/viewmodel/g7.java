package com.tencent.mm.plugin.finder.live.viewmodel;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class g7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f110667d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w7 f110668e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7(w7 w7Var, Continuation continuation) {
        super(2, continuation);
        this.f110668e = w7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g7(this.f110668e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f110667d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            md2.k4 k4Var = md2.k4.f304092a;
            b32.s1 s1VarB = b32.h.f11556a.b(np2.c.e(this.f110668e.getContext()));
            String str = s1VarB != null ? s1VarB.field_avatarUrl : null;
            if (str == null) {
                str = "";
            }
            this.f110667d = 1;
            obj = k4Var.W(str, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
