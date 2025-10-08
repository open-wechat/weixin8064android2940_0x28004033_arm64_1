package com.tencent.mm.plugin.crashfix.patch.killself;

import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.app.x;
import com.tencent.mm.app.z;
import com.tencent.mm.autogen.events.KillSelfEvent;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dq1.f;
import iw1.d0;
import iw1.e0;
import oy1.e;

/* loaded from: classes6.dex */
public class b implements f {

    /* renamed from: a, reason: collision with root package name */
    public boolean f91247a = false;

    /* renamed from: b, reason: collision with root package name */
    public final String[] f91248b = {"com.tencent.mm.plugin.setting.ui.setting.SettingsSwitchAccountUI", "com.tencent.mm.plugin.setting.ui.setting.SettingDarkMode", "com.tencent.mm.app.WorkerProfile$", "com.tencent.mm.plugin.setting.ui.setting.SettingsFontUI"};

    @Override // dq1.f
    public boolean a(int i16) {
        return true;
    }

    @Override // dq1.f
    public boolean b() {
        x.INSTANCE.a(new a(this));
        final b0 b0Var = b0.f50648d;
        new IListener<KillSelfEvent>(b0Var) { // from class: com.tencent.mm.plugin.crashfix.patch.killself.KillSelfMonitor$2
            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                boolean z16 = false;
                if (((KillSelfEvent) iEvent).f51800g.f212607a != 0) {
                    return false;
                }
                b bVar = this.f91245d;
                if (bVar.f91247a) {
                    g0.INSTANCE.idkeyStat(1453L, 0L, 1L, false);
                } else {
                    g0.INSTANCE.idkeyStat(1453L, 1L, 1L, false);
                }
                m2.e("MicroMsg.KillSelfMonitor", "killSelf!" + bVar.f91247a, null);
                String str = "";
                for (StackTraceElement stackTraceElement : new Exception().getStackTrace()) {
                    str = str + stackTraceElement.toString() + "\n";
                }
                m2.e("MicroMsg.KillSelfMonitor", "stack:" + str, null);
                String[] strArr = bVar.f91248b;
                int length = strArr.length;
                int i16 = 0;
                while (true) {
                    if (i16 >= length) {
                        break;
                    }
                    if (str.contains(strArr[i16])) {
                        z16 = true;
                        break;
                    }
                    i16++;
                }
                if (!z16) {
                    if (((e) ((e0) n0.c(e0.class))).Na(d0.MI, true)) {
                        g0.INSTANCE.c(20683, z.f51272c, str, Integer.valueOf(bVar.f91247a ? 1 : -1));
                    }
                }
                return true;
            }
        }.alive();
        return true;
    }
}
