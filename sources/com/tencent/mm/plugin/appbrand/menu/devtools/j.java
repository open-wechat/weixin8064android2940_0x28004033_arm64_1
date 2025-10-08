package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.view.LayoutInflater;
import android.view.MenuItem;
import c70.h3;
import com.tencent.mm.R;
import com.tencent.mm.feature.performance.c2;
import com.tencent.mm.plugin.appbrand.i6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import tw4.g4;
import tw4.h4;

/* loaded from: classes6.dex */
public final class j implements ba1.b {
    @Override // ba1.b
    public void a(Context context, p5 p5Var, String str) throws Throwable {
        String str2;
        ActivityManager activityManager;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        h7 h7Var = (h7) p5Var;
        if (vs4.c.a()) {
            ((c2) ((h3) bv4.n0.c(h3.class))).getClass();
            com.tencent.mm.plugin.performance.watchdogs.b0.A.d(true);
        }
        LayoutInflater.from(context);
        i1 i1Var = new i1(context, 1, false);
        ArrayList arrayList = new ArrayList();
        new ArrayList();
        if (context == null || (activityManager = (ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)) == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            str2 = null;
        } else {
            int iMyPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    str2 = runningAppProcessInfo.processName;
                    break;
                }
            }
            str2 = null;
        }
        g gVar = new g(this, h7Var, str2, context);
        i iVar = new i(this, h7Var, context);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            h4 h4Var = (h4) ((MenuItem) it.next());
            h4Var.f367668x = null;
            h4Var.f367669y = null;
        }
        arrayList.clear();
        g4 g4Var = new g4(context);
        gVar.onCreateMMMenu(g4Var);
        if (g4Var.z()) {
            m2.s("MicroMsg.MMSubMenuHelper", "show, menu empty", null);
            return;
        }
        i1Var.f198461i = gVar;
        i1Var.f198469q = iVar;
        i1Var.f198453d = null;
        i1Var.E = null;
        i1Var.u();
    }

    @Override // ba1.b
    public String b(Context context, p5 p5Var, String str) {
        return context.getString(R.string.iw);
    }

    @Override // ba1.b
    public boolean c(Context context, p5 p5Var, String str) {
        return vs4.c.a() || i6.a(str).f73919o;
    }
}
