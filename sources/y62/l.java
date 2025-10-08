package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.a72;
import wq4.lt1;
import wq4.ms0;

/* loaded from: classes.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f431153d;

    /* renamed from: e */
    public final /* synthetic */ m f431154e;

    /* renamed from: f */
    public final /* synthetic */ a72 f431155f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, a72 a72Var, Continuation continuation) {
        super(2, continuation);
        this.f431154e = mVar;
        this.f431155f = a72Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f431154e, this.f431155f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431153d;
        m mVar = this.f431154e;
        a72 loc = this.f431155f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long j16 = ((zd2.x0) mVar.getStore().business(zd2.x0.class)).f444317q.getLong(0);
            long j17 = ((zd2.x0) mVar.getStore().business(zd2.x0.class)).f444313m;
            rb2.e1 e1Var = rb2.f1.f343955u;
            kotlin.jvm.internal.o.g(loc, "loc");
            ms0 ms0Var = new ms0();
            ms0Var.set(0, 22);
            lt1 lt1Var = new lt1();
            lt1Var.set(0, loc);
            ms0Var.set(1, com.tencent.mm.protobuf.g.b(lt1Var.toByteArray()));
            rb2.f1 f1Var = new rb2.f1(j16, j17, 22, ms0Var);
            qp2.j.r(f1Var, mVar.B3(), null, 0L, 6, null);
            this.f431153d = 1;
            obj = ch0.h.b(f1Var, this);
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
        if (fVar.b()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("longitude", new Float(loc.getFloat(0)));
            jSONObject.put("latitude", new Float(loc.getFloat(1)));
            jSONObject.put("city", loc.getString(2));
            jSONObject.put("poiName", loc.getString(3));
            jSONObject.put("poiAddress", loc.getString(4));
            jSONObject.put("poiClassifyId", loc.getString(5));
            jSONObject.put("poiClassifyType", loc.getInteger(6));
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC, yc2.i4.f433999c2, jSONObject.toString(), null, 4, null);
            ((kotlinx.coroutines.flow.g3) ((zd2.z0) mVar.business(zd2.z0.class)).f444368o).i(loc);
        }
        com.tencent.mm.sdk.platformtools.m2.j(mVar.f431222p, "[onLocPickResult] errCode = " + fVar.f66521b + ", errType = " + fVar.f66520a, null);
        return oh5.f0.f319900a;
    }
}
