package b95;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.flow.k2;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f13627d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d95.q f13628e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f13629f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f13630g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ v f13631h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(d95.q qVar, int i16, boolean z16, v vVar, Continuation continuation) {
        super(2, continuation);
        this.f13628e = qVar;
        this.f13629f = i16;
        this.f13630g = z16;
        this.f13631h = vVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f13628e, this.f13629f, this.f13630g, this.f13631h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((s) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f13627d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            e3 e3VarB = kotlinx.coroutines.flow.l.b(((d95.l) this.f13628e).f209331d);
            r rVar = new r(this.f13629f, this.f13630g, this.f13631h);
            this.f13627d = 1;
            if (((k2) e3VarB).a(rVar, this) == aVar) {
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
