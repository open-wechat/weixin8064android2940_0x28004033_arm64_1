package com.tencent.mm.ui.chatting.gallery;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f188848d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w9 f188849e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ga f188850f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c9(w9 w9Var, ga gaVar, Continuation continuation) {
        super(2, continuation);
        this.f188849e = w9Var;
        this.f188850f = gaVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c9(this.f188849e, this.f188850f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f188848d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f188848d = 1;
            if (kotlinx.coroutines.j1.b(100L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f188849e.L(this.f188850f, true);
        return oh5.f0.f319900a;
    }
}
