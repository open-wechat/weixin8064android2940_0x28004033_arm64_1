package cu0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.media.i2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.sp3;
import wq4.tp3;

/* loaded from: classes4.dex */
public class m0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f206065d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f206066e;

    /* renamed from: f, reason: collision with root package name */
    public String f206067f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f206068g;

    public m0(String str, String str2, LinkedList linkedList, Object obj) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new sp3();
        lVar.f66575b = new tp3();
        lVar.f66576c = "/cgi-bin/mmocbiz-bin/initiatebizchat";
        lVar.f66577d = i2.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f206066e = oVarA;
        sp3 sp3Var = (sp3) oVarA.f66620a.f66594a;
        sp3Var.f410076d = str;
        sp3Var.f410077e = str2 == null ? "" : str2;
        sp3Var.f410078f = linkedList;
        this.f206068g = obj;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f206065d = u0Var;
        m2.j("MicroMsg.NetSceneInitiateBizChat", "do scene", null);
        return dispatch(sVar, this.f206066e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return i2.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f206065d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
