package wr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f416740d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f416741e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.p f416742f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f416742f = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        j jVar = new j(this.f416742f, continuation);
        jVar.f416741e = obj;
        return jVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f416740d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f416741e;
            this.f416740d = 1;
            if (this.f416742f.invoke(x0Var, this) == aVar) {
                return aVar;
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
