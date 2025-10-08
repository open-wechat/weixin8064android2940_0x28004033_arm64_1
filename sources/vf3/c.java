package vf3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.security.NoSuchAlgorithmException;
import nt0.kc;
import rg0.j1;
import wq4.hc3;
import wq4.ic3;

/* loaded from: classes7.dex */
public final class c extends n1 implements l0 {

    /* renamed from: f */
    public static final b f381390f = new b(null);

    /* renamed from: d */
    public final o f381391d;

    /* renamed from: e */
    public u0 f381392e;

    public c() {
        l lVar = new l();
        lVar.f66577d = 12764;
        lVar.f66576c = "/cgi-bin/micromsg-bin/getqqassistantinfo";
        lVar.f66574a = new hc3();
        lVar.f66575b = new ic3();
        this.f381391d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f381392e = u0Var;
        return dispatch(sVar, this.f381391d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 12764;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) throws NoSuchAlgorithmException {
        byte[] bArrInitialProtobufBytes;
        kotlin.jvm.internal.o.e(v0Var, "null cannot be cast to non-null type com.tencent.mm.modelbase.CommReqResp");
        ic3 ic3Var = (ic3) ((o) v0Var).f66621b.f66604a;
        StringBuilder sb6 = new StringBuilder("onGYNetEnd totallen: ");
        sb6.append((ic3Var == null || (bArrInitialProtobufBytes = ic3Var.initialProtobufBytes()) == null) ? null : Integer.valueOf(bArrInitialProtobufBytes.length));
        sb6.append(" appID: ");
        sb6.append(ic3Var != null ? ic3Var.f401478d : null);
        sb6.append(" weapp_param: ");
        sb6.append(ic3Var != null ? ic3Var.f401479e : null);
        sb6.append(" menu_weapp_path: ");
        sb6.append(ic3Var != null ? ic3Var.f401480f : null);
        sb6.append(" bind_qq_weapp_path: ");
        sb6.append(ic3Var != null ? ic3Var.f401481g : null);
        sb6.append(" menu_setting_weapp_path: ");
        sb6.append(ic3Var != null ? ic3Var.f401482h : null);
        m2.j("NetSceneGetQQAssistantInfo", sb6.toString(), null);
        if (!(ic3Var == null)) {
            if (!(ic3Var.f401479e == null)) {
                if (!(ic3Var.f401478d == null)) {
                    if (!(ic3Var.f401480f == null)) {
                        if (!(ic3Var.f401481g == null)) {
                            long jC = kc.c();
                            r4 r4VarE = r4.E("com.tencent.mm.qqassistant", j1.b().h(), 2);
                            r4VarE.D("info", ic3Var.toByteArray());
                            r4VarE.y("time", jC);
                            m2.j("NetSceneGetQQAssistantInfo", "save info to mmkv", null);
                            u0 u0Var = this.f381392e;
                            if (u0Var != null) {
                                u0Var.onSceneEnd(i17, i18, str, this);
                                return;
                            }
                            return;
                        }
                    }
                }
            }
        }
        m2.j("NetSceneGetQQAssistantInfo", "can't get toeken", null);
        u0 u0Var2 = this.f381392e;
        if (u0Var2 != null) {
            u0Var2.onSceneEnd(i17, i18, str, this);
        }
    }
}
