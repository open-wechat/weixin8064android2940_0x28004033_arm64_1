package com.tencent.mm.plugin.backup.roambackup;

import android.content.IntentFilter;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.repairer.config.roambackup.RepairerConfigRoamAutoBackupMsgBeforeTime;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class c2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f87157d;

    public c2(ArrayList arrayList) {
        this.f87157d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.wechat.aff.affroam.l1 l1VarB;
        i2 i2Var = i2.f87201a;
        StringBuilder sb6 = new StringBuilder("initAutoBackupEvent start, allPackages.size = ");
        ArrayList arrayList = this.f87157d;
        sb6.append(arrayList.size());
        m2.j("MM.RoamBackup.RoamServiceInitializer", sb6.toString(), null);
        long jBa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.c0.clicfg_roam_autobackup_check_interval, 900L);
        long jBa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.c0.clicfg_roam_autobackup_interval, 86400L);
        long j16 = v55.c1.f378898a.j(new RepairerConfigRoamAutoBackupMsgBeforeTime());
        m2.j("RoamBackupExpt", "Exp value of clicfg_roam_autobackup_msg_before_time is " + j16, null);
        m2.j("MM.RoamBackup.RoamServiceInitializer", "auto backup config: checkInterval=" + jBa + ", interval=" + jBa2 + ", reserveTime=" + j16, null);
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.tencent.wechat.aff.affroam.g gVar = (com.tencent.wechat.aff.affroam.g) it.next();
            kotlin.jvm.internal.o.g(gVar, "<this>");
            if (((gVar.f202446m & 1) != 0) && (l1VarB = u.f87310a.b(gVar.f202440d)) != null) {
                m2.j("MM.RoamBackup.RoamServiceInitializer", "setup auto backup event for package=" + gVar.f202440d, null);
                com.tencent.wechat.aff.affroam.e eVar = new com.tencent.wechat.aff.affroam.e();
                eVar.f202424h = gVar.f202446m;
                eVar.f202422f = 60L;
                eVar.f202421e = jBa;
                eVar.f202420d = jBa2;
                eVar.f202423g = j16;
                l1VarB.h(eVar);
            }
        }
        m2.j("MM.RoamBackup.RoamServiceInitializer", "initAutoBackupEvent done", null);
        if (i2.f87205e.compareAndSet(false, true)) {
            m2.j("MM.RoamBackup.RoamServiceInitializer", "register auto backup trigger listener", null);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.wifi.STATE_CHANGE");
            intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
            a3.f181960a.registerReceiver(i2.f87206f, intentFilter);
            AppUIForegroundOwner.INSTANCE.addLifecycleCallback(i2.f87207g);
        }
        i2.f87204d.set(false);
    }
}
