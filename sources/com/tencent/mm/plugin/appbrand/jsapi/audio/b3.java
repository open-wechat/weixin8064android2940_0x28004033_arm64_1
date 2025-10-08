package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.app.Activity;
import com.tencent.mm.plugin.appbrand.i6;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.x3;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class b3 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 31;
    public static final String NAME = "startRecord";

    /* renamed from: m */
    public static volatile String f74706m;

    /* renamed from: g */
    public JsApiStartRecordVoice$StartRecordVoice f74707g;

    /* renamed from: h */
    public p5 f74708h;

    /* renamed from: i */
    public cb1.w0 f74709i;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /* renamed from: C */
    public void A(t8 t8Var, JSONObject jSONObject, int i16) {
        boolean zA;
        ib1.e1.a(t8Var.getAppId(), new x2(this, t8Var, jSONObject, i16));
        Activity activity = t8Var.getF139119d() instanceof Activity ? (Activity) t8Var.getF139119d() : null;
        if (activity == null) {
            t8Var.a(i16, o("fail"));
            zA = false;
        } else {
            zA = ue.u.a(activity, t8Var, "android.permission.RECORD_AUDIO", 116, "", "");
            if (zA) {
                ib1.e1.c(t8Var.getAppId());
            }
        }
        if (!zA) {
            t8Var.a(i16, o("fail"));
            return;
        }
        com.tencent.mm.plugin.appbrand.page.g3 g3VarD0 = t8Var.getRuntime().d0();
        if (g3VarD0.getCurrentPage() == null || g3VarD0.getCurrentPage().getCurrentPageView() == null) {
            t8Var.a(i16, o("fail"));
            return;
        }
        if (f74706m != null) {
            t8Var.a(i16, o("fail:audio is recording, don't start record again"));
            return;
        }
        this.f74708h = g3VarD0.getCurrentPage().getCurrentPageView();
        int i17 = 60;
        int iOptInt = jSONObject.optInt("duration", 60);
        if (iOptInt <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiStartRecordVoice", "duration is invalid, less than 0", null);
        } else {
            i17 = iOptInt;
        }
        if (i17 > 600) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiStartRecordVoice", "duration is invalid, more than %d", 600);
            i17 = 600;
        }
        this.f74708h.x(new u2(this, t8Var));
        this.f74708h.f(new v2(this, t8Var));
        JsApiStartRecordVoice$StartRecordVoice jsApiStartRecordVoice$StartRecordVoice = new JsApiStartRecordVoice$StartRecordVoice(this, t8Var, i17, i16);
        this.f74707g = jsApiStartRecordVoice$StartRecordVoice;
        f74706m = jsApiStartRecordVoice$StartRecordVoice.f74662m;
        this.f74707g.d();
        D(true);
    }

    public final void D(boolean z16) {
        if (this.f74708h == null) {
            return;
        }
        if (!x3.e()) {
            x3.h(new w2(this, z16));
            return;
        }
        if (z16) {
            this.f74709i = cb1.c.a(this.f74708h.getRuntime()).i(cb1.d.VOICE);
            i6.a(this.f74708h.getAppId()).f73907c = this.f74709i;
        } else {
            cb1.w0 w0Var = this.f74709i;
            if (w0Var != null) {
                w0Var.dismiss();
                this.f74709i = null;
            }
        }
    }
}
