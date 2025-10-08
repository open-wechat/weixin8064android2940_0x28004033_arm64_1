package com.tencent.mm.ui.chatting.component;

import android.os.SystemClock;
import com.tencent.wxmm.v2helper;

/* loaded from: classes7.dex */
public class p6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ un0.e f187919d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l6 f187920e;

    public p6(l6 l6Var, un0.e eVar) {
        this.f187920e = l6Var;
        this.f187919d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingServiceNotifyComponent", "pre sync", null);
        un0.e eVar = this.f187919d;
        if (((com.tencent.mm.storage.w8) eVar).e1()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingServiceNotifyComponent", "before sync", null);
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            boolean zG1 = ((com.tencent.mm.storage.w8) eVar).g1();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingServiceNotifyComponent", "syncNotifyRecord finish, ret: %b, cost: %d", Boolean.valueOf(zG1), Long.valueOf(jElapsedRealtime2));
            this.f187920e.getClass();
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.B(1584L, 0L, jElapsedRealtime2);
            g0Var.B(1584L, 1L, 1L);
            long j16 = jElapsedRealtime2 / 1000;
            int[] iArr = {5, 10, 20, 30, 40, 50, 60, 90, 180, v2helper.VOIP_ENC_HEIGHT_LV1, 600};
            if (j16 < 600) {
                int i17 = 0;
                while (true) {
                    if (i17 >= 11) {
                        i16 = 21;
                        break;
                    } else {
                        if (j16 < iArr[i17]) {
                            i16 = i17 + 21;
                            break;
                        }
                        i17++;
                    }
                }
            } else {
                i16 = 32;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1584L, i16, 1L);
        }
    }
}
