package nd2;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import nt0.kc;
import qb2.h4;
import wq4.l52;
import wq4.x60;
import y62.cw;

/* loaded from: classes3.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f310108d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f310109e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h4 f310110f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ cw f310111g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(s0 s0Var, h4 h4Var, cw cwVar, Continuation continuation) {
        super(2, continuation);
        this.f310109e = s0Var;
        this.f310110f = h4Var;
        this.f310111g = cwVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(this.f310109e, this.f310110f, this.f310111g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        List<xd2.k> list;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f310108d;
        if (i16 != 0 && i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        do {
            s0 s0Var = this.f310109e;
            boolean z16 = !s0Var.f310228d.isEmpty();
            cw cwVar = this.f310111g;
            if (!z16) {
                cwVar.f430419u = false;
                return oh5.f0.f319900a;
            }
            x60 x60Var = (x60) ph5.h0.B(s0Var.f310228d);
            h4 h4Var = this.f310110f;
            if (h4Var != null && (list = h4Var.f334439f) != null) {
                for (xd2.k kVar : list) {
                    kVar.f422677g = 12345L;
                    kVar.f422676f = x60Var;
                }
            }
            if (h4Var != null) {
                l52 l52Var = new l52();
                l52Var.set(4, Long.valueOf(kc.e()));
                h4Var.f334444k = l52Var;
            }
            cwVar.P3(h4Var);
            this.f310108d = 1;
        } while (kotlinx.coroutines.j1.b(5000L, this) != aVar);
        return aVar;
    }
}
