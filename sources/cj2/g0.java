package cj2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import dz0.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;

/* loaded from: classes2.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f24081d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f24082e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(i1 i1Var, Continuation continuation) {
        super(2, continuation);
        this.f24082e = i1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f24082e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f24081d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            BaseFinderFeed baseFinderFeedA3 = ((to2.r0) d05.u.f207372a.e(w6.class).a(to2.r0.class)).A3(0, j42.y.b(4));
            kotlinx.coroutines.o0 o0Var = p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            f0 f0Var = new f0(baseFinderFeedA3, this.f24082e, null);
            this.f24081d = 1;
            if (kotlinx.coroutines.l.g(f3Var, f0Var, this) == aVar) {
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
