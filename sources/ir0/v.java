package ir0;

import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f272159d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f272160e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(d0 d0Var, List list, Continuation continuation) {
        super(2, continuation);
        this.f272159d = d0Var;
        this.f272160e = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f272159d, this.f272160e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v vVar = (v) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        vVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        d0 d0Var = this.f272159d;
        d0Var.f272091g.setVisibility(8);
        d0Var.f272092h.setVisibility(0);
        t tVar = d0Var.f272093i;
        hi3.q tab = d0Var.f272089e;
        tVar.getClass();
        kotlin.jvm.internal.o.g(tab, "tab");
        List data = this.f272160e;
        kotlin.jvm.internal.o.g(data, "data");
        tVar.f272155i = tab;
        ArrayList arrayList = (ArrayList) tVar.f272153g;
        arrayList.clear();
        arrayList.addAll(data);
        tVar.notifyDataSetChanged();
        d0Var.getClass();
        z zVar = new z(d0Var);
        t tVar2 = d0Var.f272093i;
        tVar2.getClass();
        tVar2.f272156m = zVar;
        return oh5.f0.f319900a;
    }
}
