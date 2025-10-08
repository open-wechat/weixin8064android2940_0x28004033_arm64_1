package com.tencent.mm.plugin.wepkg.model;

import android.os.Bundle;
import android.os.Looper;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.pluginsdk.model.t3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public static i f178210a;

    public static boolean a(String str, List list, int i16) {
        r6[] r6VarArrE;
        if (x8.L0(list)) {
            h(str, i16);
            return true;
        }
        r6 r6Var = new r6(z7.a(str));
        if (!r6Var.m() || !r6Var.w() || (r6VarArrE = r6Var.E()) == null) {
            return false;
        }
        for (r6 r6Var2 : r6VarArrE) {
            if (r6Var2 != null && !list.contains(r6Var2.getName())) {
                h(r6Var2.o(), i16);
            }
        }
        return true;
    }

    public static synchronized i c() {
        if (f178210a == null) {
            synchronized (i.class) {
                if (f178210a == null) {
                    f178210a = new i();
                }
            }
        }
        return f178210a;
    }

    public static List d(String str) {
        Bundle bundle;
        String string;
        ArrayList arrayList = new ArrayList();
        if (x8.K0(str)) {
            return arrayList;
        }
        String str2 = t3.a() ? z9.f182649a : z9.f182651c;
        if ((str2.equals(z9.f182649a) || x8.R0(a3.f181960a, z9.f182651c)) && (bundle = (Bundle) com.tencent.mm.ipcinvoker.d0.f(str2, new IPCString(str), g.class)) != null && (string = bundle.getString("used_wepkg_version")) != null) {
            arrayList.add(string);
        }
        return arrayList;
    }

    public static void f(String str, int i16, int i17) {
        if (!a3.q()) {
            m2.j("MicroMsg.Wepkg.CleanWepkgMgr", "removeWepkgInMMSync fail. only run on mm process", null);
            return;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            m2.j("MicroMsg.Wepkg.CleanWepkgMgr", "removeWepkgInMMSync fail. can not process on Main thread", null);
            return;
        }
        m2.j("MicroMsg.Wepkg.CleanWepkgMgr", "removeWepkgInMMSync, pkgid:[%s], type:%d", str, Integer.valueOf(i16));
        if (i16 == 0) {
            dm4.f fVarS0 = dm4.f.S0();
            if (fVarS0.f215009d) {
                m2.j("MicroMsg.Wepkg.WepkgVersionStorage", "WepkgVersionRecord clearWepkg ret:%s", Boolean.valueOf(fVarS0.execSQL("WepkgVersion", String.format("delete from %s", "WepkgVersion"))));
                m2.j("MicroMsg.Wepkg.WepkgVersionStorage", "WepkgPreloadFilesRecord clearWepkg ret:%s", Boolean.valueOf(fVarS0.execSQL("WepkgPreloadFiles", String.format("delete from %s", "WepkgPreloadFiles"))));
            }
            h(l.c(), i17);
            return;
        }
        if (i16 == 1) {
            if (x8.K0(str)) {
                return;
            }
            h(l.a(str), i17);
            dm4.f.S0().G0(str);
            dm4.d.R0().x0(str);
            return;
        }
        if (i16 == 2) {
            if (x8.K0(str)) {
                return;
            }
            a(l.a(str), d(str), i17);
            dm4.f.S0().G0(str);
            dm4.d.R0().x0(str);
            return;
        }
        if (i16 == 3 && !x8.K0(str)) {
            String strA = l.a(str);
            List listD = d(str);
            WepkgVersion wepkgVersionD = o0.d(str);
            if (wepkgVersionD != null) {
                ((ArrayList) listD).add(wepkgVersionD.f178160f);
            }
            a(strA, listD, i17);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0085 A[Catch: Exception -> 0x00f9, TryCatch #1 {Exception -> 0x00f9, blocks: (B:3:0x0006, B:29:0x005c, B:34:0x008b, B:39:0x00ca, B:41:0x00da, B:44:0x00e1, B:48:0x00f1, B:35:0x009a, B:37:0x00a2, B:38:0x00ba, B:32:0x0085), top: B:58:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008b A[Catch: Exception -> 0x00f9, TryCatch #1 {Exception -> 0x00f9, blocks: (B:3:0x0006, B:29:0x005c, B:34:0x008b, B:39:0x00ca, B:41:0x00da, B:44:0x00e1, B:48:0x00f1, B:35:0x009a, B:37:0x00a2, B:38:0x00ba, B:32:0x0085), top: B:58:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009a A[Catch: Exception -> 0x00f9, TryCatch #1 {Exception -> 0x00f9, blocks: (B:3:0x0006, B:29:0x005c, B:34:0x008b, B:39:0x00ca, B:41:0x00da, B:44:0x00e1, B:48:0x00f1, B:35:0x009a, B:37:0x00a2, B:38:0x00ba, B:32:0x0085), top: B:58:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00da A[Catch: Exception -> 0x00f9, TRY_LEAVE, TryCatch #1 {Exception -> 0x00f9, blocks: (B:3:0x0006, B:29:0x005c, B:34:0x008b, B:39:0x00ca, B:41:0x00da, B:44:0x00e1, B:48:0x00f1, B:35:0x009a, B:37:0x00a2, B:38:0x00ba, B:32:0x0085), top: B:58:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f1 A[Catch: Exception -> 0x00f9, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x00f9, blocks: (B:3:0x0006, B:29:0x005c, B:34:0x008b, B:39:0x00ca, B:41:0x00da, B:44:0x00e1, B:48:0x00f1, B:35:0x009a, B:37:0x00a2, B:38:0x00ba, B:32:0x0085), top: B:58:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean h(java.lang.String r17, int r18) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wepkg.model.i.h(java.lang.String, int):boolean");
    }

    public final long b(r6 r6Var) {
        long jZ = 0;
        if (r6Var == null) {
            return 0L;
        }
        try {
            if (!r6Var.w()) {
                if (r6Var.x()) {
                    return 0 + r6Var.z();
                }
                return 0L;
            }
            for (r6 r6Var2 : r6Var.E()) {
                jZ += r6Var2.x() ? r6Var2.z() : b(r6Var2);
            }
            return jZ;
        } catch (Exception unused) {
            return 0L;
        }
    }

    public void e(String str, int i16, int i17) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            com.tencent.mm.plugin.wepkg.utils.n.d().postToWorker(new f(this, str, i16, i17));
        } else {
            g(str, i16, i17);
        }
    }

    public void g(String str, int i16, int i17) {
        if (a3.q()) {
            f(str, i16, i17);
            return;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            m2.j("MicroMsg.Wepkg.CleanWepkgMgr", "removeWepkgSync fail. can not process on Main thread", null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("ipc_param_pkgid", str);
        bundle.putInt("ipc_param_type", i16);
        bundle.putInt("ipc_param_reason", i17);
        com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, bundle, h.class);
    }
}
