package kf0;

import c40.h;
import c40.i;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.as3;
import wq4.bs3;
import wq4.j17;

/* loaded from: classes8.dex */
public class b extends n1 implements l0, i {

    /* renamed from: d */
    public final o f288993d;

    /* renamed from: e */
    public u0 f288994e;

    /* renamed from: f */
    public final h f288995f;

    public b(String str, LinkedList linkedList, int i16, int i17, int i18, h hVar) {
        m2.j("MicroMsg.webview.NetSceneJSAuthorizeConfirm", "NetSceneJSLogin doScene appId [%s], versionType [%d], opt [%d], extScene [%d]", str, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        l lVar = new l();
        lVar.f66574a = new as3();
        lVar.f66575b = new bs3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/js-authorize-confirm";
        lVar.f66577d = a71.a.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f288993d = oVarA;
        as3 as3Var = (as3) oVarA.f66620a.f66594a;
        if (i18 > 0) {
            j17 j17Var = new j17();
            as3Var.f395082h = j17Var;
            j17Var.f402036e = i18;
        }
        as3Var.f395078d = str;
        as3Var.f395079e = linkedList;
        as3Var.f395081g = i16;
        as3Var.f395080f = i17;
        this.f288995f = hVar;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        m2.j("MicroMsg.webview.NetSceneJSAuthorizeConfirm", "doScene", null);
        this.f288994e = u0Var;
        return dispatch(sVar, this.f288993d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return a71.a.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.webview.NetSceneJSAuthorizeConfirm", "errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        u0 u0Var = this.f288994e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        h hVar = this.f288995f;
        if (hVar != null) {
            hVar.a(i17, i18, str, this);
        }
    }
}
