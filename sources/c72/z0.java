package c72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import pp2.b5;
import wq4.hi1;
import wq4.ii1;

/* loaded from: classes3.dex */
public final class z0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f20206d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f20207e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e1 f20208f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(String str, e1 e1Var, Continuation continuation) {
        super(2, continuation);
        this.f20207e = str;
        this.f20208f = e1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z0(this.f20207e, this.f20208f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f20206d;
        e1 e1Var = this.f20208f;
        String str = this.f20207e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!(str.length() > 0)) {
                com.tencent.mm.sdk.platformtools.m2.e(e1Var.f20045b, "delete stickerId:" + str + '!', null);
                return oh5.f0.f319900a;
            }
            hi1 hi1Var = new hi1();
            hi1Var.set(4, Long.valueOf(((zd2.x0) e1Var.f20044a.business(zd2.x0.class)).f444317q.getLong(0)));
            x xVar = e1Var.f20044a;
            hi1Var.set(3, Long.valueOf(((zd2.x0) xVar.business(zd2.x0.class)).f444313m));
            hi1Var.set(2, ((zd2.v0) xVar.business(zd2.v0.class)).f444185n);
            hi1Var.set(5, str);
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66577d = 9852;
            lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivedeletesticker";
            lVar.f66574a = hi1Var;
            lVar.f66575b = new ii1();
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            com.tencent.mm.modelbase.i iVarAa = ((q42.e) ((b5) bv4.n0.c(b5.class))).aa();
            iVarAa.k(oVarA);
            this.f20206d = 1;
            obj = m82.g.c(iVarAa, null, this, 1, null);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.sdk.platformtools.m2.j(e1Var.f20045b, "deleteSticker " + str + " result is suc:" + (obj instanceof m82.i), null);
        return oh5.f0.f319900a;
    }
}
