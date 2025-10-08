package com.tencent.mm.sandbox.updater;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.IBinder;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.service.MMService;
import com.tencent.mm.ui.MMActivity;
import eo.g0;
import iw1.d0;
import iw1.e0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import oy1.e;
import ps4.d;
import rs4.a1;
import rs4.c1;
import rs4.d1;
import rs4.w;
import rs4.w0;
import rs4.y0;
import rs4.z0;
import s3.j0;

/* loaded from: classes11.dex */
public class UpdaterService extends MMService {

    /* renamed from: p, reason: collision with root package name */
    public static UpdaterService f181849p = null;

    /* renamed from: q, reason: collision with root package name */
    public static long f181850q = 1800000;

    /* renamed from: i, reason: collision with root package name */
    public final Map f181851i = new HashMap();

    /* renamed from: m, reason: collision with root package name */
    public boolean f181852m = false;

    /* renamed from: n, reason: collision with root package name */
    public final e4 f181853n = new e4(new y0(this), true);

    /* renamed from: o, reason: collision with root package name */
    public a1 f181854o = null;

    @Override // com.tencent.mm.service.MMService
    public String b() {
        return "MicroMsg.XWeb.MM.UpdaterService";
    }

    @Override // com.tencent.mm.service.MMService
    public IBinder c(Intent intent) {
        return null;
    }

    @Override // com.tencent.mm.service.MMService
    public void d() {
        super.d();
        m2.j("MicroMsg.XWeb.MM.UpdaterService", "onCreate", null);
        d.a(hashCode(), this);
        f181849p = this;
        Map map = this.f181851i;
        ((HashMap) map).put(0, w0.f349337a);
        d1 d1Var = c1.f349250a;
        ((HashMap) map).put(4, d1Var);
        ((HashMap) map).put(5, d1Var);
        ((HashMap) map).put(6, d1Var);
        ((HashMap) map).put(7, d1Var);
        MMActivity.initLanguage(a3.f181960a);
        e4 e4Var = this.f181853n;
        long j16 = f181850q;
        e4Var.c(j16, j16);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        a1 a1Var = new a1();
        this.f181854o = a1Var;
        this.f182722f.registerReceiver(a1Var, intentFilter);
    }

    @Override // com.tencent.mm.service.MMService
    public void e() {
        m2.j("MicroMsg.XWeb.MM.UpdaterService", "onDestroy", null);
        this.f181853n.d();
        a1 a1Var = this.f181854o;
        if (a1Var != null) {
            try {
                this.f182722f.unregisterReceiver(a1Var);
            } catch (Exception e16) {
                m2.e("MicroMsg.XWeb.MM.UpdaterService", "unregisterReceiver(UpdaterService.ConnectivityReceiver) exception = %s", e16.getMessage());
            }
        }
        if (this.f181852m) {
            this.f182722f.stopForeground(true);
        }
        HashMap map = (HashMap) this.f181851i;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((w) it.next()).onDestroy();
        }
        map.clear();
        f181849p = null;
        d.b(hashCode(), this);
        super.e();
    }

    @Override // com.tencent.mm.service.MMService
    public void f(Intent intent, int i16) {
        m2.j("MicroMsg.XWeb.MM.UpdaterService", "onStart intent = %s", intent);
        k(intent);
    }

    @Override // com.tencent.mm.service.MMService
    public int g(Intent intent, int i16, int i17) {
        m2.j("MicroMsg.XWeb.MM.UpdaterService", "onStartCommand intent = %s", intent);
        if (intent != null && intent.getBooleanExtra("intent_extra_run_in_foreground", false)) {
            m2.j("MicroMsg.XWeb.MM.UpdaterService", "runServiceInForground", null);
            PendingIntent service = PendingIntent.getService(a3.f181960a, 0, new Intent(), g0.a(0));
            j0 j0Var = new j0(a3.f181960a, "reminder_channel_id");
            j0Var.m("updater service running forground");
            j0Var.B.when = System.currentTimeMillis();
            j0Var.g("Updater Service");
            j0Var.f("updater service running forground");
            j0Var.f351597g = service;
            this.f182722f.startForeground(0, j0Var.c());
            this.f181852m = true;
        }
        k(intent);
        return 2;
    }

    public final boolean j() {
        Map map = this.f181851i;
        if (((HashMap) map).size() > 0) {
            Iterator it = ((HashMap) map).values().iterator();
            while (it.hasNext()) {
                if (((w) it.next()).d()) {
                    m2.j("MicroMsg.XWeb.MM.UpdaterService", "checkAndTryStopSelf, dont stop, some download mgr still busy", null);
                    return false;
                }
            }
        }
        m2.j("MicroMsg.XWeb.MM.UpdaterService", "checkAndTryStopSelf, UpdaterService killed self", null);
        x3.i(new z0(this), 10000L);
        return true;
    }

    public final void k(Intent intent) {
        if (intent == null) {
            return;
        }
        int intExtra = intent.getIntExtra("intent_extra_download_type", 0);
        m2.j("MicroMsg.XWeb.MM.UpdaterService", "handleCommand, downloadType = %d", Integer.valueOf(intExtra));
        if (((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_sandbox_pss_opt_v2, 1) == 1) {
            if (intExtra == 1 || intExtra == 4 || intExtra == 7) {
                f181850q = 300000L;
            } else {
                f181850q = 1800000L;
            }
        }
        e4 e4Var = this.f181853n;
        e4Var.d();
        long j16 = f181850q;
        e4Var.c(j16, j16);
        f181850q = 1800000L;
        w wVar = (w) ((HashMap) this.f181851i).get(Integer.valueOf(intExtra));
        if (wVar != null) {
            boolean zE = wVar.e(intent);
            m2.j("MicroMsg.XWeb.MM.UpdaterService", "handleCommand ret = %b", Boolean.valueOf(zE));
            if (zE) {
                return;
            }
            j();
        }
    }
}
