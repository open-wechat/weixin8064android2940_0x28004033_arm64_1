package com.tencent.mm.plugin.voip.ui;

import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mars.Mars;
import com.tencent.mm.repairer.config.ilink_voip.RepairerConfigILinkVoIPEnable;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.w6;
import org.json.JSONArray;
import org.json.JSONObject;
import rg0.j1;
import tw4.u7;

/* loaded from: classes8.dex */
public final class q0 implements pp4.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f166936a;

    public q0(String str) {
        this.f166936a = str;
    }

    @Override // pp4.b0
    public final void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) throws Throwable {
        boolean z16;
        boolean z17;
        boolean z18 = false;
        if (iArr[0] != 0) {
            u7.m(a3.f181960a, "\u8bf7\u7ed9\u5b58\u50a8\u6743\u9650");
            return;
        }
        String str = this.f166936a;
        if (!w6.k(str)) {
            m2.e("MicroMsg.VoipAutomatedTestSetupShell", "config path doest not exist:" + str, null);
            return;
        }
        String strN = w6.N(str);
        m2.j("MicroMsg.VoipAutomatedTestSetupShell", "receive test config in path:" + str + ", config:" + strN, null);
        s0 s0Var = s0.f166940a;
        kotlin.jvm.internal.o.d(strN);
        try {
            j1.u().d().x(y2.USERINFO_VOIP_FACEBEAUTY_CUSTOM_STRING, new JSONObject(strN).getJSONObject(V2TXJSAdapterConstants.PUSHER_KEY_BEAUTY).toString());
            z16 = true;
        } catch (Exception e16) {
            m2.n("MicroMsg.VoipAutomatedTestSetupShell", e16, "parse config error", new Object[0]);
            z16 = false;
        }
        s0 s0Var2 = s0.f166940a;
        try {
            JSONArray jSONArray = new JSONObject(strN).getJSONArray("qos");
            JSONArray jSONArray2 = new JSONArray();
            kotlin.jvm.internal.o.d(jSONArray);
            ys4.c.d(jSONArray, new r0(jSONArray2));
            j1.u().d().x(y2.USERINFO_VOIP_QOS_CUSTOM_STRING, jSONArray2.toString());
            v55.c1.f378898a.p(v55.y.RepairerConfig_VOIP_TestEncodeParam_Int, 3);
            z17 = true;
        } catch (Exception e17) {
            m2.n("MicroMsg.VoipAutomatedTestSetupShell", e17, "parse config error", new Object[0]);
            z17 = false;
        }
        s0 s0Var3 = s0.f166940a;
        try {
            String strK = new RepairerConfigILinkVoIPEnable().k();
            int i17 = new JSONObject(strN).getInt(Mars.CerName_Ilink);
            v55.c1.f378898a.o(strK, Integer.valueOf(i17));
            m2.j("MicroMsg.VoipAutomatedTestSetupShell", "Saved config to repairer! (" + strK + '=' + i17 + ')', null);
            z18 = true;
        } catch (Exception e18) {
            m2.n("MicroMsg.VoipAutomatedTestSetupShell", e18, "parse config error", new Object[0]);
        }
        u7.m(a3.f181960a, "\u8bbe\u7f6e\u7f8e\u989c" + z16 + ",\u8bbe\u7f6eqos" + z17 + ",\u8bbe\u7f6eilink" + z18);
    }
}
