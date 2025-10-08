package az0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;
import yo.u0;

/* loaded from: classes10.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f10385d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f10386e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f10387f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, Continuation continuation) {
        super(2, continuation);
        this.f10387f = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        b bVar = new b(this.f10387f, continuation);
        bVar.f10386e = obj;
        return bVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f10385d;
        f0 f0Var = f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f10386e;
            oo.b bVar = oo.b.f321161a;
            c cVar = this.f10387f;
            bz0.c cVar2 = cVar.f10388f;
            if (cVar2 == null) {
                kotlin.jvm.internal.o.o("sourceConfig");
                throw null;
            }
            Long l16 = cVar2.f18684d;
            kotlin.jvm.internal.o.f(l16, "getMediaId(...)");
            long jLongValue = l16.longValue();
            bz0.c cVar3 = cVar.f10388f;
            if (cVar3 == null) {
                kotlin.jvm.internal.o.o("sourceConfig");
                throw null;
            }
            String str = cVar3.f18683c;
            kotlin.jvm.internal.o.f(str, "getVideoPath(...)");
            bz0.c cVar4 = cVar.f10388f;
            if (cVar4 == null) {
                kotlin.jvm.internal.o.o("sourceConfig");
                throw null;
            }
            String str2 = cVar4.f18681a;
            kotlin.jvm.internal.o.f(str2, "getThumbPath(...)");
            u0 u0VarB = bVar.b(jLongValue, str, str2);
            if (!y0.h(x0Var)) {
                cVar.g("prepared get data finish but job is cancel");
                return f0Var;
            }
            o0 o0Var = p1.f293214a;
            f3 f3Var = b0.f293133a;
            a aVar2 = new a(cVar, u0VarB, null);
            this.f10385d = 1;
            if (kotlinx.coroutines.l.g(f3Var, aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
