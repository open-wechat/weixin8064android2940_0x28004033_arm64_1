package ba2;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class q0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f13837d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f13838e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(w0 w0Var, List list, Continuation continuation) {
        super(2, continuation);
        this.f13837d = w0Var;
        this.f13838e = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q0(this.f13837d, this.f13838e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q0 q0Var = (q0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        q0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        w0 w0Var = this.f13837d;
        w0Var.f13884n.clear();
        w0Var.f13884n.addAll(this.f13838e);
        WxRecyclerAdapter wxRecyclerAdapter = w0Var.f13886p;
        if (wxRecyclerAdapter == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter.notifyDataSetChanged();
        v72.t0 t0Var = w0Var.f13883m;
        if (t0Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        t0Var.f379951c.setVisibility(8);
        v72.t0 t0Var2 = w0Var.f13883m;
        if (t0Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        t0Var2.f379952d.setVisibility(0);
        v72.t0 t0Var3 = w0Var.f13883m;
        if (t0Var3 != null) {
            t0Var3.f379950b.setVisibility(8);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("uiBinding");
        throw null;
    }
}
