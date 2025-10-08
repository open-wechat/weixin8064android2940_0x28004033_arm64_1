package qd5;

import android.content.SharedPreferences;

/* loaded from: classes15.dex */
public class l0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m0 f335756d;

    public l0(m0 m0Var) {
        this.f335756d = m0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m0 m0Var = this.f335756d;
        m0Var.h(m0Var.f335762d, m0Var.f335764f);
        m0Var.getClass();
        try {
            SharedPreferences sharedPreferencesC = md5.d.b().c();
            int i16 = sharedPreferencesC.getInt(gd5.j.a().f237615a, -1);
            gd5.h.a("Soter.TaskInit", "soter: ask status: %d", Integer.valueOf(i16));
            boolean z16 = i16 != 0;
            int[] iArr = m0Var.f335764f;
            if (z16 && dd5.a.h()) {
                gd5.h.c("Soter.TaskInit", "invalid ask, remove all key", new Object[0]);
                dd5.a.r();
                for (int i17 : iArr) {
                    dd5.a.s((String) md5.d.b().a().get(i17, ""), false);
                }
                return;
            }
            for (int i18 : iArr) {
                String str = (String) md5.d.b().a().get(i18, "");
                if (!gd5.l.b(str)) {
                    int i19 = sharedPreferencesC.getInt(str, 0);
                    gd5.h.a("Soter.TaskInit", "soter: %s status: %d", str, Integer.valueOf(i19));
                    if ((i19 != 0) && dd5.a.i(str)) {
                        gd5.h.c("Soter.TaskInit", "remove invalid ask: %s", str);
                        dd5.a.s(str, false);
                    }
                }
            }
        } catch (Exception e16) {
            gd5.h.d("Soter.TaskInit", e16, "soter: removeAbnormalKeys failed");
        }
    }
}
