package fm3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f231841d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f231842e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f231843f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f231844g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(String str, v vVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f231842e = str;
        this.f231843f = vVar;
        this.f231844g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f231842e, this.f231843f, this.f231844g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f231841d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            cm3.c cVar = this.f231843f.f231855e;
            this.f231841d = 1;
            tl3.f0 f0Var = tl3.f0.f365501a;
            obj = kotlinx.coroutines.l.g(p1.f293216c, new tl3.d0(cVar, this.f231842e, this.f231844g, null), this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
