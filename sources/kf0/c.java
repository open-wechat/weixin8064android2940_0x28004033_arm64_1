package kf0;

import c40.j;
import c40.k;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.gs3;
import wq4.hs3;
import wq4.j17;

/* loaded from: classes8.dex */
public class c extends n1 implements l0, k {

    /* renamed from: d */
    public final o f288996d;

    /* renamed from: e */
    public u0 f288997e;

    /* renamed from: f */
    public final j f288998f;

    public c(String str, LinkedList linkedList, int i16, String str2, String str3, int i17, int i18, j jVar) {
        m2.j("MicroMsg.webview.NetSceneJSLogin", "NetSceneJSLogin doScene appId [%s], loginType [%d], url [%s], state [%s], versionType [%d], extScene [%d]", str, Integer.valueOf(i16), str2, str3, Integer.valueOf(i17), Integer.valueOf(i18));
        l lVar = new l();
        lVar.f66574a = new gs3();
        lVar.f66575b = new hs3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/js-login";
        lVar.f66577d = 1029;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f288996d = oVarA;
        gs3 gs3Var = (gs3) oVarA.f66620a.f66594a;
        gs3Var.f400242d = str;
        gs3Var.f400243e = linkedList;
        gs3Var.f400244f = i16;
        gs3Var.f400245g = str2;
        gs3Var.f400246h = str3;
        gs3Var.f400247i = i17;
        if (i18 > 0) {
            j17 j17Var = new j17();
            gs3Var.f400248m = j17Var;
            j17Var.f402036e = i18;
        }
        this.f288998f = jVar;
    }

    public hs3 K() {
        return (hs3) this.f288996d.f66621b.f66604a;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        m2.j("MicroMsg.webview.NetSceneJSLogin", "doScene", null);
        this.f288997e = u0Var;
        return dispatch(sVar, this.f288996d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1029;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.webview.NetSceneJSLogin", "errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        u0 u0Var = this.f288997e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        j jVar = this.f288998f;
        if (jVar != null) {
            jVar.a(i17, i18, str, this);
        }
    }
}
