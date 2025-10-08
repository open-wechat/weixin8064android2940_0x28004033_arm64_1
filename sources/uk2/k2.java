package uk2;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import pp2.f5;
import wq4.vi2;

/* loaded from: classes3.dex */
public final class k2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f373774d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vi2 f373775e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(vi2 vi2Var, Continuation continuation) {
        super(2, continuation);
        this.f373775e = vi2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k2(this.f373775e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f373774d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bv4.m mVarC = bv4.n0.c(f5.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            vi2 vi2Var = this.f373775e;
            this.f373774d = 1;
            if (f5.Dd((f5) mVarC, context, vi2Var, null, null, false, false, this, 60, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        md2.w wVar = md2.w.f304256a;
        vi2 vi2Var2 = this.f373775e;
        wVar.i(vi2Var2, "share_commodity", md2.w.d(wVar, vi2Var2, null, null, null, null, 30, null));
        return oh5.f0.f319900a;
    }
}
