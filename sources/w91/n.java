package w91;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f389894d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f389895e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f389894d = pVar;
        this.f389895e = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f389894d, this.f389895e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n nVar = (n) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        nVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            di5.a aVar2 = this.f389895e;
            long jCurrentTimeMillis = System.currentTimeMillis();
            aVar2.invoke();
            m2.j("MagicAdMiniProgramInstaller", "onPrepareFinished on thread " + Thread.currentThread().getName() + ", cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms", null);
        } catch (Exception e16) {
            m2.e("MagicAdMiniProgramInstaller", "appId[" + this.f389894d.f389899a + "], exception in onPrepareFinished()", e16);
        }
        return f0.f319900a;
    }
}
