package kb2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import tw4.u7;

/* loaded from: classes.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f288140d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f288141e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b0 f288142f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(m82.h hVar, Continuation continuation, boolean z16, b0 b0Var) {
        super(2, continuation);
        this.f288140d = hVar;
        this.f288141e = z16;
        this.f288142f = b0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f288140d, continuation, this.f288141e, this.f288142f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t tVar = (t) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        tVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ch0.j jVar = ((m82.a) ((m82.b) this.f288140d).f303333b).f303331a;
        if (jVar != null && this.f288141e) {
            u7.h(this.f288142f.f3734d.getContext(), "\u64cd\u4f5c\u5931\u8d25: " + jVar.f23798f);
        }
        return f0.f319900a;
    }
}
