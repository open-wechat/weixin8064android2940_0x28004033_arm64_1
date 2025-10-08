package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.app.ProgressDialog;
import com.tencent.mm.autogen.events.ExtTranslateVoiceEvent;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class y6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ExtTranslateVoiceEvent f175486d;

    /* renamed from: e */
    public final /* synthetic */ z6 f175487e;

    public y6(z6 z6Var, ExtTranslateVoiceEvent extTranslateVoiceEvent) {
        this.f175487e = z6Var;
        this.f175486d = extTranslateVoiceEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExtTranslateVoiceEvent extTranslateVoiceEvent = this.f175486d;
        if (extTranslateVoiceEvent.f51562h.f214629b) {
            z6 z6Var = this.f175487e;
            ProgressDialog progressDialog = z6Var.f175518h.f175435g;
            if (progressDialog != null) {
                progressDialog.dismiss();
                z6Var.f175518h.f175435g = null;
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(extTranslateVoiceEvent.f51562h.f214628a)) {
                z6Var.f175518h.j5(z6Var.f175515e, "translateVoice:fail", null);
                return;
            }
            HashMap map = new HashMap();
            map.put("translateResult", extTranslateVoiceEvent.f51562h.f214628a);
            z6Var.f175518h.j5(z6Var.f175515e, "translateVoice:ok", map);
        }
    }
}
