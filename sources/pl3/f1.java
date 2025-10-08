package pl3;

import com.tencent.mm.vfs.w6;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class f1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ g1 f328194d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(g1 g1Var, Continuation continuation) {
        super(2, continuation);
        this.f328194d = g1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f1(this.f328194d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f1 f1Var = (f1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        f1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        v1 v1Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        g1 g1Var = this.f328194d;
        ft4.f fVarD3 = g1Var.D3();
        if (fVarD3 != null && (v1Var = (v1) fVarD3.getState()) != null) {
            Iterable iterableT = w6.t(v1Var.f328322f, false);
            List listQ0 = iterableT != null ? ph5.n0.Q0(iterableT) : ph5.p0.f327427d;
            ft4.f fVarD32 = g1Var.D3();
            if (fVarD32 != null) {
                fVarD32.v(new h1(listQ0));
            }
        }
        return oh5.f0.f319900a;
    }
}
