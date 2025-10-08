package an3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import rg0.j1;
import wq4.rh;

/* loaded from: classes2.dex */
public final class s0 implements com.tencent.mm.modelbase.u0, qj1.g {

    /* renamed from: d, reason: collision with root package name */
    public final pj1.d f4714d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.plugin.scanner.model.d0 f4715e;

    public s0(pj1.d uiComponent) {
        kotlin.jvm.internal.o.g(uiComponent, "uiComponent");
        this.f4714d = uiComponent;
        j1.d().a(1532, this);
    }

    @Override // qj1.g
    public void a(String str, String str2) {
        m2.j("MicroMsg.ScanBoxWebData", "requestDataFromServer requestId: %s, queryJson: %s", str, str2);
        if (str2 == null || str2.length() == 0) {
            return;
        }
        try {
            if (this.f4715e != null) {
                j1.d().d(this.f4715e);
            }
            this.f4715e = new com.tencent.mm.plugin.scanner.model.d0(str, str2, 1);
            j1.d().g(this.f4715e);
        } catch (Exception e16) {
            m2.n("MicroMsg.ScanBoxWebData", e16, "requestDataFromServer exception", new Object[0]);
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException {
        String str2;
        Object[] objArr = new Object[4];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        objArr[2] = str;
        String str3 = null;
        objArr[3] = n1Var != null ? Integer.valueOf(n1Var.getType()) : null;
        m2.j("MicroMsg.ScanBoxWebData", "onSceneEnd errType: %d, errCode: %d, errMsg: %s, scene type: %s", objArr);
        if (kotlin.jvm.internal.o.b(n1Var, this.f4715e)) {
            qj1.f fVarM = this.f4714d.M();
            com.tencent.mm.plugin.scanner.model.d0 d0Var = this.f4715e;
            if (d0Var == null || (str2 = d0Var.f149510d) == null) {
                str2 = "";
            }
            if (d0Var != null) {
                com.tencent.mm.protobuf.f fVar = d0Var.f149512f.f66621b.f66604a;
                rh rhVar = fVar != null ? (rh) fVar : null;
                if (rhVar != null) {
                    str3 = rhVar.f409052d;
                }
            }
            fVarM.a(str2, i17, str, str3 != null ? str3 : "");
        }
    }
}
