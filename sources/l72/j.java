package l72;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import zk5.y0;

/* loaded from: classes3.dex */
public final class j extends vh5.l implements p {

    /* renamed from: d */
    public int f296376d;

    /* renamed from: e */
    public final /* synthetic */ k f296377e;

    /* renamed from: f */
    public final /* synthetic */ a f296378f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, a aVar, Continuation continuation) {
        super(2, continuation);
        this.f296377e = kVar;
        this.f296378f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f296377e, this.f296378f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f296376d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y0 y0Var = this.f296377e.f296380n;
            if (y0Var != null) {
                if (!(!((zk5.o) y0Var).k())) {
                    y0Var = null;
                }
                if (y0Var != null) {
                    this.f296376d = 1;
                    if (((zk5.o) y0Var).p(this.f296378f, this) == aVar) {
                        return aVar;
                    }
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
