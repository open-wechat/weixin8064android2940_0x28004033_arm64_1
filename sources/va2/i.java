package va2;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.m21;

/* loaded from: classes3.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f380577d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m21 f380578e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(p pVar, m21 m21Var, Continuation continuation) {
        super(2, continuation);
        this.f380577d = pVar;
        this.f380578e = m21Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f380577d, this.f380578e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i iVar = (i) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        iVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        p pVar = this.f380577d;
        pVar.f380600f.clear();
        ArrayList arrayList = pVar.f380600f;
        ArrayList arrayList2 = new ArrayList();
        m21 m21Var = this.f380578e;
        arrayList2.addAll(m21Var.getList(1));
        arrayList.addAll(arrayList2);
        p.a(pVar, pVar.f380600f, m21Var);
        return oh5.f0.f319900a;
    }
}
