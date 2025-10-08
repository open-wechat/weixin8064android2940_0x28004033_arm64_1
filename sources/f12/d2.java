package f12;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class d2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f225475d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j2 f225476e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(ArrayList arrayList, j2 j2Var, Continuation continuation) {
        super(2, continuation);
        this.f225475d = arrayList;
        this.f225476e = j2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d2(this.f225475d, this.f225476e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d2 d2Var = (d2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        d2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        j2 j2Var = this.f225476e;
        this.f225475d.addAll(j2Var.f225527f);
        j2Var.f225527f.clear();
        return oh5.f0.f319900a;
    }
}
