package com.tencent.mm.plugin.finder.live.viewmodel;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class w0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f111008d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f111009e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(a1 a1Var, Continuation continuation) {
        super(2, continuation);
        this.f111009e = a1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w0(this.f111009e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f111008d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            md2.k4 k4Var = md2.k4.f304092a;
            b32.s1 s1VarB = b32.h.f11556a.b(np2.c.e(this.f111009e.getContext()));
            String str = s1VarB != null ? s1VarB.field_avatarUrl : null;
            if (str == null) {
                str = "";
            }
            this.f111008d = 1;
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
