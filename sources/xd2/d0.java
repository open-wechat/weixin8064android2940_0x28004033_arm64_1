package xd2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f422647d;

    /* renamed from: e */
    public final /* synthetic */ List f422648e;

    /* renamed from: f */
    public final /* synthetic */ ArrayList f422649f;

    /* renamed from: g */
    public final /* synthetic */ f0 f422650g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(List list, ArrayList arrayList, f0 f0Var, Continuation continuation) {
        super(2, continuation);
        this.f422648e = list;
        this.f422649f = arrayList;
        this.f422650g = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        d0 d0Var = new d0(this.f422648e, this.f422649f, this.f422650g, continuation);
        d0Var.f422647d = obj;
        return d0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d0 d0Var = (d0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        d0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        x0 x0Var = (x0) this.f422647d;
        Iterator it = this.f422648e.iterator();
        while (it.hasNext()) {
            kotlinx.coroutines.l.d(x0Var, null, null, new c0(this.f422649f, this.f422650g, (com.tencent.mm.modelbase.i) it.next(), null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
