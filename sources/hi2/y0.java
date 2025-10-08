package hi2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import sf2.j5;

/* loaded from: classes2.dex */
public final class y0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f261906d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f261907e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j5 f261908f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f261909g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f261910h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ a1 f261911i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(int i16, j5 j5Var, Object obj, boolean z16, a1 a1Var, Continuation continuation) {
        super(2, continuation);
        this.f261907e = i16;
        this.f261908f = j5Var;
        this.f261909g = obj;
        this.f261910h = z16;
        this.f261911i = a1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y0(this.f261907e, this.f261908f, this.f261909g, this.f261910h, this.f261911i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f261906d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            a2 a2Var = new a2(this.f261907e, -1L, this.f261908f, this.f261909g, this.f261910h);
            this.f261906d = 1;
            if (this.f261911i.G3(a2Var, this) == aVar) {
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
