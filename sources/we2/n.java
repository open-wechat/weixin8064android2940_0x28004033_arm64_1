package we2;

import com.tencent.mm.plugin.finder.extension.reddot.o2;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.ew;
import gf5.fw;
import gf5.po;
import gf5.qr;
import gf5.xn;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.f1;
import kotlinx.coroutines.p1;
import wq4.ki2;
import wq4.lk2;
import wq4.qr2;
import wq4.w96;

/* loaded from: classes2.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f391371d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f391372e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ po f391373f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ew f391374g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p f391375h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f391376i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.p f391377m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(po poVar, ew ewVar, p pVar, di5.l lVar, di5.p pVar2, Continuation continuation) {
        super(2, continuation);
        this.f391373f = poVar;
        this.f391374g = ewVar;
        this.f391375h = pVar;
        this.f391376i = lVar;
        this.f391377m = pVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        n nVar = new n(this.f391373f, this.f391374g, this.f391375h, this.f391376i, this.f391377m, continuation);
        nVar.f391372e = obj;
        return nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ra raVar;
        com.tencent.mm.protobuf.g gVar;
        w96 w96Var;
        Object objF;
        ra raVar2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f391371d;
        p pVar = this.f391375h;
        po poVar = this.f391373f;
        xn from = null;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f391372e;
            if (poVar != null) {
                lk2 lk2Var = new lk2();
                lk2Var.parseFrom(poVar.toByteArray());
                ra raVar3 = new ra();
                raVar3.y0(lk2Var);
                raVar = raVar3;
            } else {
                raVar = null;
            }
            ew ewVar = this.f391374g;
            if (ewVar == null || ewVar.f239730f != 1) {
                gVar = null;
                w96Var = null;
            } else {
                com.tencent.mm.protobuf.g gVar2 = ewVar.f239736o[4] ? ewVar.f239731g : com.tencent.mm.protobuf.g.f181695b;
                fw fwVar = new fw();
                fwVar.parseFrom(gVar2.g());
                boolean[] zArr = fwVar.f240129f;
                qr qrVar = zArr[1] ? fwVar.f240127d : new qr();
                com.tencent.mm.protobuf.g gVar3 = qrVar.f243789n[3] ? qrVar.f243783e : com.tencent.mm.protobuf.g.f181695b;
                if (!(zArr[2] ? fwVar.f240128e : new qr()).f243789n[3]) {
                    com.tencent.mm.protobuf.g gVar4 = com.tencent.mm.protobuf.g.f181695b;
                }
                w96 w96VarG0 = p.g0(pVar, zArr[1] ? fwVar.f240127d : new qr(), 23);
                p.g0(pVar, zArr[2] ? fwVar.f240128e : new qr(), 24);
                gVar = gVar3;
                w96Var = w96VarG0;
            }
            k kVar = l.f391354a;
            e1 e1VarB = kotlinx.coroutines.l.b(x0Var, p1.f293216c, null, new m(kVar.c(raVar, null, gVar, 23, kVar.a(9), w96Var), null), 2, null);
            this.f391372e = raVar;
            this.f391371d = 1;
            objF = ((f1) e1VarB).f(this);
            if (objF == aVar) {
                return aVar;
            }
            raVar2 = raVar;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            raVar2 = (ra) this.f391372e;
            ResultKt.throwOnFailure(obj);
            objF = obj;
        }
        com.tencent.mm.plugin.finder.megavideo.topstory.flow.c cVar = (com.tencent.mm.plugin.finder.megavideo.topstory.flow.c) objF;
        if (cVar.getErrType() == 0 && cVar.getErrCode() == 0) {
            StringBuilder sb6 = new StringBuilder("mainFlowResp: ");
            qr2 qr2Var = cVar.f113981b;
            sb6.append(qr2Var.getList(1).size());
            m2.j("MicroMsg.LongVideoMainFeedsDataFetchModel", sb6.toString(), null);
            ki2 ki2Var = (ki2) qr2Var.getCustom(7);
            ew ewVar2 = new ew();
            fw fwVar2 = new fw();
            fwVar2.f240127d = new qr().parseFrom(qr2Var.toByteArray());
            fwVar2.f240129f[1] = true;
            ewVar2.f239731g = j42.b.a(fwVar2);
            boolean[] zArr2 = ewVar2.f239736o;
            zArr2[4] = true;
            ewVar2.f239730f = 1;
            zArr2[3] = true;
            ewVar2.f239729e = poVar;
            zArr2[2] = true;
            int i17 = p.f391385e;
            pVar.getClass();
            boolean z16 = false;
            if (ki2Var != null && ki2Var.getInteger(0) > 0 && ki2Var.getInteger(1) > 0) {
                z16 = true;
            }
            if (z16) {
                xn xnVar = new xn();
                kotlin.jvm.internal.o.d(ki2Var);
                from = xnVar.parseFrom(ki2Var.toByteArray());
            }
            ewVar2.f239732h = from;
            zArr2[5] = true;
            o2.f99957a.d("preloadLongVideoImpl", raVar2);
            this.f391376i.invoke(ewVar2);
        } else {
            this.f391377m.invoke(new Integer(-1), "");
        }
        return oh5.f0.f319900a;
    }
}
