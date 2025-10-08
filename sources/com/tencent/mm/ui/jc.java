package com.tencent.mm.ui;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sandbox.SubCoreSandBox;
import com.tencent.mm.sandbox.updater.Updater;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;

/* loaded from: classes9.dex */
public abstract class jc {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f195834a;

    public static boolean a(Activity activity) {
        com.tencent.mm.pluginsdk.model.app.b bVarC = com.tencent.mm.pluginsdk.model.app.b.c();
        if (bVarC != null) {
            bVarC.b();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMErrorProcessor", "alpha download in silence.", null);
            return true;
        }
        if (bv4.n0.c(e73.f.class) == null) {
            return false;
        }
        ((SubCoreSandBox) ((e73.f) bv4.n0.c(e73.f.class))).getClass();
        int i16 = Updater.f181840o;
        com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("system_config_prefs", 0).edit().putLong("recomended_update_ignore", com.tencent.mm.sdk.platformtools.x8.i1()).commit();
        ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).f(34);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 50L, 1L, true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Updater", "updater silence", null);
        Updater updater = new Updater(activity);
        updater.c();
        updater.f181845h = true;
        updater.f(2);
        return true;
    }

    public static boolean b(Activity activity, int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMErrorProcessor", "updateRequired [%d,%d] current version:%d  channel:%d updateMode:%d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(tq4.lf.f366626g), Integer.valueOf(com.tencent.mm.sdk.platformtools.a0.f181947b), Integer.valueOf(com.tencent.mm.sdk.platformtools.a0.f181946a));
        if (i16 != 4) {
            return false;
        }
        if (i17 != -17) {
            if (i17 != -16 || bv4.n0.c(e73.f.class) == null) {
                return false;
            }
            e73.e eVarDa = ((SubCoreSandBox) ((e73.f) bv4.n0.c(e73.f.class))).da(activity, R.string.k3j, new gc(activity), false);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 36L, 1L, true);
            ((Updater) eVarDa).f(1);
            return true;
        }
        long j16 = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("system_config_prefs", 0).getLong("recomended_update_ignore", -1L);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMErrorProcessor", "updateRequired last:%d  now:%d", Long.valueOf(j16), Long.valueOf(com.tencent.mm.sdk.platformtools.x8.H1(j16)));
        if ((j16 != -1 && com.tencent.mm.sdk.platformtools.x8.H1(j16) < 86400) || (com.tencent.mm.sdk.platformtools.a0.f181946a & 2) != 0) {
            return true;
        }
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("SilentDownloadApkAtWiFi");
        boolean z16 = ((((Integer) nt0.n8.b().q().l(7, 0)).intValue() & TPMediaCodecProfileLevel.HEVCMainTierLevel62) == 0) && (com.tencent.mm.sdk.platformtools.x8.K0(strD) || com.tencent.mm.sdk.platformtools.x8.D1(strD, 0) == 0);
        if ((com.tencent.mm.sdk.platformtools.a0.f181946a & 1) != 0) {
            z16 = false;
        }
        com.tencent.mm.sdk.platformtools.x8.D1(strD, 0);
        if (z16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 40L, 1L, true);
            return a(activity);
        }
        if (bv4.n0.c(e73.f.class) == null) {
            return false;
        }
        e73.e eVarDa2 = ((SubCoreSandBox) ((e73.f) bv4.n0.c(e73.f.class))).da(activity, R.string.k3k, new vb(intent, activity), true);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 38L, 1L, true);
        ((Updater) eVarDa2).f(2);
        return true;
    }
}
