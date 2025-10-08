package xz0;

import android.content.SharedPreferences;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.Map;
import r53.b4;

/* loaded from: classes.dex */
public class a implements b4 {
    public static void b(String str) {
        m2.j("MicroMsg.ChangeLaunchImageNewXmlListener", "filePath: %s", str);
        if (x8.K0(str) || !w6.k(str)) {
            return;
        }
        String str2 = vj0.b.e() + "splashWelcomeImg";
        if (w6.h(str2)) {
            w6.c(str, str2);
        }
    }

    @Override // r53.b4
    public void Y(String str, Map map, p0 p0Var) {
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (!str.equals("ChangeLaunchImage") || map == null) {
            return;
        }
        String str2 = (String) map.get(".sysmsg.ChangeLaunchImage.BeginTime");
        String str3 = (String) map.get(".sysmsg.ChangeLaunchImage.EndTime");
        String str4 = (String) map.get(".sysmsg.ChangeLaunchImage.ResId.SubType");
        m2.j("MicroMsg.ChangeLaunchImageNewXmlListener", "beginTime:%s,endTime:%s,subtype:%s", str2, str3, str4);
        if (x8.N0(str2, str3, str4)) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(723L, 5L, 1L, false);
        int iD1 = x8.D1(str4, 0);
        if (iD1 > 0) {
            SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("system_config_prefs", 0);
            sharedPreferences.edit().putLong("new_launch_image_begin_time", x8.E1(str2)).apply();
            sharedPreferences.edit().putInt("new_launch_image_sub_type", iD1).apply();
            sharedPreferences.edit().putLong("new_launch_image_end_time", x8.E1(str3)).commit();
            b(((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).fa(43, iD1));
        }
    }
}
