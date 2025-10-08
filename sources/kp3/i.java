package kp3;

import bv4.n0;
import com.tencent.mm.autogen.events.ConfigUpdatedEvent;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.a0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.m3;
import i40.g0;
import iw1.d0;
import iw1.e0;
import nt0.cc;
import r53.q3;
import wq4.b4;
import wq4.oh5;

/* loaded from: classes6.dex */
public class i extends n {
    public i() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        m3 m3Var;
        ConfigUpdatedEvent configUpdatedEvent = (ConfigUpdatedEvent) iEvent;
        if (configUpdatedEvent != null && (m3Var = configUpdatedEvent.f51420g) != null && !a0.c()) {
            if (!x8.K0(m3Var.f213570a) && m3Var.f213570a.startsWith("clicfg_settings_plugin_wetype_reddot")) {
                m2.j("MicroMsg.SubCoreSetting", "receive clicfg_settings_plugin_wetype_reddot config.", null);
                String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_settings_plugin_wetype_reddot, "", true);
                if (!x8.K0(strFa)) {
                    try {
                        b4 b4Var = new b4();
                        b4Var.f395286g = 10002;
                        oh5 oh5Var = new oh5();
                        oh5Var.f406577d = strFa;
                        oh5Var.f406578e = true;
                        b4Var.f395287h = oh5Var;
                        p0 p0Var = new p0(b4Var, false, false, false);
                        ((PluginMessengerFoundation) ((q3) n0.c(q3.class))).getClass();
                        cc.f314154a.v5(p0Var);
                    } catch (Exception e16) {
                        m2.n("MicroMsg.SubCoreSetting", e16, null, new Object[0]);
                    }
                }
            }
            if (!x8.K0(m3Var.f213570a) && m3Var.f213570a.startsWith("clicfg_settings_plugin_params")) {
                m2.j("MicroMsg.SubCoreSetting", "receive clicfg_settings_plugin_params config.", null);
                ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).Ia("wxalitebf3a88de4da873052ba340892dc97559", null);
            }
        }
        return false;
    }
}
