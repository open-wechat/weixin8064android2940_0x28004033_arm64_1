package l01;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import ql3.f;

/* loaded from: classes7.dex */
public abstract class a {
    public static String a() {
        return a3.f181960a.getSharedPreferences(a3.e(), 0).getString("reg_last_exit_ui", "");
    }

    public static void b(int i16, String str) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(",");
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        sb6.append(",");
        sb6.append(a());
        f.INSTANCE.e(i16, sb6.toString(), true, true);
    }

    public static void c(int i16, boolean z16, String str) {
        String string;
        if (z16) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            sb6.append(",");
            boolean z17 = x8.f182599a;
            sb6.append(System.currentTimeMillis());
            sb6.append(",");
            sb6.append(a());
            string = sb6.toString();
        } else {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(str);
            sb7.append(",");
            boolean z18 = x8.f182599a;
            sb7.append(System.currentTimeMillis());
            sb7.append(",");
            sb7.append(a3.f181960a.getSharedPreferences(a3.e(), 0).getString("reg_next_enter_ui", ""));
            string = sb7.toString();
        }
        f.INSTANCE.e(i16, string, true, true);
    }

    public static void d(String str) {
        a3.f181960a.getSharedPreferences(a3.e(), 0).edit().putString("reg_last_exit_ui", str).commit();
    }

    public static void e(String str) {
        a3.f181960a.getSharedPreferences(a3.e(), 0).edit().putString("reg_next_enter_ui", str).commit();
    }
}
