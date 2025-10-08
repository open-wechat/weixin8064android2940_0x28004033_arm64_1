package kc;

import bv4.n0;
import com.tencent.kinda.framework.boot.KindaApp;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import nt0.jd;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes10.dex */
public final class x implements u0 {

    /* renamed from: d */
    public final /* synthetic */ di5.p f288316d;

    /* renamed from: e */
    public final /* synthetic */ y f288317e;

    /* renamed from: f */
    public final /* synthetic */ jf4.v f288318f;

    public x(di5.p pVar, y yVar, jf4.v vVar) {
        this.f288316d = pVar;
        this.f288317e = yVar;
        this.f288318f = vVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException {
        m2.j("MicroMsg.WeixinPayService.WalletAreaChangeImpl", "[changeWalletAreaFromMainlandToHK] onSceneEnd", null);
        if (n1Var instanceof jf4.v) {
            di5.p pVar = this.f288316d;
            if (i16 != 0 || i17 != 0) {
                m2.e("MicroMsg.WeixinPayService.WalletAreaChangeImpl", "NetSceneSetUserWallet response fail, callback fail", null);
                if (pVar != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("errmsg", "fail");
                    pVar.invoke(jSONObject, Boolean.FALSE);
                    return;
                }
                return;
            }
            m2.j("MicroMsg.WeixinPayService.WalletAreaChangeImpl", "NetSceneSetUserWallet response succ", null);
            j1.u().d().w(339975, 4);
            j1.u().d().x(y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 8);
            jd.m(8);
            ((l90.e) ((m90.h) n0.c(m90.h.class))).getClass();
            qi1.d.f();
            y yVar = this.f288317e;
            int i18 = yVar.f288319a;
            v[] vVarArr = v.f288314d;
            if (i18 == 3) {
                m2.j("MicroMsg.WeixinPayService.WalletAreaChangeImpl", "[changeWalletAreaFromMainlandToHK] notify mainland offline, open hk offline", null);
                ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                iTransmitKvDataCreate.putString("func_name", "OfflineUIPageShouldDismiss");
                ((mq4.p) n0.c(mq4.p.class)).notifyAllUseCase(iTransmitKvDataCreate);
                ITransmitKvData iTransmitKvDataCreate2 = ITransmitKvData.create();
                iTransmitKvDataCreate2.putBool("jump_from_mainland_offline", true);
                iTransmitKvDataCreate2.putString("succ_liteapp_open_info", yVar.f288320b);
                KindaApp.appKinda().startUseCase("hkoffline", iTransmitKvDataCreate2, w.f288315a);
            }
            if (pVar != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("errmsg", "ok");
                pVar.invoke(jSONObject2, Boolean.FALSE);
            }
        }
        j1.d().s(this.f288318f.getType(), this);
    }
}
