package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class h extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 938;
    public static final String NAME = "choosePoi";

    /* renamed from: g, reason: collision with root package name */
    public final int f76642g = je.a.a(je.a.f279550a);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        if (t8Var == null) {
            return;
        }
        Activity activityP0 = t8Var.p0();
        kotlin.jvm.internal.o.f(activityP0, "getPageContext(...)");
        ue.h.a(activityP0).f(new g(this, t8Var, i16));
        oq4.l.n(activityP0, "nearlife", ".ui.CheckInLifeUI", new Intent(), this.f76642g);
    }
}
