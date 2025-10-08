package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class t0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1504;
    public static final String NAME = "private_choosePoi";

    /* renamed from: g */
    public final int f76680g = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        if (t8Var == null) {
            return;
        }
        Activity activityP0 = t8Var.p0();
        kotlin.jvm.internal.o.f(activityP0, "getPageContext(...)");
        ue.h.a(activityP0).f(new s0(this, t8Var, i16));
        oq4.l.n(activityP0, "nearlife", ".ui.CheckInLifeUI", new Intent(), this.f76680g);
    }
}
