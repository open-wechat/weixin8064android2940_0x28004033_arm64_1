package uk2;

import android.content.Context;
import com.tencent.mm.feature.finder.live.z5;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class g extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public int f373682d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f373683e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h1 h1Var, Continuation continuation) {
        super(1, continuation);
        this.f373683e = h1Var;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new g(this.f373683e, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((g) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f373682d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            z5 z5Var = (z5) bv4.n0.c(z5.class);
            h1 h1Var = this.f373683e;
            Context context = h1Var.f373696d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            tb2.e eVar = h1Var.f373698f;
            this.f373682d = 1;
            obj = z5Var.ma(context, 0L, eVar, 1, true, false, this);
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
