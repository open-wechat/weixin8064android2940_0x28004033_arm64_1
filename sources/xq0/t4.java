package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class t4 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f426740d;

    /* renamed from: e */
    public final /* synthetic */ ShootComposingPluginLayout f426741e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f426741e = shootComposingPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t4(this.f426741e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426740d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingPluginLayout", "status change >> clear music", null);
            jr0.z7 z7Var = this.f426741e.f65472v;
            this.f426740d = 1;
            ReentrantLock reentrantLock = jr0.z7.P1;
            if (z7Var.n(true, this) == aVar) {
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
