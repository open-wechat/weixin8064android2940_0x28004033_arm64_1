package cc2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class s2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f22625d;

    /* renamed from: e */
    public final /* synthetic */ p8 f22626e;

    /* renamed from: f */
    public final /* synthetic */ u2 f22627f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f22628g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(p8 p8Var, u2 u2Var, com.tencent.mm.plugin.finder.view.w2 w2Var, Continuation continuation) {
        super(2, continuation);
        this.f22626e = p8Var;
        this.f22627f = u2Var;
        this.f22628g = w2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s2(this.f22626e, this.f22627f, this.f22628g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((s2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f22625d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.z0) this.f22626e.c(zd2.z0.class)).f444368o;
            r2 r2Var = new r2(this.f22627f, this.f22628g);
            this.f22625d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(r2Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
