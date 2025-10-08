package jr0;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class l6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282695d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282696e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zj0.p0 f282697f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6(z7 z7Var, zj0.p0 p0Var, Continuation continuation) {
        super(2, continuation);
        this.f282696e = z7Var;
        this.f282697f = p0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l6(this.f282696e, this.f282697f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282695d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            n nVar = n.f282741g;
            ReentrantLock reentrantLock = z7.P1;
            z7 z7Var = this.f282696e;
            z7Var.Z(nVar);
            z7Var.X = nVar;
            this.f282695d = 1;
            obj = this.f282697f.y0(this);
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
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchFaceEffect >> clearFaceEffect error", null);
        }
        return oh5.f0.f319900a;
    }
}
