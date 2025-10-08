package qd5;

import android.content.SharedPreferences;

/* loaded from: classes15.dex */
public class k0 implements gd5.n {
    public k0(m0 m0Var) {
    }

    @Override // gd5.n
    public void a() {
        gd5.h.f("Soter.TaskInit", "soter: on trigger OOM, using wrapper implement", new Object[0]);
        SharedPreferences sharedPreferencesC = md5.d.b().c();
        if (sharedPreferencesC != null) {
            SharedPreferences.Editor editorEdit = sharedPreferencesC.edit();
            String str = m0.f335760g;
            editorEdit.putInt(str, sharedPreferencesC.getInt(str, 0) + 1);
            editorEdit.commit();
        }
    }

    @Override // gd5.n
    public boolean b() {
        SharedPreferences sharedPreferencesC = md5.d.b().c();
        if (sharedPreferencesC != null) {
            int i16 = sharedPreferencesC.getInt(m0.f335760g, 0);
            gd5.h.c("Soter.TaskInit", "soter: is triggered OOM: %d", Integer.valueOf(i16));
            if (i16 >= 10) {
                return true;
            }
        }
        return false;
    }

    @Override // gd5.n
    public void reset() {
        gd5.h.c("Soter.TaskInit", "soter: SoterDelegate reset", new Object[0]);
        SharedPreferences sharedPreferencesC = md5.d.b().c();
        if (sharedPreferencesC != null) {
            sharedPreferencesC.edit().putInt(m0.f335760g, 0).apply();
        }
    }
}
