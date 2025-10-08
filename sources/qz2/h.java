package qz2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f341198d;

    /* renamed from: e, reason: collision with root package name */
    public int f341199e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f341200f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar, Continuation continuation) {
        super(2, continuation);
        this.f341200f = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f341200f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        h0 h0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f341199e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            h0Var = new h0();
            o0 o0Var = p1.f293216c;
            e eVar = new e(h0Var, null);
            this.f341198d = h0Var;
            this.f341199e = 1;
            if (kotlinx.coroutines.l.g(o0Var, eVar, this) == aVar) {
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
            h0Var = (h0) this.f341198d;
            ResultKt.throwOnFailure(obj);
        }
        o0 o0Var2 = p1.f293214a;
        f3 f3Var = b0.f293133a;
        g gVar = new g(this.f341200f, h0Var, null);
        this.f341198d = null;
        this.f341199e = 2;
        if (kotlinx.coroutines.l.g(f3Var, gVar, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
