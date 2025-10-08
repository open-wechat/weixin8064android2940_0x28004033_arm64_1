package rs1;

import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public abstract class m {
    public static void a(long j16, float f16, int i16) {
        String str;
        String str2 = "" + Math.round(f16 * 100.0f) + "_" + i16;
        SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("download_pref", 0);
        if (sharedPreferences == null) {
            return;
        }
        String string = sharedPreferences.getString(String.valueOf(j16), "");
        if (x8.K0(string)) {
            str = "1_" + str2 + "|";
        } else {
            str = string + (x8.O(string.split("\\|")[r2.length - 1].split("_")[0], 0) + 1) + "_" + str2 + "|";
        }
        sharedPreferences.edit().putString(String.valueOf(j16), str).apply();
    }
}
