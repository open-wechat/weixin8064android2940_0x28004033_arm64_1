package ti1;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.LauncherUI;
import java.util.Map;
import nt0.n8;

/* loaded from: classes9.dex */
public class x0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public static x0 f364748d;

    public void a(String str) {
        Map mapC;
        Context context = a3.f181960a;
        Intent intent = new Intent(context, (Class<?>) LauncherUI.class);
        intent.putExtra("Intro_Notify", true);
        intent.addFlags(536870912);
        intent.addFlags(67108864);
        if (!x8.K0(str) && str.startsWith("autoauth_errmsg_")) {
            str = str.substring(16);
        }
        if (!x8.K0(str) && str.startsWith("<") && (mapC = da.c(str, "e", null)) != null && !x8.K0((String) mapC.get(".e.Content"))) {
            str = (String) mapC.get(".e.Content");
        }
        s3.j0 j0Var = new s3.j0(context, po4.a.b());
        j0Var.g(str);
        j0Var.f(null);
        j0Var.f351597g = PendingIntent.getActivity(context, 0, intent, eo.g0.a(268435456));
        Notification notificationC = j0Var.c();
        notificationC.icon = R.drawable.c7v;
        notificationC.flags = 16;
        ((com.tencent.mm.booter.notification.x) n8.f()).l(notificationC, true);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 != 4 || n8.e().f66676n) {
            return;
        }
        if (i17 == -999999) {
            new q3().post(new w0(this));
            return;
        }
        if (i17 != -2023) {
            if (i17 != -205) {
                if (i17 == -140) {
                    m2.e("MicroMsg.NewSyncErrorProcessor", "alpha need whitelist : [%s]", str);
                    if (x8.K0(str)) {
                        a(a3.f181960a.getString(R.string.gqp));
                    } else {
                        a(str);
                    }
                    rg0.m.o();
                    return;
                }
                if (i17 != -100) {
                    if (i17 != -72 && i17 != -9 && i17 != -6 && i17 != -311 && i17 != -310) {
                        if (i17 == -17 || i17 == -16) {
                            SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("system_config_prefs", 0);
                            long j16 = sharedPreferences.getLong("recomended_update_ignore", -1L);
                            if (j16 == -1 || x8.H1(j16) >= 86400) {
                                int i18 = i17 == -17 ? 2 : 1;
                                Context context = a3.f181960a;
                                Intent intent = new Intent(context, (Class<?>) LauncherUI.class);
                                intent.addFlags(536870912);
                                intent.addFlags(67108864);
                                intent.putExtra("nofification_type", "update_nofification");
                                intent.putExtra("show_update_dialog", true);
                                intent.putExtra("update_type", i18);
                                PendingIntent activity = PendingIntent.getActivity(context, 0, intent, eo.g0.a(0));
                                s3.j0 j0Var = new s3.j0(context, "reminder_channel_id");
                                j0Var.m(null);
                                j0Var.B.when = System.currentTimeMillis();
                                j0Var.g(context.getString(R.string.f46557z6));
                                j0Var.f(context.getString(R.string.f46505xt));
                                j0Var.f351597g = activity;
                                Notification notificationC = j0Var.c();
                                notificationC.flags |= 16;
                                ((com.tencent.mm.booter.notification.x) n8.f()).m(34, notificationC, false);
                                sharedPreferences.edit().putLong("recomended_update_ignore", x8.i1()).commit();
                                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 27L, 1L, true);
                                return;
                            }
                            return;
                        }
                        if (i17 != -4 && i17 != -3) {
                            return;
                        }
                    }
                }
            }
            a(a3.f181960a.getString(R.string.gqp));
            rg0.m.o();
            return;
        }
        a(a3.f181960a.getString(R.string.gqn));
        rg0.m.o();
    }
}
