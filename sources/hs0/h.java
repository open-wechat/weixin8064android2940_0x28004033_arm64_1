package hs0;

import di5.p;
import j1.u2;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class h extends vh5.l implements p {

    /* renamed from: d */
    public int f264670d;

    /* renamed from: e */
    public final /* synthetic */ List f264671e;

    /* renamed from: f */
    public final /* synthetic */ u2 f264672f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(List list, u2 u2Var, Continuation continuation) {
        super(2, continuation);
        this.f264671e = list;
        this.f264672f = u2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f264671e, this.f264672f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f264670d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o0 o0Var = p1.f293216c;
            g gVar = new g(this.f264671e, this.f264672f, null);
            this.f264670d = 1;
            if (kotlinx.coroutines.l.g(o0Var, gVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
