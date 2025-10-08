package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class t5 extends f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "gamelifeManager";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        j51.i iVar;
        com.tencent.mm.plugin.appbrand.t8 t8Var = (com.tencent.mm.plugin.appbrand.t8) lVar;
        if (t8Var == null || jSONObject == null) {
            return;
        }
        int iOptInt = jSONObject.optInt("functionType", -1);
        j51.i.f276892d.getClass();
        j51.i[] iVarArrValues = j51.i.values();
        int length = iVarArrValues.length;
        int i17 = 0;
        while (true) {
            if (i17 >= length) {
                iVar = null;
                break;
            }
            iVar = iVarArrValues[i17];
            iVar.getClass();
            if (iOptInt == 0) {
                break;
            } else {
                i17++;
            }
        }
        if ((iVar != null ? r5.f77979a[iVar.ordinal()] : -1) == 1) {
            com.tencent.mm.ipcinvoker.extension.l.a(com.tencent.mm.sdk.platformtools.z9.f182649a, IPCVoid.f64407d, q5.class, new s5(t8Var, i16, this));
        } else {
            t8Var.a(i16, "fail wrong functiontype");
        }
    }
}
