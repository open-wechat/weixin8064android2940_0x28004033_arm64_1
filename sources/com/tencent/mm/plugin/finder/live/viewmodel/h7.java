package com.tencent.mm.plugin.finder.live.viewmodel;

import com.tencent.mm.plugin.finder.live.widget.so;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class h7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f110684d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w7 f110685e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h7(w7 w7Var, Continuation continuation) {
        super(2, continuation);
        this.f110685e = w7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h7(this.f110685e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f110684d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            md2.k4 k4Var = md2.k4.f304092a;
            so soVarE3 = this.f110685e.E3();
            String strP3 = soVarE3 != null ? soVarE3.P3() : "";
            this.f110684d = 1;
            obj = k4Var.W(strP3, this);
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
