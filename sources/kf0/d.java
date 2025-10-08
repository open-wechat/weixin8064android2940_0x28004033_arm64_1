package kf0;

import c40.l;
import c40.m;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.es3;
import wq4.fs3;
import wq4.j17;

/* loaded from: classes8.dex */
public class d extends n1 implements l0, m {

    /* renamed from: d */
    public final o f288999d;

    /* renamed from: e */
    public u0 f289000e;

    /* renamed from: f */
    public final l f289001f;

    public d(String str, LinkedList linkedList, int i16, String str2, int i17, int i18, int i19, l lVar) {
        m2.j("MicroMsg.webview.NetSceneJSLoginConfirm", "NetSceneJSLogin doScene appId [%s], login_type [%d], state [%s], versionType [%d], opt [%d], extScene [%d]", str, Integer.valueOf(i16), str2, Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19));
        com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
        lVar2.f66574a = new es3();
        lVar2.f66575b = new fs3();
        lVar2.f66576c = "/cgi-bin/mmbiz-bin/js-login-confirm";
        lVar2.f66577d = 1117;
        lVar2.f66578e = 0;
        lVar2.f66579f = 0;
        o oVarA = lVar2.a();
        this.f288999d = oVarA;
        es3 es3Var = (es3) oVarA.f66620a.f66594a;
        if (i19 > 0) {
            j17 j17Var = new j17();
            es3Var.f398474m = j17Var;
            j17Var.f402036e = i19;
        }
        es3Var.f398468d = str;
        es3Var.f398469e = linkedList;
        es3Var.f398470f = i16;
        es3Var.f398471g = str2;
        es3Var.f398473i = i17;
        es3Var.f398472h = i18;
        this.f289001f = lVar;
    }

    public fs3 K() {
        return (fs3) this.f288999d.f66621b.f66604a;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        m2.j("MicroMsg.webview.NetSceneJSLoginConfirm", "doScene", null);
        this.f289000e = u0Var;
        return dispatch(sVar, this.f288999d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1117;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.webview.NetSceneJSLoginConfirm", "errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        u0 u0Var = this.f289000e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        l lVar = this.f289001f;
        if (lVar != null) {
            lVar.a(i17, i18, str, this);
        }
    }
}
