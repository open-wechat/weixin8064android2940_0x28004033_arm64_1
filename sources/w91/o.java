package w91;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f389896d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f389897e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f389898f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f389897e = pVar;
        this.f389898f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f389897e, this.f389898f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        p pVar = this.f389897e;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f389896d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                pVar.a();
                m2.j("MagicAdMiniProgramInstaller", "prepare on thread " + Thread.currentThread().getName() + ", cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms", null);
            } catch (Exception e16) {
                m2.e("MagicAdMiniProgramInstaller", "appId[" + pVar.f389899a + "], exception in prepare()", e16);
            }
            o0 o0Var = p1.f293214a;
            f3 f3Var = b0.f293133a;
            n nVar = new n(pVar, this.f389898f, null);
            this.f389896d = 1;
            if (kotlinx.coroutines.l.g(f3Var, nVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
