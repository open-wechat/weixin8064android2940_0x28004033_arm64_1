package com.tencent.mm.plugin.remittance.ui;

import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class p2 implements com.tencent.mm.plugin.lite.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f3 f148570a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l2 f148571b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.z0 f148572c;

    public p2(f3 f3Var, l2 l2Var, com.tencent.mm.plugin.remittance.model.z0 z0Var) {
        this.f148570a = f3Var;
        this.f148571b = l2Var;
        this.f148572c = z0Var;
    }

    @Override // com.tencent.mm.plugin.lite.r
    public final boolean onDispatch(long j16, String str, Object obj, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", "LiteAppStoreCallback called, instanceId: " + j16 + ", actionName: " + str + ", data: " + obj + ", callbackId: " + i16, null);
        if (kotlin.jvm.internal.o.b(str, "setSelectIndex") && (obj instanceof JSONObject)) {
            JSONArray jSONArrayOptJSONArray = ((JSONObject) obj).optJSONArray("selectIndexes");
            int iOptInt = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.optInt(0, 0) : 0;
            StringBuilder sb6 = new StringBuilder();
            com.tencent.mm.plugin.remittance.model.z0 z0Var = this.f148572c;
            sb6.append(z0Var.f147768s.f147495a);
            sb6.append(((com.tencent.mm.plugin.remittance.model.c1) z0Var.f147768s.f147498d.get(iOptInt)).f147491b);
            String string = sb6.toString();
            j2 j2Var = f3.f148392r;
            l2 l2Var = this.f148571b;
            f3 f3Var = this.f148570a;
            f3Var.K(l2Var, string);
            int i17 = z0Var.f147750a;
            f3.f148392r.a().putLong("TRANS_SELECTED_SHOP_" + i17, ((com.tencent.mm.plugin.remittance.model.c1) z0Var.f147768s.f147498d.get(iOptInt)).f147490a);
            k2 k2Var = f3Var.f148398h;
            if (k2Var != null) {
                ((HashMap) ((p5) k2Var).f148578a.O1).put(Integer.valueOf(i17), Long.valueOf(((com.tencent.mm.plugin.remittance.model.c1) z0Var.f147768s.f147498d.get(iOptInt)).f147490a));
            }
            h2 h2Var = f3Var.f148396f;
            if (h2Var != null) {
                ((n5) h2Var).a(f3Var.f148399i, z0Var);
            }
            f3Var.x(z0Var, true);
            f3Var.H(z0Var);
        }
        return false;
    }
}
