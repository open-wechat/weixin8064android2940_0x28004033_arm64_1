package pf4;

import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.wallet_core.model.p0;
import java.util.Iterator;
import java.util.LinkedList;
import mq4.x;
import org.json.JSONException;
import org.json.JSONObject;
import rf4.g0;
import rg0.j1;
import wq4.tc3;
import wq4.uc3;

/* loaded from: classes10.dex */
public class e extends n1 implements l0 {

    /* renamed from: d */
    public u0 f326920d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f326921e;

    /* renamed from: f */
    public final long f326922f = 10;

    /* renamed from: g */
    public boolean f326923g = false;

    /* renamed from: h */
    public p0 f326924h;

    /* renamed from: i */
    public uc3 f326925i;

    public e(String str) {
        m2.j("MicroMsg.NetSceneGetRealnameWording", "NetSceneGetRealnameWording call: %s", str);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        tc3 tc3Var = new tc3();
        tc3Var.f410665d = g0.b();
        tc3Var.f410667f = str;
        if (!x.c()) {
            tc3Var.f410666e = x.f306284a;
        }
        lVar.f66574a = tc3Var;
        lVar.f66575b = new uc3();
        lVar.f66576c = "/cgi-bin/mmpay-bin/getrealnamewording";
        lVar.f66577d = 1666;
        lVar.f66588o = 2;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f326921e = oVarA;
        oVarA.setIsUserCmd(true);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f326920d = u0Var;
        ie3.c.a().getClass();
        return dispatch(sVar, this.f326921e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1666;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) throws JSONException {
        m2.j("MicroMsg.NetSceneGetRealnameWording", "onGYNetEnd,errType=" + i17 + "errCode=" + i18, null);
        if (i17 == 0 && i18 == 0) {
            uc3 uc3Var = (uc3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
            this.f326925i = uc3Var;
            long j16 = uc3Var.f411495p;
            if (j16 <= 0) {
                j16 = this.f326922f;
            }
            boolean z16 = uc3Var.f411505z;
            this.f326923g = z16;
            m2.j("MicroMsg.NetSceneGetRealnameWording", "need_agree_duty %s", Boolean.valueOf(z16));
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("bindcardTitle", uc3Var.f411488f);
                jSONObject.put("bindcardSubTitle", uc3Var.f411489g);
                jSONObject.put("bindIdTitle", uc3Var.f411490h);
                jSONObject.put("bindIdSubTitle", uc3Var.f411491i);
                jSONObject.put("extral_wording", uc3Var.f411492m);
                jSONObject.put("question_answer_switch", uc3Var.f411493n);
                jSONObject.put("question_answer_url", uc3Var.f411494o);
                jSONObject.put("cache_time", j16);
                jSONObject.put(AppMeasurement.Param.TIMESTAMP, Long.valueOf(System.currentTimeMillis() / 1000));
                jSONObject.put("isShowBindCard", uc3Var.f411496q);
                jSONObject.put("isShowBindCardVerify", uc3Var.f411498s);
                jSONObject.put("isShowBindId", uc3Var.f411497r);
                jSONObject.put("bindCardVerifyTitle", uc3Var.f411499t);
                jSONObject.put("bindCardVerifySubtitle", uc3Var.f411500u);
                jSONObject.put("bindCardVerifyAlertViewRightBtnTxt", uc3Var.f411501v);
                jSONObject.put("bindCardVerifyAlertViewContent", uc3Var.f411502w);
                jSONObject.put("isShowBindCardVerifyAlertView", uc3Var.f411503x);
                LinkedList linkedList = uc3Var.f411504y;
                if (linkedList != null && linkedList.size() > 0) {
                    StringBuffer stringBuffer = new StringBuffer();
                    Iterator it = linkedList.iterator();
                    boolean z17 = false;
                    while (it.hasNext()) {
                        String str2 = (String) it.next();
                        if (z17) {
                            stringBuffer.append("\n");
                        }
                        stringBuffer.append(str2);
                        z17 = true;
                    }
                    jSONObject.put("cache_header_titles", stringBuffer.toString());
                }
                jSONObject.put("isShowCapitalSecurity", uc3Var.B);
                j1.i();
                j1.u().d().x(y2.USERINFO_WALLET_REALNAME_SWITCH_WORDING_STRING_SYNC, jSONObject.toString());
                this.f326924h = p0.d(uc3Var.A);
            } catch (JSONException e16) {
                m2.n("MicroMsg.NetSceneGetRealnameWording", e16, "", new Object[0]);
            }
        }
        this.f326920d.onSceneEnd(i17, i18, str, this);
    }
}
