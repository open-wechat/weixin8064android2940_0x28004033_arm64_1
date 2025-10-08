package i14;

import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public abstract class u {
    public static v a() {
        c();
        r4 r4VarH = r4.H(a3.e());
        if (r4VarH == null) {
            return new v();
        }
        String string = r4VarH.getString("cpu_id", "");
        String string2 = r4VarH.getString("uid", "");
        if (!x8.K0(string) && !x8.K0(string2)) {
            m2.j("MicroMsg.SoterDeviceInfoManager", "hy:device info exists in preference. directly return", null);
            return new v(string, string2);
        }
        m2.s("MicroMsg.SoterDeviceInfoManager", "hy: no cpu id and uid retrieved. load again", null);
        gd5.r rVarC = dd5.a.c();
        if (rVarC != null) {
            String str = rVarC.f237626c;
            String strValueOf = String.valueOf(rVarC.f237625b);
            if (!x8.K0(str) && !x8.K0(strValueOf)) {
                b(str, strValueOf);
                return new v(str, strValueOf);
            }
        }
        return new v();
    }

    public static void b(String str, String str2) {
        r4 r4VarH = r4.H(a3.e());
        if (r4VarH == null) {
            return;
        }
        r4VarH.putString("cpu_id", str);
        r4VarH.putString("uid", str2);
        m2.j("MicroMsg.SoterDeviceInfoManager", "hy: save device info", null);
    }

    public static void c() {
        SharedPreferences sharedPreferencesD;
        r4 r4VarH = r4.H(a3.e());
        String string = r4VarH.getString("cpu_id", null);
        String string2 = r4VarH.getString("uid", null);
        if ((x8.K0(string) || x8.K0(string2)) && (sharedPreferencesD = a3.d()) != null) {
            String string3 = sharedPreferencesD.getString("cpu_id", null);
            String string4 = sharedPreferencesD.getString("uid", null);
            m2.j("MicroMsg.SoterDeviceInfoManager", "transfer old cpuId: %s, old uid: %s", string, string2);
            r4VarH.putString("cpu_id", string3);
            r4VarH.putString("uid", string4);
        }
    }
}
