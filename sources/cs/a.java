package cs;

import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

@cv4.b
/* loaded from: classes9.dex */
public class a extends bv4.w implements rd3.f {
    public com.tencent.mm.pluginsdk.model.app.m aa(String str) {
        if (j1.a()) {
            return qd3.p.sa().G0(str);
        }
        return null;
    }

    public void da(String str) {
        qd3.p.ma().f(str);
    }

    public void fa(com.tencent.mm.pluginsdk.model.app.m mVar) {
        com.tencent.mm.pluginsdk.model.app.z zVarSa = qd3.p.sa();
        zVarSa.getClass();
        if (mVar == null || mVar.field_status == 5) {
            return;
        }
        mVar.field_status = 3;
        m2.j("MicroMsg.AppInfoStorage", "setBlack package name = %s", mVar.field_packageName);
        zVarSa.update(mVar, new String[0]);
    }
}
