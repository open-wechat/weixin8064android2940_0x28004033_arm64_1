package lp0;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import lo0.k;
import oh5.f0;
import vh5.l;

/* loaded from: classes6.dex */
public final class c extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f299019d;

    /* renamed from: e, reason: collision with root package name */
    public int f299020e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f299021f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar, Continuation continuation) {
        super(2, continuation);
        this.f299021f = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f299021f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        f fVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299020e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            gp0.b bVar = gp0.b.f255099d;
            f fVar2 = this.f299021f;
            this.f299019d = fVar2;
            this.f299020e = 1;
            obj = f.a(fVar2, bVar, this);
            if (obj == aVar) {
                return aVar;
            }
            fVar = fVar2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fVar = (f) this.f299019d;
            ResultKt.throwOnFailure(obj);
        }
        k kVar = (k) obj;
        fVar.getClass();
        if (kVar.f298892a == 5) {
            fVar.f299028c.setValue(kVar.f298893b);
        }
        return f0.f319900a;
    }
}
