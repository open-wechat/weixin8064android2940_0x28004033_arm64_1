package jf4;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes7.dex */
public class k0 extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d */
    public String f279703d;

    /* renamed from: e */
    public String f279704e;

    /* renamed from: f */
    public String f279705f;

    /* renamed from: g */
    public String f279706g;

    /* renamed from: h */
    public String f279707h;

    /* renamed from: i */
    public String f279708i;

    /* renamed from: m */
    public int f279709m;

    /* renamed from: n */
    public int f279710n;

    /* renamed from: o */
    public long f279711o;

    /* renamed from: p */
    public j0 f279712p = null;

    public k0() {
        setRequestData(null);
    }

    public static boolean K(boolean z16, w95.b0 b0Var, j0 j0Var) {
        j1.i();
        long jLongValue = ((Long) j1.u().d().m(y2.USERINFO_DELAY_TRANSFER_EXPIRE_TIME_LONG, 0L)).longValue();
        if (!z16 && jLongValue >= System.currentTimeMillis()) {
            return false;
        }
        m2.j("MicroMsg.NetSceneTransferWording", "do scene: %d, force: %B", Long.valueOf(jLongValue), Boolean.valueOf(z16));
        k0 k0Var = new k0();
        k0Var.f279712p = j0Var;
        if (b0Var != null) {
            b0Var.d(k0Var, false);
            return true;
        }
        j1.i();
        j1.n().f345592b.g(k0Var);
        return true;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1992;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 0;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/gettransferwording";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public boolean isBlock() {
        return false;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) throws UnsupportedEncodingException {
        m2.j("MicroMsg.NetSceneTransferWording", "errCode: %d, errMsg: %s", Integer.valueOf(i16), str);
        this.f279703d = jSONObject.optString("delay_confirm_wording");
        this.f279704e = jSONObject.optString("delay_confirm_switch_wording");
        this.f279705f = jSONObject.optString("delay_confirm_switch_remind_wording");
        this.f279706g = jSONObject.optString("delay_confirm_switch_remind_half_page_wording");
        this.f279707h = jSONObject.optString("delay_confirm_desc_url");
        this.f279709m = jSONObject.optInt("delay_confirm_desc_url_flag", 0);
        this.f279711o = jSONObject.optLong("expire_time", 0L) * 1000;
        this.f279710n = jSONObject.optInt("delay_confirm_switch_flag", 0);
        j1.i();
        r2 r2VarD = j1.u().d();
        if (!x8.K0(this.f279703d)) {
            r2VarD.x(y2.USERINFO_DELAY_TRANSFER_CONFIRM_WORDING_STRING, this.f279703d);
        }
        if (!x8.K0(this.f279704e)) {
            r2VarD.x(y2.USERINFO_DELAY_TRANSFER_SWITCH_WORDING_STRING, this.f279704e);
        }
        if (!x8.K0(this.f279705f)) {
            r2VarD.x(y2.USERINFO_DELAY_TRANSFER_REMIND_WORDING_STRING, this.f279705f);
        }
        if (!x8.K0(this.f279706g)) {
            r2VarD.x(y2.USERINFO_DELAY_TRANSFER_HALF_PAGE_WORDING_STRING, this.f279706g);
        }
        if (!x8.K0(this.f279707h)) {
            try {
                String strDecode = URLDecoder.decode(this.f279707h, rv.f32703b);
                this.f279708i = strDecode;
                if (!x8.K0(strDecode)) {
                    r2VarD.x(y2.USERINFO_DELAY_TRANSFER_DESC_URL_STRING, this.f279708i);
                }
            } catch (UnsupportedEncodingException e16) {
                m2.n("MicroMsg.NetSceneTransferWording", e16, "", new Object[0]);
            }
        }
        r2VarD.x(y2.USERINFO_DELAY_TRANSFER_DESC_URL_FLAG_INT, Integer.valueOf(this.f279709m));
        r2VarD.x(y2.USERINFO_DELAY_TRANSFER_EXPIRE_TIME_LONG, Long.valueOf(this.f279711o));
        r2VarD.x(y2.USERINFO_DELAY_TRANSFER_SHOW_SWITCH_FLAG_INT, Integer.valueOf(this.f279710n));
        j0 j0Var = this.f279712p;
        if (j0Var != null) {
            j0Var.a();
        }
    }
}
