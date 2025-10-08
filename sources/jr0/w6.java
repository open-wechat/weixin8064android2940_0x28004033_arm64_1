package jr0;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class w6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f283003d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f283004e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zj0.p0 f283005f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w6(z7 z7Var, zj0.p0 p0Var, Continuation continuation) {
        super(2, continuation);
        this.f283004e = z7Var;
        this.f283005f = p0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w6(this.f283004e, this.f283005f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f283003d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            n nVar = n.f282740f;
            ReentrantLock reentrantLock = z7.P1;
            z7 z7Var = this.f283004e;
            z7Var.Z(nVar);
            z7Var.X = nVar;
            this.f283003d = 1;
            obj = this.f283005f.y0(this);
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
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchMakeup >> clearMakeup error", null);
        }
        return oh5.f0.f319900a;
    }
}
