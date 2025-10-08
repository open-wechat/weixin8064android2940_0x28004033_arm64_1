package u75;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f370919d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a85.r f370920e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f370921f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j f370922g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(a85.r rVar, int i16, j jVar, Continuation continuation) {
        super(2, continuation);
        this.f370920e = rVar;
        this.f370921f = i16;
        this.f370922g = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f370920e, this.f370921f, this.f370922g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((e) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f370919d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.e3 e3VarB = kotlinx.coroutines.flow.l.b(((a85.m) this.f370920e).f1613d);
            d dVar = new d(this.f370921f, this.f370922g);
            this.f370919d = 1;
            if (((kotlinx.coroutines.flow.k2) e3VarB).a(dVar, this) == aVar) {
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
