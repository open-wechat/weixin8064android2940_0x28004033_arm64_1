package rq0;

import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;
import wq4.g31;

/* loaded from: classes6.dex */
public final class l2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f348103d;

    /* renamed from: e */
    public Object f348104e;

    /* renamed from: f */
    public int f348105f;

    /* renamed from: g */
    public final /* synthetic */ c5 f348106g;

    /* renamed from: h */
    public final /* synthetic */ String f348107h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(c5 c5Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f348106g = c5Var;
        this.f348107h = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l2(this.f348106g, this.f348107h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        JSONObject jSONObject;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348105f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            c5 c5Var = this.f348106g;
            this.f348103d = c5Var;
            String str = this.f348107h;
            this.f348104e = str;
            this.f348105f = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            String identifier = ((lo0.a) c5Var.D.get(0)).f298872a.getIdentifier();
            kotlin.jvm.internal.o.f(identifier, "getIdentifier(...)");
            k2 k2Var = new k2(rVar);
            g32.x0 x0Var = null;
            try {
                Result.Companion companion = Result.INSTANCE;
                ((f12.o2) ((jb0.v) bv4.n0.c(jb0.v.class))).getClass();
                try {
                    jSONObject = new JSONObject(SightVideoJNI.getVideoMetaData(identifier));
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SightUtil", e16, "getVideoMetaData error:%s", e16.getMessage());
                    jSONObject = null;
                }
                objM311constructorimpl = Result.m311constructorimpl(jSONObject);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            if (Result.m317isFailureimpl(objM311constructorimpl)) {
                objM311constructorimpl = null;
            }
            JSONObject jSONObject2 = (JSONObject) objM311constructorimpl;
            if (jSONObject2 == null || !kotlin.jvm.internal.o.b(jSONObject2.optString("description"), "miaojian")) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MiaoJianUtils", "metadata is null", null);
                k2Var.invoke(null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MiaoJianUtils", "metadata:" + jSONObject2, null);
                String strFa = ((wv.a) ((xv.w) bv4.n0.c(xv.w.class))).fa(identifier);
                try {
                    w00.e eVar = (w00.e) bv4.n0.c(w00.e.class);
                    kotlin.jvm.internal.o.d(strFa);
                    ((rj2.p) eVar).getClass();
                    g32.x0 x0Var2 = new g32.x0(strFa);
                    com.tencent.mm.modelbase.o oVar = x0Var2.f66557f;
                    com.tencent.mm.protobuf.f fVar = oVar != null ? oVar.f66621b.f66604a : null;
                    g31 g31Var = fVar instanceof g31 ? (g31) fVar : null;
                    int i17 = oVar != null ? oVar.f66623d : 0;
                    x0Var2.j().L(new ss4.g("Cgi_" + i17), new q5(i17, g31Var, x0Var2, k2Var));
                    x0Var = x0Var2;
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MiaoJianUtils", "getMiaojianCgi failed", e17);
                }
            }
            rVar.l(new j2(x0Var, c5Var, str));
            obj = rVar.i();
            uh5.a aVar2 = uh5.a.f373049d;
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
