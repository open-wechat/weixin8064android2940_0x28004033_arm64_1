package com.tencent.mm.plugin.backup.backuppcmove;

import android.content.Intent;
import android.os.IBinder;
import com.tencent.mm.plugin.backup.backuppcui.BackupMigratePCUI;
import com.tencent.mm.plugin.backup.bakoldlogic.bakoldmodel.BakOldUSBService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.service.MMService;
import com.tencent.mm.ui.MMWizardActivity;
import fg1.c;
import fg1.d0;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;
import oq4.l;

/* loaded from: classes14.dex */
public class BackupPcService extends MMService {

    /* renamed from: i */
    public boolean f87037i = false;

    /* renamed from: m */
    public boolean f87038m = false;

    @Override // com.tencent.mm.service.MMService
    public String b() {
        return "MicroMsg.BackupPcService";
    }

    @Override // com.tencent.mm.service.MMService
    public IBinder c(Intent intent) {
        return null;
    }

    @Override // com.tencent.mm.service.MMService
    public void d() {
        m2.j("MicroMsg.BackupPcService", "onCreate.", null);
        super.d();
    }

    @Override // com.tencent.mm.service.MMService
    public void e() {
        super.e();
        m2.j("MicroMsg.BackupPcService", "onDestroy thread:" + Thread.currentThread().getName(), null);
    }

    @Override // com.tencent.mm.service.MMService
    public int g(Intent intent, int i16, int i17) {
        m2.j("MicroMsg.BackupPcService", "onStartCommand.", null);
        if (intent == null) {
            m2.s("MicroMsg.BackupPcService", "onStartCommand intent is null", null);
            return 2;
        }
        String stringExtra = intent.getStringExtra("url");
        String stringExtra2 = intent.getStringExtra("deviceName");
        if (x8.K0(stringExtra)) {
            m2.e("MicroMsg.BackupPcService", "onStartCommand url is null", null);
            stopSelf();
            return 2;
        }
        if (stringExtra.contains("mm.gj.qq.com")) {
            m2.j("MicroMsg.BackupPcService", "onStartCommand url from gj stop and start BakOldUSBService", null);
            l.A(new Intent(a3.f181960a, (Class<?>) BakOldUSBService.class).putExtra("url", intent.getStringExtra("url")).putExtra("isFromWifi", true));
            stopSelf();
            return 2;
        }
        this.f87037i = intent.getBooleanExtra("isFromWifi", false);
        this.f87038m = intent.getBooleanExtra("isMove", false);
        m2.j("MicroMsg.BackupPcService", "onStartCommand Broadcast url:%s, isFromWifi:%b, isMove:%b", stringExtra, Boolean.valueOf(this.f87037i), Boolean.valueOf(this.f87038m));
        if (this.f87038m || n8.h()) {
            x3.h(new d0(this, stringExtra, stringExtra2));
            return 2;
        }
        m2.e("MicroMsg.BackupPcService", "onStartCommand onStartCommand not in Login state", null);
        if (!c.i().j().i()) {
            Intent className = new Intent().setClassName(a3.f181960a, "com.tencent.mm.ui.LauncherUI");
            className.addFlags(335544320);
            className.putExtra("nofification_type", "back_to_pcmgr_notification");
            ArrayList arrayList = new ArrayList();
            arrayList.add(className);
            Collections.reverse(arrayList);
            a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/backup/backuppcmove/BackupPcService", "onStartCommand", "(Landroid/content/Intent;II)I", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            i((Intent) arrayList.get(0));
            a.f(this, "com/tencent/mm/plugin/backup/backuppcmove/BackupPcService", "onStartCommand", "(Landroid/content/Intent;II)I", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else if (!x8.l0(a3.f181960a).equals(BackupMigratePCUI.class.getName())) {
            Intent intent2 = new Intent(a3.f181960a, (Class<?>) BackupMigratePCUI.class);
            intent2.addFlags(335544320);
            intent2.putExtra("nofification_type", "back_to_pcmgr_notification");
            MMWizardActivity.O6(a3.f181960a, intent2);
        }
        return 2;
    }
}
