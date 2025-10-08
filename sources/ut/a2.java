package ut;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.backup.backuppcmove.BackupPcService;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.LauncherUI;
import gf5.du;
import java.util.Map;
import java.util.function.Consumer;
import nt0.ac;
import nt0.kc;

/* loaded from: classes9.dex */
public class a2 implements ac {
    @Override // nt0.ac
    public void D0(com.tencent.mm.modelbase.p0 p0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BackupCore.BackupToPc", "sysMsgListener onreceive sysmsg", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(400L, 0L, 1L, false);
        Map mapC = da.c(yy0.j1.g(p0Var.f66635a.f395287h), "sysmsg", null);
        if (kc.a() - (p0Var.f66635a.f395291o * 1000) > 60000) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BackupCore.BackupToPc", "notify delaytime > 1min ignore", null);
            return;
        }
        final String url = (String) mapC.get(".sysmsg.MMBakChatNotify.url");
        final String str = (String) mapC.get(".sysmsg.MMBakChatNotify.pcdevicetype");
        if (x8.K0(url)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BackupCore.BackupToPc", "MMBakChatNotify url is null", null);
            return;
        }
        kotlin.jvm.internal.o.g(1, "value");
        int i16 = yy0.t1.f440489a;
        new yy0.s1().toString();
        if (!((sg1.s1) ((tt.v) bv4.n0.c(tt.v.class))).da()) {
            b(url, str);
            return;
        }
        Consumer consumer = new Consumer() { // from class: ut.a2$$a
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                final a2 a2Var = this.f375445a;
                final String str2 = url;
                final String str3 = str;
                hg1.j jVar = (hg1.j) obj;
                a2Var.getClass();
                final du duVar = (du) jVar.f261369a;
                if (jVar.f261370b == 0 && jVar.f261371c == 0 && duVar != null) {
                    ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: ut.a2$$b
                        @Override // java.lang.Runnable
                        public final void run() throws IllegalAccessException {
                            a2 a2Var2 = a2Var;
                            a2Var2.getClass();
                            du duVar2 = duVar;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BackupCore.BackupToPc", "[onRecieveMsg] Scene=%d", Integer.valueOf(duVar2.f239410r));
                            int i17 = duVar2.f239410r;
                            if (i17 != 100 && i17 != 101 && i17 != 102) {
                                a2Var2.b(str2, str3);
                                return;
                            }
                            Context launcherUI = LauncherUI.getInstance();
                            if (launcherUI == null) {
                                launcherUI = com.tencent.mm.sdk.platformtools.a3.f181960a;
                            }
                            ((sg1.s1) ((tt.v) bv4.n0.c(tt.v.class))).ga(launcherUI, duVar2);
                        }
                    });
                }
            }
        };
        kotlin.jvm.internal.o.g(url, "url");
        LifecycleScope lifecycleScope = rg0.j1.b().f345549g.f345451e;
        if (lifecycleScope != null) {
            kotlinx.coroutines.l.d(lifecycleScope, null, null, new hg1.v(url, consumer, null), 3, null);
        } else {
            consumer.accept(new hg1.j(null, 3, -1, "No account scope"));
        }
    }

    @Override // nt0.ac
    public void U0(com.tencent.mm.modelbase.r0 r0Var) {
    }

    public final void b(String str, String str2) {
        Intent intent = new Intent(com.tencent.mm.sdk.platformtools.a3.f181960a, (Class<?>) BackupPcService.class);
        Intent intentF = x8.f(com.tencent.mm.sdk.platformtools.a3.f181960a, intent);
        if (intentF != null) {
            intent = intentF;
        }
        oq4.l.A(intent.putExtra("url", str).putExtra("isFromWifi", true).putExtra("deviceName", str2));
    }
}
