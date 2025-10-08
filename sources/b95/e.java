package b95;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.flow.k2;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f13569d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d95.q f13570e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f13571f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j f13572g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(d95.q qVar, int i16, j jVar, Continuation continuation) {
        super(2, continuation);
        this.f13570e = qVar;
        this.f13571f = i16;
        this.f13572g = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f13570e, this.f13571f, this.f13572g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f13569d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            e3 e3VarB = kotlinx.coroutines.flow.l.b(((d95.l) this.f13570e).f209331d);
            d dVar = new d(this.f13571f, this.f13572g);
            this.f13569d = 1;
            if (((k2) e3VarB).a(dVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
