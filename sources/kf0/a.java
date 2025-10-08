package kf0;

import c40.f;
import c40.g;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.cs3;
import wq4.ds3;
import wq4.h27;
import wq4.j17;

/* loaded from: classes8.dex */
public class a extends n1 implements l0, g {

    /* renamed from: d */
    public final o f288990d;

    /* renamed from: e */
    public u0 f288991e;

    /* renamed from: f */
    public final f f288992f;

    public a(String str, h27 h27Var, LinkedList linkedList, int i16, int i17, boolean z16, f fVar) {
        m2.j("MicroMsg.webview.NetSceneJSAuthorize", "NetSceneJSLogin doScene appId [%s], versionType [%d], extScene[%d]", str, Integer.valueOf(i16), Integer.valueOf(i17));
        l lVar = new l();
        lVar.f66574a = new cs3();
        lVar.f66575b = new ds3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/js-authorize";
        lVar.f66577d = 1157;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f288990d = oVarA;
        cs3 cs3Var = (cs3) oVarA.f66620a.f66594a;
        if (i17 > 0) {
            j17 j17Var = new j17();
            cs3Var.f396743g = j17Var;
            j17Var.f402036e = i17;
        }
        cs3Var.f396740d = str;
        cs3Var.f396741e = linkedList;
        cs3Var.f396742f = i16;
        cs3Var.f396745i = h27Var;
        cs3Var.f396746m = z16;
        if (h27Var != null) {
            m2.j("MicroMsg.webview.NetSceneJSAuthorize", "NetSceneJSLogin doScene req.plugin_info plugin_appid=" + cs3Var.f396745i.f400491d + "  custom_version=" + cs3Var.f396745i.f400492e + "  inner_version=" + cs3Var.f396745i.f400493f, null);
        }
        this.f288992f = fVar;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        m2.j("MicroMsg.webview.NetSceneJSAuthorize", "doScene", null);
        this.f288991e = u0Var;
        return dispatch(sVar, this.f288990d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1157;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.webview.NetSceneJSAuthorize", "errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        u0 u0Var = this.f288991e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        f fVar = this.f288992f;
        if (fVar != null) {
            fVar.a(i17, i18, str, this);
        }
    }
}
