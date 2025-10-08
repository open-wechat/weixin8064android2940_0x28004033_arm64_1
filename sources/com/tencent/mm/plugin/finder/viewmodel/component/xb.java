package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class xb extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f128281d;

    /* renamed from: e */
    public final /* synthetic */ ac f128282e;

    /* renamed from: f */
    public final /* synthetic */ String f128283f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb(ac acVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f128282e = acVar;
        this.f128283f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new xb(this.f128282e, this.f128283f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((xb) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f128281d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            zk5.y0 y0Var = this.f128282e.f125739a;
            oh5.l lVar = new oh5.l(Boolean.FALSE, this.f128283f);
            this.f128281d = 1;
            if (((zk5.o) y0Var).p(lVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
