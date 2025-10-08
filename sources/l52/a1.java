package l52;

import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.km2;

/* loaded from: classes.dex */
public final class a1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderObject f295859d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(FinderObject finderObject, Continuation continuation) {
        super(2, continuation);
        this.f295859d = finderObject;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a1(this.f295859d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a1 a1Var = (a1) create((km2) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j("FinderVideoPassive", "delete see later success", null);
        ah0.v.V(new z0(this.f295859d));
        return oh5.f0.f319900a;
    }
}
