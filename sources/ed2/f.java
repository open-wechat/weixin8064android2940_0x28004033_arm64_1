package ed2;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import m82.i;
import oh5.f0;
import vh5.l;
import wq4.a21;
import wq4.jp1;

/* loaded from: classes.dex */
public final class f extends l implements p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f220504d;

    /* renamed from: e */
    public final /* synthetic */ h0 f220505e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(m82.h hVar, Continuation continuation, h0 h0Var) {
        super(2, continuation);
        this.f220504d = hVar;
        this.f220505e = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f220504d, continuation, this.f220505e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f fVar = (f) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        fVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f220505e.f292782d = (jp1) ((a21) ((i) this.f220504d).f303345b).getCustom(1);
        return f0.f319900a;
    }
}
