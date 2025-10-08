package xc4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.y9;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.p8;
import nt0.v8;
import nt0.w8;
import rg0.j1;
import wq4.rh3;
import wq4.sh3;

/* loaded from: classes4.dex */
public class h extends n1 implements l0 {

    /* renamed from: d */
    public u0 f422408d;

    /* renamed from: e */
    public final v0 f422409e;

    /* renamed from: f */
    public String f422410f = "";

    /* renamed from: g */
    public int f422411g = 2;

    public h(int i16, String str) {
        c cVar = new c();
        this.f422409e = cVar;
        rh3 rh3Var = ((v8) cVar.getReqObj()).f314510a;
        rh3Var.f409053d = str;
        rh3Var.f409054e = i16;
        m2.j("MicroMsg.NetSceneGetVoiceprintTicketRsa", "sceneType %d %s", Integer.valueOf(i16), str);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f422408d = u0Var;
        return dispatch(sVar, this.f422409e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return y9.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        sh3 sh3Var = ((w8) v0Var.getRespObj()).f314518a;
        this.f422410f = sh3Var.f409871d;
        if (i17 == 4 && i18 == -301) {
            p8.c(sh3Var.f409872e, sh3Var.f409874g, sh3Var.f409873f, true, 0);
            int i19 = this.f422411g - 1;
            this.f422411g = i19;
            if (i19 <= 0) {
                this.f422408d.onSceneEnd(3, -1, "", this);
                return;
            } else {
                doScene(dispatcher(), this.f422408d);
                return;
            }
        }
        if (i17 == 4 && i18 == -102) {
            j1.e().j(new g(this, v0Var.getReqObj().getRsaInfo().f366586c));
        } else if (i17 == 0 || i18 == 0) {
            this.f422408d.onSceneEnd(i17, i18, str, this);
        } else {
            this.f422408d.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 3;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        return p1.EOk;
    }

    @Override // com.tencent.mm.modelbase.n1
    public void setSecurityCheckError(o1 o1Var) {
    }
}
