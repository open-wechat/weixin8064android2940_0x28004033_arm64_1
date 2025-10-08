package com.tencent.mm.plugin.appbrand.jsapi.picker;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes14.dex */
public class j0 implements ke1.t {

    /* renamed from: a */
    public final /* synthetic */ k0 f77855a;

    public j0(k0 k0Var) {
        this.f77855a = k0Var;
    }

    @Override // ke1.t
    public void a(boolean z16, Object obj) {
        String str = (String) obj;
        k0 k0Var = this.f77855a;
        ke1.b bVar = k0Var.f288792d;
        if (bVar != null) {
            bVar.h();
        }
        if (!z16) {
            k0Var.d("fail cancel", null);
        } else {
            if (x8.K0(str)) {
                k0Var.d("fail", null);
                return;
            }
            HashMap map = new HashMap(1);
            map.put("value", str);
            k0Var.d("ok", map);
        }
    }
}
