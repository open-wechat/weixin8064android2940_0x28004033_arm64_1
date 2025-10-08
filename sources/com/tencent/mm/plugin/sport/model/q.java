package com.tencent.mm.plugin.sport.model;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;
import rg0.j1;
import wq4.tu6;

/* loaded from: classes14.dex */
public class q implements u0 {
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException {
        if (n1Var instanceof i) {
            j1.d().s(1947, t.f161925b);
            if (i16 == 0 && i17 == 0) {
                tu6 tu6Var = ((i) n1Var).f161904f;
                m2.j("MicroMsg.Sport.SportConfigLogic", "onSceneEnd config=%s", tu6Var.f411073d);
                String str2 = tu6Var.f411073d;
                if (!x8.K0(str2)) {
                    try {
                        t.f161926c = new JSONObject(str2);
                    } catch (Exception unused) {
                        t.f161926c = null;
                    }
                }
                try {
                    t.c().put("checkWeSportInstall", c0.e() ? 1 : 0);
                } catch (Exception unused2) {
                }
                String string = t.c().toString();
                z.f161938a.e("KEY_LAST_REQUEST_CONFIG_STRING", string);
                ((l14.r) n0.c(l14.r.class)).aa().c(string);
                ((t0) t0.f344539d).g(new p(this));
            }
        }
    }
}
