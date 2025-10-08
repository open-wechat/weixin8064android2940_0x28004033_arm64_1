package du;

import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.a3;
import eu.o0;
import java.util.Map;

@cv4.b
/* loaded from: classes7.dex */
public class i0 extends bv4.w implements o0 {
    public boolean aa() {
        Map map = ly2.e.f301311a;
        SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("tinker_patch_share_config", 4);
        return System.currentTimeMillis() - sharedPreferences.getLong(ly2.e.f301313c, 0L) > 86400000 && sharedPreferences.getInt(ly2.e.f301314d, 0) < 4;
    }

    public void da() {
        Map map = ly2.e.f301311a;
        SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("tinker_patch_share_config", 4);
        sharedPreferences.edit().putLong(ly2.e.f301313c, System.currentTimeMillis()).apply();
        String str = ly2.e.f301314d;
        sharedPreferences.edit().putInt(str, sharedPreferences.getInt(str, 0) + 1).apply();
    }
}
