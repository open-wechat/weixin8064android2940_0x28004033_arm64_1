package hi2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class p0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f261868d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f261869e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(a1 a1Var, Continuation continuation) {
        super(2, continuation);
        this.f261869e = a1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p0(this.f261869e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f261868d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            a1 a1Var = this.f261869e;
            a0 a0Var = a1Var.f261760i;
            if (a0Var != null) {
                o0 o0Var = new o0(a1Var, a0Var, null);
                this.f261868d = 1;
                obj = a1.A3(a1Var, o0Var, this);
                if (obj == aVar) {
                    return aVar;
                }
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        m2.j("Finder.NewLoader", "loadMore cost:" + ((Number) obj).longValue(), null);
        return oh5.f0.f319900a;
    }
}
