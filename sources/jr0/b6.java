package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282469d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zj0.p0 f282470e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(zj0.p0 p0Var, Continuation continuation) {
        super(2, continuation);
        this.f282470e = p0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b6(this.f282470e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282469d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f282469d = 1;
            obj = this.f282470e.F(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchBeauty >> Failed to clear beauty", null);
        }
        return oh5.f0.f319900a;
    }
}
