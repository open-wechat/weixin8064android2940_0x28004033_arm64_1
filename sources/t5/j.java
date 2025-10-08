package t5;

import androidx.work.CoroutineWorker;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f361488d;

    /* renamed from: e */
    public int f361489e;

    /* renamed from: f */
    public final /* synthetic */ u f361490f;

    /* renamed from: g */
    public final /* synthetic */ CoroutineWorker f361491g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(u uVar, CoroutineWorker coroutineWorker, Continuation continuation) {
        super(2, continuation);
        this.f361490f = uVar;
        this.f361491g = coroutineWorker;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f361490f, this.f361491g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j jVar = (j) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        jVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f361489e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f361488d = this.f361490f;
            this.f361489e = 1;
            this.f361491g.getClass();
            throw new IllegalStateException("Not implemented");
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        u uVar = (u) this.f361488d;
        ResultKt.throwOnFailure(obj);
        uVar.f361525d.i(obj);
        return oh5.f0.f319900a;
    }
}
