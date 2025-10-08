package f1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class m3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f225189d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0.d f225190e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(v0.d dVar, Continuation continuation) {
        super(2, continuation);
        this.f225190e = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m3(this.f225190e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f225189d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            v0.d dVar = this.f225190e;
            Float f16 = new Float(0.0f);
            float f17 = q3.f225257a;
            v0.o0 o0VarA = v0.p.a(v0.p.b(p3.f225238d), null, 0L, 6, null);
            this.f225189d = 1;
            if (v0.d.b(dVar, f16, o0VarA, null, null, this, 12, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
