package d35;

import com.tencent.mm.ui.mvvm.list.SelectContactMvvmList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class c2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f207827d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SelectContactMvvmList f207828e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l2 f207829f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x25.g0 f207830g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(SelectContactMvvmList selectContactMvvmList, l2 l2Var, x25.g0 g0Var, Continuation continuation) {
        super(2, continuation);
        this.f207828e = selectContactMvvmList;
        this.f207829f = l2Var;
        this.f207830g = g0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c2(this.f207828e, this.f207829f, this.f207830g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((c2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f207827d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.m2 m2Var = this.f207828e.f143246v;
            b2 b2Var = new b2(this.f207829f, this.f207830g);
            this.f207827d = 1;
            kotlinx.coroutines.flow.p2 p2Var = (kotlinx.coroutines.flow.p2) m2Var;
            p2Var.getClass();
            if (kotlinx.coroutines.flow.p2.k(p2Var, b2Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
