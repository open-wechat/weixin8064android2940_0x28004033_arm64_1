package sz2;

import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class r1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f359960d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.h2 f359961e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f359962f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u1 f359963g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ x25.x f359964h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(kotlinx.coroutines.flow.h2 h2Var, HashMap map, u1 u1Var, x25.x xVar, Continuation continuation) {
        super(2, continuation);
        this.f359961e = h2Var;
        this.f359962f = map;
        this.f359963g = u1Var;
        this.f359964h = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r1(this.f359961e, this.f359962f, this.f359963g, this.f359964h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((r1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f359960d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q1 q1Var = new q1(this.f359962f, this.f359963g, this.f359964h);
            this.f359960d = 1;
            if (this.f359961e.a(q1Var, this) == aVar) {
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
