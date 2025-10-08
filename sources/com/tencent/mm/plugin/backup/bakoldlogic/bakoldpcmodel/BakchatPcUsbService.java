package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcmodel;

import android.content.Intent;
import android.os.IBinder;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcmodel.BakchatPcUsbService;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.service.MMService;
import gf5.du;
import hg1.i;
import hg1.j;
import hg1.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Consumer;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import ng1.a;
import nt0.n8;
import rg0.j1;

/* loaded from: classes14.dex */
public class BakchatPcUsbService extends MMService implements u0 {

    /* renamed from: i, reason: collision with root package name */
    public boolean f87060i = false;

    @Override // com.tencent.mm.service.MMService
    public String b() {
        return "MicroMsg.BakchatPcUsbService";
    }

    @Override // com.tencent.mm.service.MMService
    public IBinder c(Intent intent) {
        return null;
    }

    @Override // com.tencent.mm.service.MMService
    public void d() {
        m2.j("MicroMsg.BakchatPcUsbService", "onCreate()", null);
        super.d();
        i.L(1, this);
    }

    @Override // com.tencent.mm.service.MMService
    public void e() {
        i.V(1, this);
        super.e();
        m2.j("MicroMsg.BakchatPcUsbService", "onDestroy" + Thread.currentThread().getName(), null);
    }

    @Override // com.tencent.mm.service.MMService
    public int g(Intent intent, int i16, int i17) {
        m2.j("MicroMsg.BakchatPcUsbService", "onStartCommand()", null);
        if (intent == null) {
            m2.s("MicroMsg.BakchatPcUsbService", "onStartCommand intent is null", null);
            return 2;
        }
        String url = intent.getStringExtra("url");
        if (x8.K0(url)) {
            m2.e("MicroMsg.BakchatPcUsbService", "onStartCommand url is null", null);
            stopSelf();
            return 2;
        }
        boolean booleanExtra = intent.getBooleanExtra("isFromWifi", false);
        this.f87060i = booleanExtra;
        m2.j("MicroMsg.BakchatPcUsbService", "Broadcast url:%s, isFromWifi:%b", url, Boolean.valueOf(booleanExtra));
        a.h().j().a();
        a.h().j().f311091a = this.f87060i ? 2 : 1;
        if (n8.h()) {
            Consumer consumer = new Consumer() { // from class: ng1.v$$a
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    hg1.j jVar = (hg1.j) obj;
                    BakchatPcUsbService bakchatPcUsbService = this.f311131a;
                    bakchatPcUsbService.getClass();
                    du duVar = (du) jVar.f261369a;
                    int i18 = jVar.f261371c;
                    int i19 = jVar.f261370b;
                    if (i19 != 0 || i18 != 0 || duVar == null) {
                        a.h().j().f311092b = 2;
                        a.h().j().a();
                        if (i19 == 4 && i18 == -2011) {
                            m2.j("MicroMsg.BakchatPcUsbService", "getConnect info: INVALID URL", null);
                        } else {
                            m2.j("MicroMsg.BakchatPcUsbService", "getConnect info other error", null);
                        }
                        a.h().k().k();
                        bakchatPcUsbService.stopSelf();
                        return;
                    }
                    zf1.f.f444531h = duVar.d().f405660f.f181696a;
                    if (bakchatPcUsbService.f87060i) {
                        m2.j("MicroMsg.BakchatPcUsbService", "from wifi, reconnect", null);
                        a.h().i().h();
                    }
                    if (!bakchatPcUsbService.f87060i && duVar.f239403h == 1) {
                        m2.e("MicroMsg.BakchatPcUsbService", "broast from usb but type is wifi, url may be fake!!!!", null);
                        bakchatPcUsbService.stopSelf();
                        return;
                    }
                    a.h().f444534b = duVar.c();
                    a.h().f444535c = duVar.b();
                    a.h().f444536d = duVar.e();
                    u uVarK = a.h().k();
                    String strG = duVar.g();
                    String strF = duVar.f();
                    uVarK.f311126o = strG;
                    uVarK.f311127p = strF;
                    hg1.i.f261353i = a.h().k();
                    hg1.i.f261354m = a.h().i();
                    hg1.i.f261355n = 1;
                    a.h().i().g(duVar.f239403h, duVar.f239405m);
                }
            };
            o.g(url, "url");
            LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
            if (lifecycleScope != null) {
                l.d(lifecycleScope, null, null, new v(url, consumer, null), 3, null);
            } else {
                consumer.accept(new j(null, 3, -1, "No account scope"));
            }
            return 2;
        }
        m2.e("MicroMsg.BakchatPcUsbService", "onStartCommand not in Login state", null);
        Intent className = new Intent().setClassName(a3.f181960a, "com.tencent.mm.ui.LauncherUI");
        className.addFlags(335544320);
        className.putExtra("nofification_type", "back_to_pcmgr_notification");
        ArrayList arrayList = new ArrayList();
        arrayList.add(className);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/backup/bakoldlogic/bakoldpcmodel/BakchatPcUsbService", "onStartCommand", "(Landroid/content/Intent;II)I", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        i((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/backup/bakoldlogic/bakoldpcmodel/BakchatPcUsbService", "onStartCommand", "(Landroid/content/Intent;II)I", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return 2;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof i) {
            if (n1Var.getType() == 1 && i16 == 0 && i17 == 0) {
                Intent className = new Intent().setClassName(a3.f181960a, "com.tencent.mm.ui.LauncherUI");
                className.addFlags(335544320);
                className.putExtra("nofification_type", "back_to_pcmgr_notification");
                ArrayList arrayList = new ArrayList();
                arrayList.add(className);
                Collections.reverse(arrayList);
                ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/backup/bakoldlogic/bakoldpcmodel/BakchatPcUsbService", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                i((Intent) arrayList.get(0));
                ie0.a.f(this, "com/tencent/mm/plugin/backup/bakoldlogic/bakoldpcmodel/BakchatPcUsbService", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
            stopSelf();
        }
    }
}
