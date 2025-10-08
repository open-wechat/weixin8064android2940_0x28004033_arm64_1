package u01;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;

/* loaded from: classes9.dex */
public final class l0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f368726d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gf5.j f368727e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f368728f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f368729g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(gf5.j jVar, long j16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f368727e = jVar;
        this.f368728f = j16;
        this.f368729g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l0(this.f368727e, this.f368728f, this.f368729g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f368726d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        try {
        } catch (Exception e16) {
            m2.e("MicroMsg.NativeCgi", "error " + this.f368728f + ", " + e16.getMessage(), null);
            kotlinx.coroutines.o0 o0Var = p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            k0 k0Var = new k0(this.f368729g, this.f368728f, e16, null);
            this.f368726d = 2;
            if (kotlinx.coroutines.l.g(f3Var, k0Var, this) == aVar) {
                return aVar;
            }
        }
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k kVar = new k(this.f368727e);
            this.f368726d = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            ma5.g gVarJ = kVar.j();
            gVarJ.K(new j(kVar, rVar));
            rVar.l(new i(gVarJ));
            obj = rVar.i();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                    return f0Var;
                }
                if (i16 == 3) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        gf5.k kVar2 = (gf5.k) obj;
        kotlinx.coroutines.o0 o0Var2 = p1.f293214a;
        f3 f3Var2 = kotlinx.coroutines.internal.b0.f293133a;
        j0 j0Var = new j0(this.f368728f, kVar2, this.f368729g, null);
        this.f368726d = 3;
        return kotlinx.coroutines.l.g(f3Var2, j0Var, this) == aVar ? aVar : f0Var;
    }
}
