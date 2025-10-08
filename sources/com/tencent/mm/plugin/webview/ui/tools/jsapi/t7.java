package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import java.util.HashMap;
import wq4.f65;
import wq4.l23;

/* loaded from: classes.dex */
public class t7 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175310d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f175311e;

    public t7(y0 y0Var, gj4.y2 y2Var) {
        this.f175311e = y0Var;
        this.f175310d = y2Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        l23 l23Var;
        f65 f65Var;
        com.tencent.mm.protobuf.f fVar;
        rg0.j1.n().f345592b.s(z41.w.CTRL_INDEX, this);
        int i18 = -1;
        String str2 = "getEnterpriseChat:fail";
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.modelbase.o oVar = ((bu0.q2) n1Var).f17925e;
            l23Var = (oVar == null || (fVar = oVar.f66621b.f66604a) == null) ? null : (l23) fVar;
            if (l23Var != null && (f65Var = l23Var.f403684d) != null) {
                i18 = f65Var.f398833d;
                String str3 = f65Var.f398834e;
                if (str3 != null && str3.length() > 0) {
                    str2 = "getEnterpriseChat:fail_" + l23Var.f403684d.f398834e;
                }
            }
        } else {
            l23Var = null;
        }
        gj4.y2 y2Var = this.f175310d;
        y0 y0Var = this.f175311e;
        if (i18 != 0) {
            y0Var.j5(y2Var, str2, null);
            return;
        }
        HashMap map = new HashMap();
        map.put("result", l23Var.f403685e);
        y0Var.j5(y2Var, "getEnterpriseChat:ok", map);
    }
}
