package u75;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f371159d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a85.r f371160e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f371161f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f371162g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ v f371163h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(a85.r rVar, int i16, boolean z16, v vVar, Continuation continuation) {
        super(2, continuation);
        this.f371160e = rVar;
        this.f371161f = i16;
        this.f371162g = z16;
        this.f371163h = vVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f371160e, this.f371161f, this.f371162g, this.f371163h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((s) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f371159d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.e3 e3VarB = kotlinx.coroutines.flow.l.b(((a85.m) this.f371160e).f1613d);
            r rVar = new r(this.f371161f, this.f371162g, this.f371163h);
            this.f371159d = 1;
            if (((kotlinx.coroutines.flow.k2) e3VarB).a(rVar, this) == aVar) {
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
