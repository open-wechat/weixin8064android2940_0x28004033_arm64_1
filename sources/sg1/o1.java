package sg1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class o1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f355897d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bd0.p1 f355898e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s1 f355899f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(bd0.p1 p1Var, s1 s1Var, Continuation continuation) {
        super(2, continuation);
        this.f355898e = p1Var;
        this.f355899f = s1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o1(this.f355898e, this.f355899f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f355897d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder("[releaseInstance] flutterHolder=");
            bd0.p1 p1Var = this.f355898e;
            sb6.append(p1Var);
            m2.j("MM.Mig.RoamMigrationService", sb6.toString(), null);
            this.f355897d = 1;
            if (p1Var.h(this.f355899f, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
