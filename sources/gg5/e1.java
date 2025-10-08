package gg5;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class e1 {

    /* renamed from: a, reason: collision with root package name */
    public static HashSet f246911a;

    static {
        d("cmd", false, new p1());
        c("enable_remote_debug", "inspector", false, new a2());
        d("show_webview_version", false, new l2());
        c("ignore_crash_watch", "ignore_crashwatch", true, new w2());
        d("reset_crash_count", true, new h3());
        d("clear_cache", false, new k3());
        d("clear_old_version", false, new l3());
        d("clear_all_version", false, new m3());
        c("check_update", "check_xwalk_update", false, new n3());
        d("check_plugin_update", false, new f1());
        c("set_gray_value", "set_grayvalue", false, new g1());
        d("set_config_url", false, new h1());
        d("set_plugin_config_url", false, new i1());
        c("clear_config_timestamp", "clear_config_time_stamp", false, new j1());
        d("clear_schedule", false, new k1());
        d("clear_test_setting", false, new l1());
        d("enable_check_storage", false, new m1());
        d("reset_webview_kind", false, new n1());
        d("reset_webview_kind_sys", false, new o1());
        d("reset_webview_kind_xweb", false, new q1());
        d("set_mm_config", false, new r1());
        c("set_tools_config", "set_web_config", false, new s1());
        d("set_appbrand_config", false, new t1());
        d("mm_webview_mode", false, new u1());
        d("check_files", false, new v1());
        d("multi_profile_mode", false, new w1());
        d("install_embed_core", false, new x1());
        d("enable_new_debug_page", true, new y1());
        d("enable_show_version", true, new z1());
        d("enable_test_base_config", true, new b2());
        c("enable_show_fps", "show_fps", true, new c2());
        c("enable_show_save_page", "save_page", true, new d2());
        d("load_saved_page", true, new e2());
        d("clear_saved_page", true, new f2());
        d("clear_config_commands", true, new g2());
        d("recheck_config_commands", true, new h2());
        d("kill_gpu_process", true, new i2());
        d("kill_render_process", true, new j2());
        d("kill_child_process", true, new k2());
        d("kill_tools_process", true, new m2());
        d("kill_all_process", true, new n2());
        d("revert_to_apk", true, new o2());
        c("set_apk_version", "set_apkver", true, new p2());
        c("load_cache_package", "load_local_xwalk", true, new q2());
        d("load_sdcard_package", true, new r2());
        d("enable_forbid_download_code", true, new s2());
        d("enable_check_thread", true, new t2());
        d("delete_origin", true, new u2());
        d("gpu_native_crash", true, new v2());
        d("gpu_java_crash", true, new x2());
        d("render_native_crash", true, new y2());
        d("browser_native_crash", true, new z2());
        d("set_dark_mode", true, new a3());
        d("enable_debug_package", true, new b3());
        d("enable_auto_check_update", true, new c3());
        d("set_runtime_config", true, new d3());
        d("clear_all_plugin", true, new e3());
        d("install_embed_plugin", true, new f3());
        d("set_force_use_office_reader", true, new g3());
        d("disable_file_reader_cache", true, new i3());
        d("disable_file_reader_crash_detect", true, new j3());
    }

    public static wf5.c a(String str) {
        if (f246911a == null || TextUtils.isEmpty(str)) {
            return null;
        }
        Iterator it = f246911a.iterator();
        while (it.hasNext()) {
            wf5.c cVar = (wf5.c) it.next();
            if (cVar.f391785a.equals(str) || str.equals(cVar.f391786b)) {
                return cVar;
            }
        }
        return null;
    }

    public static wf5.a b(final Bundle bundle, final wf5.l lVar) {
        boolean z16;
        boolean z17;
        int i16 = bundle.getInt(oa.b.SOURCE, 0);
        String string = bundle.getString("command", null);
        if (!(string != null && (string.startsWith("https://debugxweb.qq.com") || string.startsWith("http://debugxweb.qq.com")))) {
            w3.g("XWebCommandHandler", "handleCommand, no need handle, source:" + wf5.b.values()[i16] + ", command:" + string);
            return wf5.a.a();
        }
        com.tencent.xweb.u0 u0Var = com.tencent.xweb.t0.f204586a;
        if (u0Var.a()) {
            z16 = true;
        } else {
            eg5.k kVar = XWalkEnvironment.f321767a;
            z16 = false;
        }
        if (z16) {
            z17 = true;
        } else {
            ValueCallback valueCallback = new ValueCallback() { // from class: gg5.e1$$a
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    if (((Boolean) obj).booleanValue()) {
                        Handler handler = new Handler(Looper.getMainLooper());
                        final Bundle bundle2 = bundle;
                        final wf5.l lVar2 = lVar;
                        handler.post(new Runnable() { // from class: gg5.e1$$b
                            @Override // java.lang.Runnable
                            public final void run() {
                                e1.b(bundle2, lVar2);
                            }
                        });
                    }
                }
            };
            if (x3.f().getBoolean("bEnableOpenDebugURL", false)) {
                if (System.currentTimeMillis() - x3.f().getLong("bEnableOpenDebugURLDate", 0L) >= 86400000) {
                    if (lVar == null) {
                        w3.c("XWebCommandHandler", "handleCommand, no allow to open auth dialog");
                    } else {
                        lVar.e(valueCallback);
                        w3.c("XWebCommandHandler", "handleCommand, auth expired, show auth dialog");
                    }
                }
                z17 = true;
            } else if (lVar == null) {
                w3.c("XWebCommandHandler", "handleCommand, no allow to open auth dialog");
            } else {
                lVar.e(valueCallback);
                w3.g("XWebCommandHandler", "handleCommand, no allow to handle cmd, show auth dialog");
            }
            z17 = false;
        }
        if (!z17) {
            return wf5.a.a();
        }
        Context context = lVar != null ? lVar.getContext() : XWalkEnvironment.f321769c;
        boolean zA = u0Var.a();
        w3.g("XWebCommandHandler", "handleCommand, source:" + wf5.b.values()[i16] + ", command:" + string + ", enableLocalDebug:" + zA);
        wf5.a aVarB = wf5.a.b();
        Uri uri = Uri.parse(string);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames != null && queryParameterNames.size() != 0) {
            for (String str : queryParameterNames) {
                wf5.c cVarA = a(str);
                if (cVarA == null) {
                    w3.g("XWebCommandHandler", "handleCommand, unknown command:" + str);
                } else {
                    wf5.j jVar = cVarA.f391788d;
                    if (jVar == null) {
                        w3.g("XWebCommandHandler", "handleCommand, commandHandler is null, command:" + str);
                    } else if (!cVarA.f391787c || zA) {
                        wf5.a aVarA = jVar.a(context, uri, lVar);
                        if (!aVarA.f391781a) {
                            w3.g("XWebCommandHandler", "handleCommand, failed command:" + cVarA.f391785a);
                            aVarB.f391781a = false;
                        }
                        if (aVarA.f391781a && aVarA.f391782b) {
                            aVarB.f391782b = true;
                        }
                    }
                }
            }
        } else if (zA && lVar != null) {
            lVar.f();
        }
        w3.g("XWebCommandHandler", "handleCommand, commandResult:" + aVarB);
        return aVarB;
    }

    public static void c(String str, String str2, boolean z16, wf5.j jVar) {
        if (f246911a == null) {
            f246911a = new HashSet();
        }
        if (a(str) != null) {
            w3.c("XWebCommandHandler", "registerDebugCommand, name:" + str + " has been registered");
        }
        f246911a.add(new wf5.c(str, str2, z16, jVar));
    }

    public static void d(String str, boolean z16, wf5.j jVar) {
        if (f246911a == null) {
            f246911a = new HashSet();
        }
        if (a(str) != null) {
            w3.c("XWebCommandHandler", "registerDebugCommand, name:" + str + " has been registered");
        }
        f246911a.add(new wf5.c(str, z16, jVar));
    }
}
