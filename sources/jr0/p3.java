package jr0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class p3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ z7 f282820d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282820d = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p3(this.f282820d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int iOrdinal = this.f282820d.f283111s.ordinal();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (iOrdinal != 0 && iOrdinal != 1) {
            switch (iOrdinal) {
                case 14:
                case 15:
                case 16:
                case 17:
                    break;
                default:
                    zj0.p0 p0Var = this.f282820d.H;
                    if (p0Var != null) {
                        p0Var.D0();
                        break;
                    }
                    break;
            }
            return f0Var;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "notifyAigcTaskCompleted >> but state is " + this.f282820d.f283111s, null);
        return f0Var;
    }
}
