package jr0;

import com.tencent.maas.moviecomposing.segments.GeographicInfo;
import com.tencent.mm.modelgeo.Addr;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class j5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282653d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282654e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Addr f282655f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(z7 z7Var, Addr addr, Continuation continuation) {
        super(2, continuation);
        this.f282654e = z7Var;
        this.f282655f = addr;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j5(this.f282654e, this.f282655f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282653d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.f282654e.f283111s != v.f282944f) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "setLocationInfo >> but state is " + this.f282654e.f283111s, null);
                return f0Var;
            }
            zj0.p0 p0Var = this.f282654e.H;
            if (p0Var != null) {
                GeographicInfo geographicInfoA = er0.a.a(this.f282655f);
                this.f282653d = 1;
                obj = p0Var.G0(geographicInfoA, this);
                if (obj == aVar) {
                    return aVar;
                }
            }
            return f0Var;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return f0Var;
    }
}
