package ep1;

import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.ba4;
import wq4.qt;
import wq4.rt;

/* loaded from: classes10.dex */
public class r1 extends com.tencent.mm.wallet_core.model.d1 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f222832d;

    /* renamed from: e, reason: collision with root package name */
    public rt f222833e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f222834f;

    public r1() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new qt();
        lVar.f66575b = new rt();
        lVar.f66577d = 5174;
        lVar.f66576c = "/cgi-bin/mmpay-bin/busif2fgetqrcodev2";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f222832d = oVarA;
    }

    public final JSONObject K(ba4 ba4Var) throws JSONException {
        if (!((ba4Var == null || x8.K0(ba4Var.f395390e)) ? false : true)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneF2fQrcode", "empty menu item", null);
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", ba4Var.f395389d);
            jSONObject.put("wording", ba4Var.f395390e);
            jSONObject.put("url", ba4Var.f395391f);
            jSONObject.put("waapp_username", ba4Var.f395392g);
            jSONObject.put("waapp_path", ba4Var.f395393h);
            return jSONObject;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneF2fQrcode", e16, "", new Object[0]);
            return null;
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f222834f = u0Var;
        return dispatch(sVar, this.f222832d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5174;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    @Override // com.tencent.mm.wallet_core.model.d1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r4, int r5, int r6, java.lang.String r7, com.tencent.mm.network.v0 r8, byte[] r9, long r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ep1.r1.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[], long):void");
    }
}
