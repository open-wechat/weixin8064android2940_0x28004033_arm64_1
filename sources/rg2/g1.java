package rg2;

import com.tencent.mm.plugin.finder.nest.FinderParentRecyclerView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class g1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f345702d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z1 f345703e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(z1 z1Var, Continuation continuation) {
        super(2, continuation);
        this.f345703e = z1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g1(this.f345703e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f345702d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f345702d = 1;
            if (kotlinx.coroutines.j1.b(50L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        z1 z1Var = this.f345703e;
        tg2.m mVar = z1Var.f345896t;
        if (mVar != null) {
            FinderParentRecyclerView finderParentRecyclerView = z1Var.f345881j;
            if (finderParentRecyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            mVar.a(finderParentRecyclerView);
        }
        return oh5.f0.f319900a;
    }
}
