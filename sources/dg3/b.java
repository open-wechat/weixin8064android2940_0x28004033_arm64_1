package dg3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.x0;
import wq4.kr3;
import wq4.lr3;

/* loaded from: classes4.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f211154d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qb3.c f211155e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f211156f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h2 f211157g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(qb3.c cVar, c cVar2, h2 h2Var, Continuation continuation) {
        super(2, continuation);
        this.f211155e = cVar;
        this.f211156f = cVar2;
        this.f211157g = h2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f211155e, this.f211156f, this.f211157g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f211154d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            qb3.c cVar = this.f211155e;
            qb3.d dVar = new qb3.d(cVar);
            int i17 = cVar.f335199b;
            c cVar2 = this.f211156f;
            cVar2.f211160e = i17 == 0 ? (int) (System.currentTimeMillis() / 1000) : cVar2.f211160e;
            String str = cVar2.f211159d;
            int i18 = cVar2.f211160e;
            kr3 kr3Var = new kr3();
            kr3Var.f403392d = str;
            kr3Var.f403393e = i18;
            kr3Var.f403394f = 10;
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66574a = kr3Var;
            lVar.f66575b = new lr3();
            lVar.f66576c = "/cgi-bin/mmbiz-bin/jsapi-getbizuseuserinforecordlist";
            lVar.f66577d = 1850;
            kotlinx.coroutines.flow.j jVarA = zt0.d.f447376a.a(lVar.a());
            a aVar2 = new a(dVar, cVar2, this.f211157g);
            this.f211154d = 1;
            if (((kotlinx.coroutines.flow.r) jVarA).a(aVar2, this) == aVar) {
                return aVar;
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
