package js;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.m2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f283311d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m2 f283312e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m2 f283313f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a0 f283314g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(m2 m2Var, m2 m2Var2, a0 a0Var, Continuation continuation) {
        super(2, continuation);
        this.f283312e = m2Var;
        this.f283313f = m2Var2;
        this.f283314g = a0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f283312e, this.f283313f, this.f283314g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f283311d;
        if (i16 != 0) {
            if (i16 == 1) {
                ResultKt.throwOnFailure(obj);
                throw new oh5.d();
            }
            if (i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new oh5.d();
        }
        ResultKt.throwOnFailure(obj);
        a0 a0Var = this.f283314g;
        m2 m2Var = this.f283312e;
        if (m2Var != null) {
            h hVar = new h(a0Var);
            this.f283311d = 1;
            if (m2Var.a(hVar, this) == aVar) {
                return aVar;
            }
            throw new oh5.d();
        }
        m2 m2Var2 = this.f283313f;
        if (m2Var2 == null) {
            return f0.f319900a;
        }
        i iVar = new i(a0Var);
        this.f283311d = 2;
        if (m2Var2.a(iVar, this) == aVar) {
            return aVar;
        }
        throw new oh5.d();
    }
}
