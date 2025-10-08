package rq2;

import com.tencent.matrix.lifecycle.owners.ProcessDeepBackgroundOwner;
import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes11.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f348564d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f348565e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(o oVar, Continuation continuation) {
        super(2, continuation);
        this.f348565e = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f348565e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348564d;
        o oVar = this.f348565e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j(oVar.f348591j, "auto destroy engineGroup, isActive:" + oVar.f348582a.f14404k + " refCount:" + oVar.f348582a.g(), null);
            bd0.q qVar = oVar.f348582a;
            if (qVar.f14404k && qVar.g() == 0) {
                if (oVar.f348589h != null) {
                    synchronized (oVar.f348594m) {
                        de5.c cVar = oVar.f348593l;
                        if (cVar != null) {
                            cVar.cancel(false);
                            oVar.f348593l = null;
                        }
                    }
                }
                f0 f0Var = oVar.f348589h;
                if (f0Var != null) {
                    f0Var.b(new c0(f0Var));
                }
                bd0.q qVar2 = oVar.f348582a;
                this.f348564d = 1;
                if (qVar2.d(this) == aVar) {
                    return aVar;
                }
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!oVar.f348582a.f14404k) {
            m2.j(oVar.f348591j, "destroyEngineGroup: will callback " + oVar.f348582a, null);
            oVar.f348590i.invoke(oVar.f348582a);
            ProcessExplicitBackgroundOwner.INSTANCE.removeLifecycleCallback(oVar.f348598q);
            ProcessDeepBackgroundOwner.INSTANCE.removeLifecycleCallback(oVar.f348599r);
        }
        f0 f0Var2 = oVar.f348589h;
        if (f0Var2 != null) {
            g0 releaseType = oVar.f348596o;
            kotlin.jvm.internal.o.g(releaseType, "releaseType");
            f0Var2.b(new z(f0Var2, releaseType));
        }
        return oh5.f0.f319900a;
    }
}
