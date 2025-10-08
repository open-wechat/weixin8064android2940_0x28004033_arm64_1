package com.tencent.mm.console;

import android.content.IntentFilter;
import android.text.TextUtils;
import com.tencent.mm.vfs.r6;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class o0 {

    /* renamed from: b */
    public static final HashMap f61748b = new HashMap();

    /* renamed from: c */
    public static final IntentFilter f61749c = new IntentFilter();

    /* renamed from: a */
    public Shell$Receiver f61750a = null;

    static {
        b("wechat.shell.SET_NEXTRET", new p1(), true);
        b("wechat.shell.SET_LOGLEVEL", new a2(), true);
        b("wechat.shell.SET_DKTEST", new l2(), true);
        b("wechat.shell.NET_DNS_TEST", new w2(), true);
        b("wechat.shell.IDC_ERROR", new h3(), true);
        b("wechat.shell.OPENGL_HOOK_DUMP", new i3(), true);
        b("wechat.shell.SET_DK_WT_TEST", new d4(), true);
        b("wechat.shell.SET_MUTE_ROOM_TEST", new o4(), true);
        b("wechat.shell.HOTPATCH_TEST", new c5(), true);
        b("wechat.shell.EXEC_STATUSDB_SQL", new e1(), true);
        b("wechat.shell.GET_ROAM_PACKAGE_INFO", new f1(), true);
        b("wechat.shell.GET_STAND_ALONE_PACKAGE", new g1(), true);
        b("wechat.shell.MAKE_DIR", new h1(), true);
        b("wechat.shell.DU", new i1(), true);
        b("wechat.shell.REPORT_C2C_BY_ONE_DAY", new j1(), true);
        b("wechat.shell.EXPORT_OHOS_MIGRATE_DATA", new k1(), true);
        b("wechat.shell.EXEC_SQL", new l1(), true);
        b("wechat.shell.GC", new n1(), true);
        b("wechat.shell.OOM", new o1(), true);
        b("wechat.shell.DUMP_AND_PUBLISH", new q1(), true);
        b("wechat.shell.DUMP_SMAPS", new r1(), true);
        b("wechat.shell.DUMP_HPROF", new s1(), true);
        b("wechat.shell.DUMP_BITMAP", new t1(), true);
        b("wechat.shell.HOOK_ALL", new u1(), true);
        b("wechat.shell.HOOK_MM", new v1(), true);
        b("wechat.shell.DISABLE_HOOK_TOAST", new w1(), true);
        b("wechat.shell.HOOK_DISABLE", new x1(), true);
        b("wechat.shell.HOOK_REPORT", new y1(), true);
        b("wechat.shell.ROAM_DG", new z1(), true);
        b("wechat.shell.ROAM_CANCEL_DG", new b2(), true);
        b("wechat.shell.MEMORY_HOOK", new c2(), true);
        b("wechat.shell." + ke3.b.a("\u0099\u009d\u0082\u0080\u0089\u008d\u0095\u0089\u0085\u0096\u0083\u0098\u008f\u0085\u0087\u009b"), new d2(), true);
        b("wechat.shell." + ke3.b.a("\u0099\u009d\u0082\u0080\u0089\u008d\u0095\u0089\u0085\u0096\u0083\u0098\u0096\u0085\u0087\u009b"), new e2(), true);
        b("wechat.shell." + ke3.b.a("\u009b\u009f\u0084\u0086\u008b\u008f\u009b\u0087\u0087\u0094\u0085\u009e\u0091\u008c"), new f2(), true);
        b("wechat.shell." + ke3.b.a("\u009c\u009a\u0087\u008b\u0084\u0082\u0098\u008d\u0080\u0092\u0090"), new g2(), true);
        b("wechat.shell." + ke3.b.a("\u009d\u0099\u0086\u0084\u0085\u0081\u0099\u0094\u008d\u0080\u0092\u0090"), new h2(), true);
        b("wechat.shell.RECOVERY_LAUNCH_UI", new i2(), true);
        b("wechat.shell.RECOVERY_FETCH_PATCH", new j2(), true);
        b("wechat.shell.RECOVERY_EXERCISE_STOP", new k2(), true);
        b("wechat.shell.RECOVERY_EXERCISE", new m2(), true);
        b("wechat.shell.MATRIX_BATTERY_DUMP_THREAD", new n2(), true);
        b("wechat.shell.MATRIX_DUMP_TRACE", new o2(), true);
        b("wechat.shell.MATRIX_DUMP_SAMPLING_TRACE", new p2(), true);
        b("wechat.shell.MATRIX_STOP_TRACE", new q2(), true);
        b("wechat.shell.ROAM_SVC_START", new r2(), true);
        b("wechat.shell.ROAM_SVC_STOP", new s2(), true);
        b("wechat.shell.MATRIX_BATTERY_TOP_SHELL", new t2(), true);
        b("wechat.shell.MATRIX_BATTERY_TOP_SHELL_STOP", new u2(), true);
        b("wechat.shell.MATRIX_BATTERY_TOP_SHOW", new v2(), true);
        b("wechat.shell.MATRIX_BATTERY_TOP_HIDE", new x2(), true);
        b("wechat.shell.MATRIX_PROC_RECYCLE_BG_MIN", new y2(), true);
        b("wechat.shell.MATRIX_BATTERY_PROFILER", new z2(), true);
        b("wechat.shell.MATRIX_BATTERY_PROFILER_STOP", new a3(), true);
        b("wechat.shell.THREAD_HOOK", new b3(), true);
        b("wechat.shell.THREAD_DUMP", new c3(), true);
        b("wechat.shell.FINDER_SHELL", new d3(), true);
        b("wechat.shell.WATCH_MEM", new e3(), true);
        b("wechat.shell.TRIM_MEM", new f3(), true);
        b("wechat.shell.WATCH_PROC", new g3(), true);
        b("wechat.shell.UPLOAD_RECENT_XLOG", new j3(), true);
        b("wechat.shell.MOVE_XLOG", new k3(), false);
        l3 l3Var = new l3();
        b("wechat.shell.OpenWeApp", l3Var, true);
        b("wechat.shell.KillWeApp", l3Var, true);
        b("wechat.shell.FINDER_VIDEO_TEST", new m3(), true);
        b("wechat.shell.EXPT_TEST", new n3(), true);
        b("wechat.shell.DUMP_MAPS", new o3(), true);
        b("wechat.shell.BRANDS_XID", new p3(), true);
        b("wechat.shell.BRANDS_BIZ", new q3(), true);
        b("wechat.shell.BRANDS_CLEAR", new r3(), true);
        b("wechat.shell.BRANDS_DUMP", new s3(), true);
        b("wechat.shell.WATCH_FD", new t3(), true);
        b("wechat.shell.PRINT_INFO", new u3(), true);
        b("wechat.shell.DISABLE_ACTIVITY_NOTIFIER", new v3(), true);
        b("wechat.shell.MUTE_ACTIVITY_NOTIFIER", new w3(), true);
        b("wechat.shell.WATCH_THREAD", new x3(), true);
        b("wechat.shell.CLASSLOADER_DUMP", new y3(), true);
        b("wechat.shell.LIVE_STREAM_LOCAL_VIDEO", new z3(), true);
        b("wechat.shell.LIVE_MAKEUP_DEGREE", new a4(), true);
        b("wechat.shell.LRU_KILL", new b4(), true);
        b("wechat.shell.WATCH_TASK", new c4(), true);
        b("wechat.shell.WATCH_ACTIVITY", new o0$$a(), true);
        b("wechat.shell.CLEAR_TASK", new e4(), true);
        b("wechat.shell.DUMP_VIEW", new f4(), true);
        b("wechat.shell.TEST_REPORT", new o0$$b(), true);
        b("wechat.shell.TEST_MTE", new o0$$c(), true);
        b("wechat.shell.TEST_HALF", new o0$$d(), true);
        b("wechat.shell.FINDER_LIVE_NEW_ENTRANCE", new g4(), true);
        b("wechat.shell.FINDER_LIVE_DELETE_MULTI_STREAM", new h4(), true);
        b("wechat.shell.FINDER_LIVE_CHANGE_MULTI_STREAM", new i4(), true);
        b("wechat.shell.COPY_LIBRARY_FROM_SDCARD", new o0$$e(), true);
        b("wechat.shell.FINDER_LIVE_CHEER_UPDATE", new j4(), true);
        b("wechat.shell.RESTART_PROCESS", new k4(), true);
        b("wechat.shell.FINDER_SUPPORT_FIND_PAGE_LIVE", new l4(), true);
        b("wechat.shell.SET_VOIP_SETTING_CUSTOM", new m4(), true);
        b("wechat.shell.RUN_XWEB_COMMAND", new n4(), true);
        b("wechat.shell.SET_VOIP_QOS_CUSTOM", new p4(), true);
        b("wechat.shell.DUMP_ALL", new q4(), true);
        b("wechat.shell.DUMP_TRACE", new r4(), true);
        b("wechat.shell.Report_IMAGE_AND_VIDEO", new s4(), true);
        b("wechat.shell.CONVERT_JPG_TO_WXAM", new t4(), true);
        b("wechat.shell.CLEAN_WILD_C2C_FILE", new u4(), true);
        b("wechat.shell.CHECK_NEW_WILD_FILE", new v4(), true);
        b("wechat.shell.CONVERT_VIDEO_TO_H265", new x4(), true);
        b("wechat.shell.CONVERT_ORIGINAL_MEDIA", new z4(), true);
        b("wechat.shell.CONVERT_ORIGINAL_MEDIA_SUSPEND", new b5(), true);
        b("wechat.shell.CONVERT_ORIGINAL_MEDIA_WAKEUP", new q0(), true);
        b("wechat.shell.DUMP_C2C_IMAGE", new s0(), true);
        b("wechat.shell.CLEAN_HD_THUMB", new u0(), true);
        b("wechat.shell.CLEAN_COMPRESS_VIDEO", new w0(), true);
        b("wechat.shell.JPG2WXAM", new y0(), true);
        b("wechat.shell.TEST_WCPROBE", new z0(), true);
        b("wechat.shell.TEST_ROAM_DO_DEBUG_CMD", new a1(), true);
        b("wechat.shell.WXINDEX_CALC", new o0$$f(), true);
    }

    public static String a(String str, String str2) {
        return TextUtils.isEmpty(str) ? str2 : str;
    }

    public static void b(String str, d5 d5Var, boolean z16) {
        boolean z17 = true;
        if (!(d5Var instanceof e5) && !com.tencent.mm.sdk.platformtools.a3.q()) {
            z17 = false;
        }
        if (z17) {
            if (!z16 || vs4.c.a()) {
                f61749c.addAction(str);
                f61748b.put(str, d5Var);
            }
        }
    }

    public static void c(r6 r6Var, int i16) {
        r6[] r6VarArrE;
        StringBuilder sb6 = new StringBuilder();
        for (int i17 = 0; i17 < i16; i17++) {
            sb6.append("    ");
        }
        if (r6Var.m()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", ((Object) sb6) + "|-- " + r6Var.getName() + ", size = " + r6Var.z(), null);
        }
        if (!r6Var.w() || (r6VarArrE = r6Var.E()) == null) {
            return;
        }
        for (r6 r6Var2 : r6VarArrE) {
            c(r6Var2, i16 + 1);
        }
    }
}
