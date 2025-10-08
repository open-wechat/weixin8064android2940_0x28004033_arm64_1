package c1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f19005d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f19006e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z1.g f19007f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r rVar, z1.g gVar, Continuation continuation) {
        super(2, continuation);
        this.f19006e = rVar;
        this.f19007f = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f19006e, this.f19007f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f19005d;
        f0 f0Var = f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m mVar = this.f19006e.f19014g;
            if (mVar == null) {
                kotlin.jvm.internal.o.o("responder");
                throw null;
            }
            this.f19005d = 1;
            x0.h hVar = (x0.h) mVar;
            z1.g localRect = this.f19007f;
            kotlin.jvm.internal.o.g(localRect, "localRect");
            i3.q qVar = hVar.f418744m;
            if (qVar == null) {
                throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.".toString());
            }
            Object objB = hVar.b(localRect, hVar.a(localRect, qVar.f266512a), this);
            if (objB != aVar) {
                objB = f0Var;
            }
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
