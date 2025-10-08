package ur;

import android.content.Context;
import android.os.Environment;
import com.tencent.mm.app.b5;
import com.tencent.mm.app.m6;
import com.tencent.mm.app.n7;
import com.tencent.mm.autogen.events.DismissAllSendFailNotificationEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.api.TPPlayerMsg;
import java.io.File;
import tq4.lf;

@cv4.b
/* loaded from: classes10.dex */
public class w0 extends bv4.w {
    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((du.a) ((eu.g0) bv4.n0.c(eu.g0.class))).getClass();
        File file = ky2.c0.f294553a;
        if (!((vg0.c) rg0.j1.p().a()).a()) {
            throw new IllegalStateException("Only main process can call this method.");
        }
        try {
            if (!ky2.c0.f294554b) {
                try {
                    ky2.c0.a();
                    ky2.c0.f294554b = true;
                } catch (Throwable th6) {
                    b5.d("MicroMsg.TinkerRollbackStatistic", th6, "[-] Fail to initialize.", new Object[0]);
                    ky2.c0.f294554b = false;
                }
            }
            int iIntValue = Integer.decode(vj0.a.f383343c).intValue();
            int i16 = com.tencent.mm.sdk.platformtools.z.f182623h;
            int i17 = ky2.c0.f294555c;
            if (iIntValue != i17) {
                b5.e("MicroMsg.TinkerRollbackStatistic", "[+] Basepack was reinstalled, clientversion: [0x%x]=>[0x%x]", Integer.valueOf(i17), Integer.valueOf(iIntValue));
                ky2.c0.b(iIntValue, i16);
            } else if (i16 != iIntValue) {
                b5.e("MicroMsg.TinkerRollbackStatistic", "[+] Patch was loaded, clientversion: [0x%x]=>[0x%x]", Integer.valueOf(iIntValue), Integer.valueOf(i16));
                ky2.c0.b(iIntValue, i16);
            } else {
                int i18 = ky2.c0.f294556d;
                if (i16 != i18) {
                    b5.f("MicroMsg.TinkerRollbackStatistic", "[+] Patch was rollbacked, clientversion: [0x%x]=>[0x%x]", Integer.valueOf(i18), Integer.valueOf(i16));
                    b5.a(q81.b.CTRL_INDEX, 0, 1);
                    ky2.c0.b(iIntValue, i16);
                }
            }
        } catch (Throwable th7) {
            b5.d("MicroMsg.TinkerRollbackStatistic", th7, "[-] Error happened.", new Object[0]);
        }
        new DismissAllSendFailNotificationEvent().e();
        new m6().c();
        if (!eo.i.b()) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(340L, eo.h.c(19) ? 5L : 6L, 1L, false);
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(eo.h.c(19) ? TPPlayerMsg.TP_PLAYER_INFO_LONG0_PREPARE_TIMEOUT : 5002);
            objArr[1] = String.format("%s;%s;%s", vj0.b.f0(), Environment.getExternalStorageDirectory().getAbsolutePath(), eo.m.b().getAbsolutePath());
            g0Var.c(11098, objArr);
        }
        m2.j("LegacyWorkProfileAsyncService", "start time check WorkerProfile oncreate use time :%d, launcherisFirst :%b channel:%d cv:%d. topActivityName:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Boolean.valueOf(n7.f50964g), Integer.valueOf(com.tencent.mm.sdk.platformtools.a0.f181947b), Integer.valueOf(lf.f366626g), x8.m0(a3.f181960a));
    }
}
