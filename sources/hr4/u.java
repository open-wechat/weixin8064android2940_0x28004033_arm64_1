package hr4;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Locale;

/* loaded from: classes11.dex */
public abstract class u {
    public static void a(Context context) throws Throwable {
        b("MicroMsg.recovery.logger", "flush recovery log to file", new Object[0]);
        z zVar = new z(context);
        zVar.a();
        com.tencent.mm.booter.s.b(context).e("RECOVERY");
        String strB = zVar.b();
        if (TextUtils.isEmpty(strB)) {
            strB = "nothing";
        }
        m2.j("MicroMsg.recovery.logger", ">>>>> dump recovery internal log (:recovery) <<<<<", null);
        m2.j("MicroMsg.recovery.logger", "\n" + strB, null);
        m2.j("MicroMsg.recovery.logger", ">>>>>>>>>>>>>>>>>>>>>> end <<<<<<<<<<<<<<<<<<<<<<<", null);
        m2.b();
    }

    public static void b(String str, String str2, Object... objArr) {
        if (objArr != null && objArr.length != 0) {
            str2 = String.format(Locale.CHINA, str2, objArr);
        }
        m2.j(str, str2, null);
        o0.a(4, str, str2);
    }

    public static void c(String str, String str2, Throwable th6, Object... objArr) {
        if (objArr != null && objArr.length != 0) {
            str2 = String.format(Locale.CHINA, str2, objArr);
        }
        m2.n(str, th6, str2, new Object[0]);
        q0.a(str, str2, th6);
    }

    public static void d(String str, String str2, Object... objArr) {
        if (objArr != null && objArr.length != 0) {
            str2 = String.format(Locale.CHINA, str2, objArr);
        }
        m2.s(str, str2, null);
        o0.a(5, str, str2);
    }
}
