package ir0;

import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ d0 f272164d;

    /* renamed from: e */
    public final /* synthetic */ List f272165e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(d0 d0Var, List list, Continuation continuation) {
        super(2, continuation);
        this.f272164d = d0Var;
        this.f272165e = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x(this.f272164d, this.f272165e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x xVar = (x) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        xVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        d0 d0Var = this.f272164d;
        d0Var.f272092h.setVisibility(0);
        t tVar = d0Var.f272093i;
        tVar.getClass();
        List data = this.f272165e;
        kotlin.jvm.internal.o.g(data, "data");
        ArrayList arrayList = (ArrayList) tVar.f272153g;
        arrayList.clear();
        arrayList.addAll(data);
        tVar.notifyDataSetChanged();
        return oh5.f0.f319900a;
    }
}
