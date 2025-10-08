package wk2;

import com.tencent.mm.plugin.finder.shopping.view.FinderLiveCartEduAnimView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.n15;

/* loaded from: classes3.dex */
public final class e2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f392866d;

    /* renamed from: e */
    public final /* synthetic */ b4 f392867e;

    /* renamed from: f */
    public final /* synthetic */ qd2.m0 f392868f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(b4 b4Var, qd2.m0 m0Var, Continuation continuation) {
        super(2, continuation);
        this.f392867e = b4Var;
        this.f392868f = m0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e2(this.f392867e, this.f392868f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f392866d;
        b4 b4Var = this.f392867e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f392866d = 1;
            if (kotlinx.coroutines.j1.b(500L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                b4Var.v().setVisibility(8);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_CART_EDU_SHOWN_BOOLEAN_SYNC, Boolean.TRUE);
        b4Var.v().setVisibility(0);
        FinderLiveCartEduAnimView finderLiveCartEduAnimViewV = b4Var.v();
        n15 n15Var = (n15) this.f392868f.f335606v.getCustom(74);
        boolean z16 = n15Var != null && n15Var.getInteger(4) == 1;
        this.f392866d = 2;
        if (finderLiveCartEduAnimViewV.b(z16, this) == aVar) {
            return aVar;
        }
        b4Var.v().setVisibility(8);
        return oh5.f0.f319900a;
    }
}
