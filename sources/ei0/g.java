package ei0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte[] f221401d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f221402e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(byte[] bArr, v0 v0Var, Continuation continuation) {
        super(2, continuation);
        this.f221401d = bArr;
        this.f221402e = v0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f221401d, this.f221402e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        lf0.g gVar;
        JSONObject jSONObject;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        oh5.f0 f0Var = oh5.f0.f319900a;
        byte[] bArr = this.f221401d;
        if (bArr != null) {
            if (!(bArr.length == 0)) {
                v0 v0Var = this.f221402e;
                String strS = v0.s(v0Var, bArr);
                if (wk5.n0.A(strS, "TencentStreamSEI", false, 2, null)) {
                    strS = null;
                }
                if (strS == null) {
                    return f0Var;
                }
                try {
                    gVar = new lf0.g(strS);
                    String strOptString = gVar.optString("lm");
                    if (strOptString == null) {
                        strOptString = "";
                    }
                    if (x8.K0(strOptString)) {
                        jSONObject = new JSONObject();
                    } else {
                        try {
                            jSONObject = new JSONObject(strOptString);
                        } catch (JSONException unused) {
                            jSONObject = new JSONObject();
                        }
                    }
                } catch (Exception e16) {
                    m2.s("MicroMsg.LiveCore", "handleSeiMessage seiData Exception:" + e16.getMessage() + " seiMessage:" + strS, null);
                }
                if (jSONObject.optInt("lm") != 2) {
                    return f0Var;
                }
                v0Var.Y = strS;
                v0.v(v0Var, gVar, strS);
                v0Var.q0(bArr, false);
                return f0Var;
            }
        }
        m2.j("MicroMsg.LiveCore", "skip handleSeiMessageWithNoRestrict seiData: " + bArr, null);
        return f0Var;
    }
}
