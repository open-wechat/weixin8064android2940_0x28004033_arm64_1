package rs4;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import com.google.android.gms.wearable.WearableStatusCodes;
import com.tencent.mm.R;
import com.tencent.mm.sandbox.updater.AppUpdaterUI;
import com.tencent.mm.sandbox.updater.UpdaterService;
import com.tencent.mm.sdk.platformtools.MultiProcessSharedPreferences;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.File;
import wq4.yf5;

/* loaded from: classes11.dex */
public class v0 implements ps4.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x0 f349336a;

    public v0(x0 x0Var) {
        this.f349336a = x0Var;
    }

    @Override // ps4.b
    public void a(int i16, int i17) throws Resources.NotFoundException {
        m2.j("MicroMsg.UpdaterManager", "total=%d, offset=%d", Integer.valueOf(i16), Integer.valueOf(i17));
        x0 x0Var = this.f349336a;
        if (x0Var.f349356r != 2) {
            x0.j(x0Var, i17, i16);
        }
        x0Var.a(i16, i17);
    }

    @Override // ps4.a
    public void b(long j16) {
        m0 m0Var = this.f349336a.C;
        m0Var.f349306a.post(new k0(m0Var, j16));
    }

    @Override // ps4.a
    public void c(long j16) {
        m0 m0Var = this.f349336a.C;
        m0Var.f349306a.post(new l0(m0Var, j16));
    }

    @Override // ps4.b
    public void d(int i16, int i17, yf5 yf5Var) throws Throwable {
        x0 x0Var = this.f349336a;
        x0Var.f349362x = false;
        x0Var.C.b();
        x0Var.B = System.currentTimeMillis();
        com.tencent.mm.sandbox.monitor.l lVar = x0Var.f349339a;
        if (lVar == null) {
            x0Var.l(2, true);
            return;
        }
        Context context = x0Var.A;
        if (i16 == 200 && i17 == 0) {
            m2.j("MicroMsg.UpdaterManager", "packCallback onSceneEnd ok", null);
            if (x0Var.f349356r != 2) {
                x0.j(x0Var, 100, 100);
            }
            if (x0Var.f349354p) {
                o0.i(context, 0);
            } else {
                o0.i(context, 9);
            }
            String string = ((r4) MultiProcessSharedPreferences.b(a3.f181960a, "yyb_pkg_sig_prefs", 4)).getString(a3.f181961b, "");
            x0Var.f349349k = string;
            m2.j("MicroMsg.UpdaterManager", "summertoken downloadsuccess onSceneEnd sig[%s], path[%s]", string, x0Var.f349339a.b());
            if (x8.K0(x0Var.f349349k)) {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.idkeyStat(322L, 8L, 1L, false);
                g0Var.c(11098, Integer.valueOf(WearableStatusCodes.WIFI_CREDENTIAL_SYNC_NO_CREDENTIAL_FETCHED));
            } else {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                try {
                    String strI = w6.i(x0Var.f349339a.b(), true);
                    if (!a3.f181960a.getPackageName().equalsIgnoreCase(a3.f181961b) || qy1.d.g().j("clicfg_appcompat_pkg_sig", "0", false, true).equals("1")) {
                        yj.f.d(new File(strI), x0Var.f349349k);
                    } else {
                        m2.j("MicroMsg.UpdaterManager", "Skip writing apkSig for v2 signing, pkg = " + a3.f181961b, null);
                    }
                    m2.j("MicroMsg.UpdaterManager", "summertoken downloadsuccess writeSecurityCode done", null);
                    com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    g0Var2.idkeyStat(322L, 6L, 1L, false);
                    g0Var2.c(11098, Integer.valueOf(WearableStatusCodes.DUPLICATE_CAPABILITY), x0Var.f349349k);
                } catch (Exception e16) {
                    m2.s("MicroMsg.UpdaterManager", "summertoken downloadsuccess writeSecurityCode e: " + e16.getMessage(), null);
                    com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    g0Var3.idkeyStat(322L, 7L, 1L, false);
                    g0Var3.c(11098, Integer.valueOf(WearableStatusCodes.UNKNOWN_CAPABILITY), e16.getMessage());
                }
            }
            int i18 = x0Var.f349356r;
            if (i18 == 1) {
                o0.h(context, 8, 0);
                o0.e(x0Var.f349348j, x0Var.f349349k, x0Var.f349347i, x0Var.f349350l, x0Var.f349356r, x0Var.f349342d, x0Var.f349358t);
                x0Var.b(x0Var.f349339a.b());
                if (x0Var.f349359u) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 58L, 1L, false);
                }
            } else if (i18 == 0) {
                x0Var.b(x0Var.f349339a.b());
            } else if (i18 == 2) {
                o0.h(context, 1, 0);
                o0.e(x0Var.f349348j, x0Var.f349349k, x0Var.f349347i, x0Var.f349350l, x0Var.f349356r, x0Var.f349342d, x0Var.f349358t);
            }
            o0.g();
            return;
        }
        if (i17 == -13) {
            m2.e("MicroMsg.UpdaterManager", "session timeout, killself and restart", null);
            m2.j("MicroMsg.XWeb.MM.UpdaterService", "UpdaterService stopInstance()", null);
            UpdaterService updaterService = UpdaterService.f181849p;
            if (updaterService != null) {
                updaterService.j();
            }
            AppUpdaterUI appUpdaterUI = AppUpdaterUI.f181834n;
            if (appUpdaterUI != null) {
                appUpdaterUI.I6();
            }
            r4 r4Var = (r4) MultiProcessSharedPreferences.b(a3.f181960a, "update_config_prefs", 4);
            r4Var.getClass();
            r4Var.putBoolean("update_download_start_one_immediate", true);
            m2.j("MicroMsg.UpdateUtil", "putOneDownloadTask", null);
            return;
        }
        if (!(lVar instanceof g0) || x0Var.f349342d == 4) {
            m2.e("MicroMsg.UpdaterManager", "update failed", null);
            o0.i(context, 10);
            int i19 = x0Var.f349356r;
            if (i19 == 1) {
                String string2 = context.getString(R.string.f46349tb);
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://" + w9.a(R.string.fyt) + "/"));
                intent.addFlags(268435456);
                PendingIntent activity = PendingIntent.getActivity(context, 0, intent, eo.g0.a(134217728));
                s3.j0 j0Var = new s3.j0(context, "reminder_channel_id");
                j0Var.m(null);
                j0Var.B.when = System.currentTimeMillis();
                j0Var.g(string2);
                j0Var.f(null);
                j0Var.f351597g = activity;
                Notification notificationC = j0Var.c();
                x0Var.f349364z = notificationC;
                notificationC.icon = R.drawable.boa;
                notificationC.flags |= 16;
                ((NotificationManager) context.getSystemService("notification")).notify(99, x0Var.f349364z);
            } else if (i19 == 0) {
                x0Var.l(1, true);
            }
        } else {
            m2.e("MicroMsg.UpdaterManager", "download package from cdn error.", null);
            if (x0Var.f349354p) {
                if (i16 == 3 || i16 == 4 || i16 == 2 || i16 == 1 || i16 == 13) {
                    o0.i(context, i16);
                }
                x0Var.f349354p = false;
                int i26 = x0Var.f349356r;
                if (i26 == 1) {
                    if (!x0Var.f349359u) {
                        m2.j("MicroMsg.UpdaterManager", "showDownloadFullPackNotification()", null);
                        String string3 = context.getString(R.string.f46350tc, x8.e0(x0Var.f349350l));
                        Intent intent2 = x0Var.f349363y;
                        intent2.putExtra("intent_extra_force_download_full", true);
                        PendingIntent service = PendingIntent.getService(context, 0, intent2, eo.g0.a(134217728));
                        s3.j0 j0Var2 = new s3.j0(context, "reminder_channel_id");
                        j0Var2.m(null);
                        j0Var2.B.when = System.currentTimeMillis();
                        j0Var2.g(string3);
                        j0Var2.f(null);
                        j0Var2.f351597g = service;
                        Notification notificationC2 = j0Var2.c();
                        x0Var.f349364z = notificationC2;
                        notificationC2.icon = R.drawable.boa;
                        notificationC2.flags |= 16;
                        ((NotificationManager) context.getSystemService("notification")).notify(99, x0Var.f349364z);
                    } else if (i16 == 1) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 51L, 1L, false);
                    } else if (i16 == 2) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 54L, 1L, false);
                    } else if (i16 == 3) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 52L, 1L, false);
                    } else if (i16 == 4) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 53L, 1L, false);
                    } else if (i16 == 13) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 55L, 1L, false);
                    }
                } else if (i26 == 0) {
                    x0Var.l(1, true);
                } else if (i26 == 2) {
                    x0Var.n();
                }
            } else {
                x0Var.f349339a = new z(x0Var.f349350l, x0Var.f349348j, x0Var.f349342d, x0Var.f349346h, x0Var.f349343e, x0Var.f349344f, x0Var.f349345g, x0Var.f349341c, x0Var.f349356r == 2);
                x0Var.r();
            }
        }
        x0Var.h(x0Var.f349339a);
    }
}
