package u90;

import android.content.SharedPreferences;
import android.os.Build;
import bv4.w;
import com.tencent.mm.sdk.platformtools.a3;

@cv4.b
/* loaded from: classes10.dex */
public class m extends w implements v90.i {
    public boolean aa() {
        SharedPreferences sharedPreferencesD = a3.d();
        if (sharedPreferencesD == null) {
            return false;
        }
        return sharedPreferencesD.getBoolean("init_success", false);
    }

    public boolean da() {
        return Build.VERSION.SDK_INT >= 28 && !j14.h.f276068a && j14.h.f276069b == 2;
    }
}
