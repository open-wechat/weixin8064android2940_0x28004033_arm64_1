package l32;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes2.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f295542d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f295543e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f295544f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(i0 i0Var, int i16, List list, Continuation continuation) {
        super(2, continuation);
        this.f295542d = i0Var;
        this.f295543e = i16;
        this.f295544f = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e0(this.f295542d, this.f295543e, this.f295544f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e0 e0Var = (e0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        WxRecyclerAdapter wxRecyclerAdapter = this.f295542d.f295557d;
        if (wxRecyclerAdapter == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter.notifyItemRangeInserted(this.f295543e, this.f295544f.size());
        i0 i0Var = this.f295542d;
        l0 l0Var = i0Var.f295556c;
        if (l0Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        l0Var.d().f(true);
        if (!i0Var.f295561h) {
            l0 l0Var2 = i0Var.f295556c;
            if (l0Var2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            l0Var2.d().E(true);
        }
        return oh5.f0.f319900a;
    }
}
