package qi2;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class e1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ i1 f337308d;

    /* renamed from: e */
    public final /* synthetic */ int f337309e;

    /* renamed from: f */
    public final /* synthetic */ List f337310f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(i1 i1Var, int i16, List list, Continuation continuation) {
        super(2, continuation);
        this.f337308d = i1Var;
        this.f337309e = i16;
        this.f337310f = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e1(this.f337308d, this.f337309e, this.f337310f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e1 e1Var = (e1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        WxRecyclerAdapter wxRecyclerAdapter = this.f337308d.f337339d;
        if (wxRecyclerAdapter == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter.notifyItemRangeInserted(this.f337309e, this.f337310f.size());
        i1 i1Var = this.f337308d;
        l1 l1Var = i1Var.f337338c;
        if (l1Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        l1Var.d().f(true);
        if (!i1Var.f337343h) {
            l1 l1Var2 = i1Var.f337338c;
            if (l1Var2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            l1Var2.d().E(true);
        }
        return oh5.f0.f319900a;
    }
}
