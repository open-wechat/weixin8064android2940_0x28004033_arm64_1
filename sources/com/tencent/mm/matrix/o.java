package com.tencent.mm.matrix;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import com.tencent.mm.matrix.strategy.MatrixStrategyNotifyBroadcast;
import com.tencent.mm.matrix.trigger.RemoteTrigger;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.Iterator;
import java.util.Queue;
import rd5.t0;
import vn.w0;

/* loaded from: classes11.dex */
public enum o implements m {
    INSTANCE;


    /* renamed from: p */
    public static boolean f64821p = false;

    /* renamed from: q */
    public static boolean f64822q = false;

    /* renamed from: d */
    public ml0.l f64824d = null;

    /* renamed from: e */
    public volatile boolean f64825e = false;

    /* renamed from: f */
    public volatile boolean f64826f = false;

    /* renamed from: g */
    public final r4 f64827g = r4.H("MatrixDelegate");

    /* renamed from: h */
    public de5.c f64828h = null;

    /* renamed from: i */
    public final Runnable f64829i = new w(this);

    /* renamed from: m */
    public final Handler f64830m = new Handler(Looper.getMainLooper());

    /* renamed from: n */
    public sh.d f64831n;

    o() {
    }

    public static void i(o oVar, String str, boolean z16) {
        oVar.getClass();
        Intent intent = new Intent();
        intent.setAction(str);
        intent.putExtra(str, z16);
        intent.setPackage(a3.f181961b);
        e0.a(a3.f181960a, intent);
        a3.f181960a.sendBroadcast(intent, MatrixStrategyNotifyBroadcast.f64836a);
    }

    public static void j() {
        r4.G().C("clicfg_normal_report", ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_normal_report, false));
        r4.G().C("clicfg_report_dropframe", ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_report_dropframe, true));
        r4.G().C("clicfg_report_frame", ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_report_frame, false));
        r4.G().C("clicfg_detect_syncbarrier_leak", ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_detect_syncbarrier_leak, false));
        r4.G().C("clicfg_matrix_base_swtich", ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_matrix_base_swtich, false));
        r4.G().C("clicfg_matrix_traceplugin_switch", ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_matrix_traceplugin_switch, true));
        r4.G().C("clicfg_matrix_trace_evil_method_switch", ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_matrix_trace_evil_method_switch, false));
        r4.G().C("clicfg_matrix_io_switch", ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_matrix_io_switch, false));
        r4.G().C("clicfg_matrix_new_frame_tracer_switch", ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_matrix_new_frame_tracer_switch, false));
        r4.G().C("clicfg_matrix_startup_tracer_switch", ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_matrix_startup_tracer_switch, false));
        r4.G().C("clicfg_matrix_trace_looper_printer_switch", ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_matrix_trace_looper_printer_switch, true));
        String str = Build.BRAND;
        boolean z16 = ((str.toLowerCase().contains("lenovo") && w0.m().toLowerCase().contains("tb")) || str.toLowerCase().contains("royole")) ? false : true;
        m2.j("MatrixDelegate", "cameraCacheDevice = " + z16, null);
        r4.G().C("clicfg_camera_util_use_cache_new", ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_camera_util_use_cache_new, true) && z16);
        r4.G().C("clicfg_voip_camera_info_use_cache_new", ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_voip_camera_info_use_cache_new, true) && z16);
        r4.G().C("clicfg_network_cache_wifi", ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_network_cache_wifi, true));
        r4.G().C("clicfg_network_cache_wap", ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_network_cache_wap, true));
        r4.G().C("clicfg_get_active_network_cache", ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_get_active_network_cache, true));
        r4.G().C("clicfg_record_history_msg", ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_record_history_msg, false));
        r4.G().C("clicfg_touch_event_tracer", ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_touch_event_tracer, false));
        r4.G().C("clicfg_idle_handler_tracer", ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_idle_handler_tracer, false));
        r4.G().C("clicfg_pthread_key_seq", ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_pthread_key_seq, false));
        r4.G().C("clicfg_matrix_settings_entrance", ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_matrix_settings_entrance, false));
        r4.G().x("mmkv_log_monitor_short_time_count", ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_log_monitor_short_time_count, 0));
        r4.G().x("mmkv_log_monitor_long_time_count", ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_log_monitor_long_time_count, 0));
        r4.G().x("mmkv_log_monitor_long_long_time_count", ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_log_monitor_long_long_time_count, 0));
    }

    public static boolean k() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        m2.j("MatrixDelegate", "[debugEnableEvilMethod] ret=%s", Boolean.FALSE);
        return false;
    }

    public final di.b h() {
        boolean zI = pg.a.i("clicfg_android_enable_memory_fork_lazy_dump_solid", true);
        if (pg.a.i("clicfg_android_enable_memory_fork_lazy_dump_v2_solid", true)) {
            m2.j("MatrixDelegate", "LAZY_FORK_ANALYZE_V2", null);
            return di.b.LAZY_FORK_ANALYZE_V2;
        }
        if (zI) {
            m2.j("MatrixDelegate", "LAZY_FORK_ANALYZE", null);
            return di.b.LAZY_FORK_ANALYZE;
        }
        m2.j("MatrixDelegate", "FORK_ANALYZE", null);
        return di.b.FORK_ANALYSE;
    }

    public void l(Queue queue) {
        StringBuilder sb6 = new StringBuilder();
        Iterator it = queue.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            i16++;
            sb6.append((ni.j) it.next());
            sb6.append("\n");
            if (i16 % 10 == 0) {
                m2.j("MatrixDelegate", "DumpDenseMsg, info = \n" + sb6.toString(), null);
                sb6 = new StringBuilder();
            }
        }
        m2.j("MatrixDelegate", "DumpDenseMsg, info.end = " + sb6.toString(), null);
    }

    public final boolean m() {
        boolean z16 = a3.q() || a3.v() || a3.m();
        m2.j("MatrixDelegate", "[isEnableActivityLeak] isEnable=%s", Boolean.valueOf(z16));
        return z16;
    }

    public final void n(boolean z16) {
        if (!this.f64825e) {
            m2.s("MatrixDelegate", "[onAppForeground] but matrix is never initialized, delay to notify!", null);
            this.f64826f = true;
            return;
        }
        Iterator it = pg.d.d().f326957a.iterator();
        while (it.hasNext()) {
            xh.b bVar = (xh.b) it.next();
            if (!(bVar instanceof ki.b) && !(bVar instanceof wg.u)) {
                bVar.a(z16);
            }
        }
        if (z16 && f64822q) {
            if (this.f64828h == null) {
                this.f64828h = ((t0) t0.f344539d).d(new s(this), 100L, 5000L);
                return;
            }
            return;
        }
        de5.c cVar = this.f64828h;
        if (cVar == null || cVar.isCancelled()) {
            return;
        }
        this.f64828h.cancel(true);
        this.f64828h = null;
    }

    public void o(pg.d dVar) {
        m2.j("MatrixDelegate", "onFinalJob", null);
        int i16 = p() ? this.f64827g.getInt("ENABLE_FPS_FLOAT", 0) : 0;
        Object[] objArr = new Object[2];
        objArr[0] = Boolean.valueOf(i16 == 1);
        objArr[1] = Integer.valueOf(i16);
        m2.j("MatrixDelegate", "[isEnableFpsFloat] enable=%s, value=%s", objArr);
        if (i16 == 1) {
            r4 r4Var = e0.f64702a;
            if (Settings.canDrawOverlays(a3.f181960a)) {
                x3.h(new t(this));
            }
        }
        ((t0) t0.f344539d).h(new u(this), "Matrix-Save-AccInfo");
        this.f64825e = true;
        if (this.f64826f) {
            n(com.tencent.mm.app.x.INSTANCE.f51246n);
        }
        ol0.f.f320425a = ol0.b.f320421d;
        ol0.f.f320427c = ol0.e.f320424d;
        ol0.f.f320428d = ol0.a.f320420d;
        ol0.f.f320429e = ol0.g.f320430d;
        try {
            if (!com.tencent.matrix.lifecycle.supervisor.d0.f34247k.d()) {
                RemoteTrigger remoteTrigger = RemoteTrigger.f64839d;
                remoteTrigger.getClass();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("com.tencent.mm.RemoteTrigger");
                if (eo.h.a(33)) {
                    a3.f181960a.registerReceiver(remoteTrigger, intentFilter, ConstantsAPI.WXApp.WXAPP_BROADCAST_PERMISSION, null);
                } else {
                    a3.f181960a.registerReceiver(remoteTrigger, intentFilter, ConstantsAPI.WXApp.WXAPP_BROADCAST_PERMISSION, null, 2);
                }
            }
        } catch (Throwable th6) {
            vi.j.d("MatrixDelegate", th6, "", new Object[0]);
        }
        if (m()) {
            p45.b.f324399d.c(new v(this));
        }
    }

    public boolean p() {
        if (vs4.c.a() || v9.f182561c) {
            return true;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return r4.G().i("clicfg_matrix_settings_entrance", false);
    }

    public String q(ni.j jVar) {
        String strSubstring;
        String strSubstring2;
        String string = jVar.toString();
        if (string.contains("(")) {
            strSubstring = string.substring(string.indexOf("(") + 1, string.indexOf(")"));
            strSubstring2 = string.substring(string.indexOf("}") + 2);
            if (!strSubstring2.equals("null") && string.contains("@")) {
                strSubstring2 = string.substring(string.indexOf("}") + 2, string.lastIndexOf("@"));
            }
        } else {
            strSubstring = "";
            strSubstring2 = "";
        }
        return strSubstring + " : " + strSubstring2;
    }
}
