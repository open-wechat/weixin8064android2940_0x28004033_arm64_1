package nd2;

import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.jo1;

/* loaded from: classes.dex */
public final class j2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f310185d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.view.k0 f310186e;

    /* renamed from: f */
    public final /* synthetic */ Map.Entry f310187f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(com.tencent.mm.plugin.finder.live.view.k0 k0Var, Map.Entry entry, Continuation continuation) {
        super(2, continuation);
        this.f310186e = k0Var;
        this.f310187f = entry;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j2(this.f310186e, this.f310187f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f310185d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y62.m1 m1Var = (y62.m1) this.f310186e.getController(y62.m1.class);
            if (m1Var != null) {
                jo1 jo1VarE1 = ((z52.h) this.f310187f.getValue()).e1();
                this.f310185d = 1;
                if (m1Var.P3(jo1VarE1, 100, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
