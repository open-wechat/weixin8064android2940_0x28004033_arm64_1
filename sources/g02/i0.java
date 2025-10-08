package g02;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rg0.j1;
import vz1.d2;
import wq4.rd;
import wq4.sd;

/* loaded from: classes3.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f234603d;

    /* renamed from: e */
    public final /* synthetic */ rd f234604e;

    /* renamed from: f */
    public final /* synthetic */ di5.q f234605f;

    /* renamed from: g */
    public final /* synthetic */ d2 f234606g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(rd rdVar, di5.q qVar, d2 d2Var, Continuation continuation) {
        super(2, continuation);
        this.f234604e = rdVar;
        this.f234605f = qVar;
        this.f234606g = d2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i0(this.f234604e, this.f234605f, this.f234606g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f234603d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            rd rdVar = this.f234604e;
            rdVar.getClass();
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66577d = 11485;
            lVar.f66576c = "/cgi-bin/micromsg-bin/batchdelfavitembysourceid";
            lVar.f66574a = rdVar;
            lVar.f66575b = new sd();
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
            iVar.k(oVarA);
            this.f234603d = 1;
            obj = ch0.h.b(iVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.Fav.FavDeleteService", "deleteBySourceId cgiBack:" + fVar, null);
        di5.q qVar = this.f234605f;
        if (qVar != null) {
            Integer num = new Integer(fVar.f66521b);
            Integer num2 = new Integer(fVar.f66520a);
            String str = fVar.f66522c;
            if (str == null) {
                str = "";
            }
            qVar.invoke(num, num2, str);
        }
        if (fVar.b()) {
            j1.e().j(new h0(this.f234606g, fVar));
        }
        return oh5.f0.f319900a;
    }
}
