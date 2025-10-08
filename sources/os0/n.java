package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import ls0.l5;
import ls0.l7;

/* loaded from: classes6.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f321964d;

    /* renamed from: e */
    public Object f321965e;

    /* renamed from: f */
    public Object f321966f;

    /* renamed from: g */
    public int f321967g;

    /* renamed from: h */
    public final /* synthetic */ MaasSdkUIC f321968h;

    /* renamed from: i */
    public final /* synthetic */ ls0.d f321969i;

    /* renamed from: m */
    public final /* synthetic */ v f321970m;

    /* renamed from: n */
    public final /* synthetic */ di5.l f321971n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(MaasSdkUIC maasSdkUIC, ls0.d dVar, v vVar, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f321968h = maasSdkUIC;
        this.f321969i = dVar;
        this.f321970m = vVar;
        this.f321971n = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f321968h, this.f321969i, this.f321970m, this.f321971n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        l7 l7Var;
        v vVar;
        di5.l lVar;
        l7 l7Var2;
        v vVar2;
        di5.l lVar2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f321967g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l7Var = this.f321968h.f65677d;
            if (l7Var != null) {
                ls0.d dVar = this.f321969i;
                vVar = this.f321970m;
                lVar = this.f321971n;
                if (dVar != null) {
                    this.f321964d = vVar;
                    this.f321965e = lVar;
                    this.f321966f = l7Var;
                    this.f321967g = 1;
                    Object objC = ((k0) dVar).c(this);
                    if (objC == aVar) {
                        return aVar;
                    }
                    l7Var2 = l7Var;
                    obj = objC;
                    vVar2 = vVar;
                    lVar2 = lVar;
                }
                vVar.f322057d = new kotlinx.coroutines.a0(null);
                m mVar = new m(vVar, lVar);
                l7Var.getClass();
                l7Var.f299793a.beginClipping(new l5(mVar));
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        l7Var2 = (l7) this.f321966f;
        lVar2 = (di5.l) this.f321965e;
        vVar2 = (v) this.f321964d;
        ResultKt.throwOnFailure(obj);
        l7Var = l7Var2;
        lVar = lVar2;
        vVar = vVar2;
        vVar.f322057d = new kotlinx.coroutines.a0(null);
        m mVar2 = new m(vVar, lVar);
        l7Var.getClass();
        l7Var.f299793a.beginClipping(new l5(mVar2));
        return oh5.f0.f319900a;
    }
}
