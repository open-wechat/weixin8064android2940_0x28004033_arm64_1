package b35;

import java.util.HashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;

/* loaded from: classes.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f11752d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h2 f11753e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f11754f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r0 f11755g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f11756h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h2 f11757i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(h2 h2Var, HashMap map, r0 r0Var, List list, h2 h2Var2, Continuation continuation) {
        super(2, continuation);
        this.f11753e = h2Var;
        this.f11754f = map;
        this.f11755g = r0Var;
        this.f11756h = list;
        this.f11757i = h2Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j0(this.f11753e, this.f11754f, this.f11755g, this.f11756h, this.f11757i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((j0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f11752d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            i0 i0Var = new i0(this.f11754f, this.f11755g, this.f11756h, this.f11757i);
            this.f11752d = 1;
            if (this.f11753e.a(i0Var, this) == aVar) {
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
