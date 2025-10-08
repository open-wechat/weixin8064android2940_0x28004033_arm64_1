package hk3;

import di5.p;
import gk.g0;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes10.dex */
public final class h extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f262444d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f262445e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g0 f262446f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(List list, g0 g0Var, Continuation continuation) {
        super(2, continuation);
        this.f262445e = list;
        this.f262446f = g0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f262445e, this.f262446f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f262444d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f262444d = 1;
            if (kotlinx.coroutines.h.a(this.f262445e, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        o0 o0Var = p1.f293214a;
        f3 f3Var = b0.f293133a;
        g gVar = new g(this.f262446f, null);
        this.f262444d = 2;
        if (kotlinx.coroutines.l.g(f3Var, gVar, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
