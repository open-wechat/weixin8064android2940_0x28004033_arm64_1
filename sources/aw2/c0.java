package aw2;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import bv4.n0;
import com.tencent.mm.plugin.game.p1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.stubs.logger.Log;
import gx.a2;
import hx.y1;
import vt2.s1;

/* loaded from: classes4.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public static final c0 f10085a = new c0();

    public static final void a(c0 c0Var, String str) {
        c0Var.getClass();
        if (str == null || str.length() == 0) {
            return;
        }
        PackageInfo packageInfoA = zc1.b.a(a3.f181960a, str);
        if (packageInfoA == null) {
            m2.s("LocalGameReportUtil", "gamelog.report32418 pkgName = " + str + "  pkgInfo is null can not get it", null);
            return;
        }
        ApplicationInfo applicationInfo = packageInfoA.applicationInfo;
        kotlin.jvm.internal.o.d(applicationInfo);
        r6 r6Var = new r6(applicationInfo.sourceDir);
        if (r6Var.m()) {
            ((a2) ((y1) n0.c(y1.class))).getClass();
            b(str, ls1.k.a(r6Var));
        } else {
            b(str, null);
        }
        yu2.e eVar = new yu2.e();
        eVar.field_pkgName = str;
        eVar.field_lastReportTimeStamp = System.currentTimeMillis();
        yu2.h hVar = (yu2.h) ((p1) ((s1) n0.c(s1.class))).Fa();
        xu4.a0 a0Var = hVar.f439788d;
        long jN = a0Var.n();
        try {
            hVar.f439789e.d(eVar);
            a0Var.h(jN);
            StringBuilder sb6 = new StringBuilder("insertOrUpdate patchInfo =");
            sb6.append("pkgName: " + eVar.field_pkgName + "; lastReportTimeStamp : " + eVar.field_lastReportTimeStamp);
            Log.i("LocalGameReportInfoDaoImpl", sb6.toString());
        } catch (Throwable th6) {
            a0Var.h(jN);
            throw th6;
        }
    }

    public static final void b(String pkgName, String str) {
        kotlin.jvm.internal.o.g(pkgName, "pkgName");
        m2.j("LocalGameReportUtil", "gamelog.report32418 pkgName = " + pkgName + ", channel = " + str, null);
        g0.INSTANCE.c(32418, 1, pkgName, str);
    }
}
