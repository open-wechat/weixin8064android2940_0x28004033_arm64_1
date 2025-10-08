package com.tencent.mm.plugin.finder.megavideo.topstory.flow;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.pr2;

/* loaded from: classes2.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f114072d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f114073e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pr2 f114074f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(u uVar, pr2 pr2Var, Continuation continuation) {
        super(2, continuation);
        this.f114073e = uVar;
        this.f114074f = pr2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f114073e, this.f114074f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f114072d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            we2.k kVar = we2.l.f391354a;
            u uVar = this.f114073e;
            String tag = uVar.getTAG();
            pr2 pr2Var = this.f114074f;
            c65.c cVar = uVar.f114092d;
            this.f114072d = 1;
            obj = we2.k.b(kVar, tag, pr2Var, cVar, 0L, null, this, 24, null);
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
