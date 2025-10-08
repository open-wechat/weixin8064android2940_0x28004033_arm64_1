package com.tencent.mm.plugin.voip.ui;

import android.content.Intent;
import com.tencent.mm.autogen.events.ShellExecEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import dl.lu;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class s0 {

    /* renamed from: b */
    public static JSONObject f166941b;

    /* renamed from: c */
    public static JSONObject f166942c;

    /* renamed from: a */
    public static final s0 f166940a = new s0();

    /* renamed from: d */
    public static final VoipAutomatedTestSetupShell$listener$1 f166943d = new IListener<ShellExecEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.voip.ui.VoipAutomatedTestSetupShell$listener$1
        {
            this.__eventId = -2024436119;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            ShellExecEvent event = (ShellExecEvent) iEvent;
            kotlin.jvm.internal.o.g(event, "event");
            if (!vs4.c.a()) {
                return true;
            }
            lu luVar = event.f52119g;
            if (!kotlin.jvm.internal.o.b(luVar.f213543b, "wechat.shell.SET_VOIP_SETTING_CUSTOM")) {
                return true;
            }
            s0 s0Var = s0.f166940a;
            Intent intent = luVar.f213542a;
            kotlin.jvm.internal.o.f(intent, "intent");
            String stringExtra = intent.getStringExtra("config_path");
            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
            pp4.u.j(a3.f181960a, 1, new q0(stringExtra), new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, null, null);
            return true;
        }
    };

    public final void a() {
        int i16 = v55.c1.f378898a.i(v55.y.RepairerConfig_VOIP_TestEncodeParam_Int, 0);
        JSONObject jSONObject = f166941b;
        JSONObject jSONObject2 = f166942c;
        String str = a3.f181960a.getExternalFilesDir(null) + "/voip_test_result.json";
        if (i16 == 0 || jSONObject == null || jSONObject2 == null) {
            return;
        }
        m2.j("MicroMsg.VoipAutomatedTestSetupShell", "write report to " + str, null);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("temperature", jSONObject);
        jSONObject3.put("render", jSONObject2);
        w6.h(str);
        w6.e(str);
        String string = jSONObject3.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        byte[] bytes = string.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        w6.T(str, bytes, 0, bytes.length);
        f166941b = null;
        f166942c = null;
    }
}
