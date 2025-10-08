package fg1;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.plugin.backup.backuppcmove.BackupPcService;
import com.tencent.mm.plugin.backup.backuppcui.BackupMigratePCUI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import gf5.du;
import gf5.k3;
import hg1.s0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.function.Consumer;
import nt0.n8;
import rg0.j1;
import yy0.s1;
import yy0.t1;

/* loaded from: classes14.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f228994d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f228995e;

    public d0(BackupPcService backupPcService, String str, String str2) {
        this.f228994d = str;
        this.f228995e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        final d dVarJ = c.i().j();
        dVarJ.f228987p = true;
        String url = this.f228994d;
        String str = this.f228995e;
        m2.s("MicroMsg.BackupPcProcessMgr", "~~~~~~~~~~~~  start by url:%s, deviceName:%s", url, str);
        if (!x8.K0(str)) {
            String lowerCase = str.toLowerCase();
            if (lowerCase.contains("window")) {
                rg1.d.a("PairDevice", 1);
            } else if (lowerCase.contains(TPDownloadProxyEnum.USER_MAC)) {
                rg1.d.a("PairDevice", 2);
            } else if (lowerCase.contains(Platform.ANDROID)) {
                rg1.d.a("PairDevice", 3);
            } else if (lowerCase.contains("ios")) {
                rg1.d.a("PairDevice", 4);
            }
        }
        zf1.f.f444530g = 1;
        hg1.i.Y();
        dVarJ.f228986o = ((Integer) n8.b().q().m(y2.USERINFO_LOGIN_EXT_DEVICE_INFO_INT, 0)).intValue();
        Consumer consumer = new Consumer() { // from class: fg1.d$$a
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                String str2;
                hg1.j jVar = (hg1.j) obj;
                Boolean bool = Boolean.FALSE;
                d dVar = dVarJ;
                dVar.f228976e = bool;
                int i16 = jVar.f261370b;
                int i17 = jVar.f261371c;
                if (i16 != 0 || i17 != 0) {
                    m2.j("MicroMsg.BackupPcProcessMgr", "onGetConnectInfoEnd Error: other error[%d,%d,%s]", Integer.valueOf(i16), Integer.valueOf(i17), jVar.f261372d);
                    g0.INSTANCE.idkeyStat(400L, 111L, 1L, false);
                    if (i16 == 4 && i17 == -2011) {
                        m2.e("MicroMsg.BackupPcProcessMgr", "onGetConnectInfoEnd Error: INVALID URL", null);
                    }
                    c.i().e().f444539a = -5;
                    boolean z16 = x8.f182599a;
                    c.i().l().g(-5);
                    return;
                }
                du duVar = (du) jVar.f261369a;
                String str3 = (String) n8.b().q().l(2, null);
                boolean z17 = x8.f182599a;
                if (str3 == null) {
                    str3 = "";
                }
                if (!str3.equals(duVar.f())) {
                    m2.e("MicroMsg.BackupPcProcessMgr", "onGetConnectInfoEnd Error: not the same account", null);
                    c.i().e().f444539a = -5;
                    c.i().l().g(-5);
                    g0.INSTANCE.idkeyStat(400L, 112L, 1L, false);
                    return;
                }
                LinkedList linkedList = duVar.f239405m;
                if (linkedList == null || linkedList.isEmpty() || linkedList.getFirst() == null) {
                    Object[] objArr = new Object[2];
                    objArr[0] = Integer.valueOf(duVar.f239404i);
                    if (linkedList == null) {
                        str2 = "null";
                    } else {
                        str2 = "" + linkedList.size();
                    }
                    objArr[1] = str2;
                    m2.e("MicroMsg.BackupPcProcessMgr", "onGetConnectInfoEnd AddrList is empty! AddrCount[%d], AddrList size[%s]", objArr);
                    c.i().e().f444539a = -5;
                    c.i().l().g(-5);
                    g0.INSTANCE.idkeyStat(400L, 113L, 1L, false);
                    return;
                }
                if (duVar.g() != null) {
                    dVar.f228976e = Boolean.valueOf(duVar.g().indexOf("__migrateetargim__") > 0);
                }
                int i18 = duVar.f239410r;
                if (i18 == 100 || i18 == 101) {
                    dVar.f228976e = Boolean.TRUE;
                }
                rg1.b bVar = rg1.b.f345612a;
                if (i18 == 100) {
                    kotlin.jvm.internal.o.g(2, "value");
                    int i19 = t1.f440489a;
                    new s1().toString();
                    bVar.a(2, 1, dVar.f228981j);
                } else if (i18 == 101) {
                    kotlin.jvm.internal.o.g(3, "value");
                    int i26 = t1.f440489a;
                    new s1().toString();
                    bVar.a(3, 1, dVar.f228981j);
                }
                dVar.f228978g = duVar.f239410r;
                k3 k3Var = (k3) linkedList.getFirst();
                String ip5 = k3Var.getIp();
                int iIntValue = ((Integer) k3Var.f241511e.getFirst()).intValue();
                dVar.f228973b = duVar.i();
                dVar.f228974c = ip5;
                dVar.f228975d = iIntValue;
                m2.j("MicroMsg.BackupPcProcessMgr", "onGetConnectInfoEnd type:%d, scene:%d, wifiName:%s, ip:%s, port:%d", Integer.valueOf(duVar.f239403h), Integer.valueOf(duVar.f239410r), duVar.i(), ip5, Integer.valueOf(iIntValue));
                zf1.f.f444531h = duVar.d().f405660f.f181696a;
                c.i().f444534b = duVar.c();
                c.i().f444535c = duVar.b();
                c.i().f444536d = duVar.e();
                c.i().f444538f = duVar.d().f405660f.f181696a;
                hg1.i.f261355n = 1;
                c.i().f();
                kotlin.jvm.internal.o.g(0, "value");
                int i27 = t1.f440489a;
                new s1().toString();
                hg1.i.f261361t = dVar.f228992u;
                hg1.i.f261353i = dVar.f228989r;
                hg1.i.f261354m = c.i().h();
                c.i().e().f444539a = 1;
                if (!dVar.f228976e.booleanValue()) {
                    Intent className = new Intent().setClassName(a3.f181960a, "com.tencent.mm.ui.LauncherUI");
                    className.addFlags(335544320);
                    className.putExtra("nofification_type", "back_to_pcmgr_notification");
                    Context context = a3.f181960a;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(className);
                    Collections.reverse(arrayList);
                    ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/backup/backuppcmove/BackupPcProcessMgr", "startConnectPc", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(context, "com/tencent/mm/plugin/backup/backuppcmove/BackupPcProcessMgr", "startConnectPc", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    c.i();
                    SharedPreferences.Editor editorEdit = zf1.f.d().edit();
                    editorEdit.putInt("BACKUP_PC_CHOOSE_SELECT_TIME_MODE", 0);
                    editorEdit.putInt("BACKUP_PC_CHOOSE_SELECT_CONTENT_TYPE", 0);
                    editorEdit.putLong("BACKUP_PC_CHOOSE_SELECT_START_TIME", 0L);
                    editorEdit.putLong("BACKUP_PC_CHOOSE_SELECT_END_TIME", 0L);
                    editorEdit.commit();
                } else if (!x8.l0(a3.f181960a).equals(BackupMigratePCUI.class.getName())) {
                    Intent intent = new Intent(a3.f181960a, (Class<?>) BackupMigratePCUI.class);
                    intent.addFlags(335544320);
                    intent.putExtra("nofification_type", "back_to_pcmgr_notification");
                    Context context2 = a3.f181960a;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent);
                    Collections.reverse(arrayList2);
                    ie0.a.d(context2, arrayList2.toArray(), "com/tencent/mm/plugin/backup/backuppcmove/BackupPcProcessMgr", "startConnectPc", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context2.startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(context2, "com/tencent/mm/plugin/backup/backuppcmove/BackupPcProcessMgr", "startConnectPc", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
                dVar.f228979h = false;
                m2.j("MicroMsg.BackupPcProcessMgr", "startConnectPc, PC ip:%s, PC wifi:%s, Phone wifi:%s", dVar.f228974c, dVar.f228973b, zf1.l.A(a3.f181960a));
                d.f228971v = 2;
                dVar.l();
            }
        };
        kotlin.jvm.internal.o.g(url, "url");
        LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
        if (lifecycleScope != null) {
            kotlinx.coroutines.l.d(lifecycleScope, null, null, new hg1.v(url, consumer, null), 3, null);
        } else {
            consumer.accept(new hg1.j(null, 3, -1, "No account scope"));
        }
        if (dVarJ.f228977f != 2) {
            hg1.i.f261357p = new s0(dVarJ.f228990s);
        }
        dVarJ.f228977f = 1;
    }
}
