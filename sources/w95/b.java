package w95;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.tenpay.model.ITenpaySave$RetryPayInfo;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes10.dex */
public class b implements u0 {

    /* renamed from: g, reason: collision with root package name */
    public static ITenpaySave$RetryPayInfo f389992g;

    /* renamed from: d, reason: collision with root package name */
    public int f389993d = 0;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.wallet_core.tenpay.model.p f389994e;

    /* renamed from: f, reason: collision with root package name */
    public u0 f389995f;

    public b(u0 u0Var) {
        this.f389995f = u0Var;
    }

    public boolean a(com.tencent.mm.wallet_core.tenpay.model.p pVar) {
        ITenpaySave$RetryPayInfo iTenpaySave$RetryPayInfo = f389992g;
        int i16 = (iTenpaySave$RetryPayInfo == null || !iTenpaySave$RetryPayInfo.b()) ? 0 : f389992g.f200687d;
        ITenpaySave$RetryPayInfo iTenpaySave$RetryPayInfo2 = f389992g;
        int i17 = (iTenpaySave$RetryPayInfo2 == null || !iTenpaySave$RetryPayInfo2.b()) ? 0 : f389992g.f200688e;
        int i18 = this.f389993d + 1;
        this.f389993d = i18;
        if (i18 > i17) {
            return false;
        }
        this.f389994e = pVar;
        pVar.setHasRetried(true);
        j1.i();
        j1.n().f345592b.a(385, this);
        this.f389994e.resetForRetry();
        int i19 = this.f389993d;
        pVar.updateConfig(i19, i19 >= i17 ? 1 : 0);
        m2.j("MicroMsg.DelayQueryOrderSaveOrFetchHelper", "doLoopDelayScene,delay = %s queryOrderCount %s", Integer.valueOf(i16), Integer.valueOf(i17));
        j1.i();
        j1.n().f345592b.h(pVar, i16 * 1000);
        return true;
    }

    public void b(int i16, int i17, String str, JSONObject jSONObject) {
        m2.j("MicroMsg.DelayQueryOrderSaveOrFetchHelper", "doRealCallback errCode = " + i17 + "errType = " + i16, null);
        if (this.f389994e != null && jSONObject != null && i16 == 0 && i17 == 0) {
            m2.j("MicroMsg.DelayQueryOrderSaveOrFetchHelper", "doRealCallback mScene !=null", null);
            this.f389994e.onGYNetEnd(i17, str, jSONObject);
            this.f389995f.onSceneEnd(i16, i17, str, this.f389994e);
        } else if (this.f389995f != null) {
            m2.j("MicroMsg.DelayQueryOrderSaveOrFetchHelper", "doRealCallback mRealCallback !=null", null);
            this.f389995f.onSceneEnd(i16, i17, str, this.f389994e);
        }
        m2.j("MicroMsg.DelayQueryOrderSaveOrFetchHelper", "doRealCallback reset", null);
        this.f389993d = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof com.tencent.mm.wallet_core.tenpay.model.p) {
            if (n1Var instanceof com.tencent.mm.wallet_core.tenpay.model.c) {
                ITenpaySave$RetryPayInfo iTenpaySave$RetryPayInfo = ((ie4.d) ((com.tencent.mm.wallet_core.tenpay.model.c) n1Var)).f269614m;
                if (iTenpaySave$RetryPayInfo.b()) {
                    f389992g = iTenpaySave$RetryPayInfo;
                }
            }
            j1.i();
            j1.n().f345592b.s(385, this);
            com.tencent.mm.wallet_core.tenpay.model.p pVar = (com.tencent.mm.wallet_core.tenpay.model.p) n1Var;
            if (pVar.ishasCGiRetried()) {
                if (this.f389994e.checkPaySuccess()) {
                    m2.j("MicroMsg.DelayQueryOrderSaveOrFetchHelper", "PaySuccess ok", null);
                    b(i16, i17, str, pVar.f200698m);
                    return;
                }
                if (this.f389994e.canPayRetry()) {
                    ITenpaySave$RetryPayInfo iTenpaySave$RetryPayInfo2 = f389992g;
                    if (this.f389993d < ((iTenpaySave$RetryPayInfo2 == null || !iTenpaySave$RetryPayInfo2.b()) ? 0 : f389992g.f200688e)) {
                        Boolean boolValueOf = Boolean.valueOf(this.f389994e.canPayRetry());
                        ITenpaySave$RetryPayInfo iTenpaySave$RetryPayInfo3 = f389992g;
                        m2.j("MicroMsg.DelayQueryOrderSaveOrFetchHelper", "try isServerDelayQuery true svrcanRetry %s localCanRetry %s", boolValueOf, Boolean.valueOf(this.f389993d < ((iTenpaySave$RetryPayInfo3 == null || !iTenpaySave$RetryPayInfo3.b()) ? 0 : f389992g.f200688e)));
                        if (a(this.f389994e)) {
                            return;
                        }
                        b(i16, i17, f389992g.f200689f, pVar.f200698m);
                        return;
                    }
                }
                if (!pVar.checkRecSrvResp()) {
                    String str2 = f389992g.f200689f;
                    m2.j("MicroMsg.DelayQueryOrderSaveOrFetchHelper", "PaySuccess error %s", str2);
                    b(i16, i17, str2, pVar.f200698m);
                } else {
                    m2.j("MicroMsg.DelayQueryOrderSaveOrFetchHelper", "try svr no resp", null);
                    if (a(this.f389994e)) {
                        return;
                    }
                    b(i16, i17, f389992g.f200689f, pVar.f200698m);
                }
            }
        }
    }
}
