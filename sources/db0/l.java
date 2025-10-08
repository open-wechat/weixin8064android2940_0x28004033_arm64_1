package db0;

import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.jvm.internal.o;
import rg0.i2;

/* loaded from: classes.dex */
public class l implements i2 {
    @Override // rg0.i2
    public void Cf(int i16) {
        if (z.f182623h != i16) {
            SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("UpdaterConfigSharedPreferences", 0);
            o.f(sharedPreferences, "getSharedPreferences(...)");
            sharedPreferences.edit().putInt("RedDotCheckUpdateTab", 0).putInt("RedDotAboutWechatTab", 0).putInt("RedDotSettingTab", 0).putInt("RedDotBottomTab", 0).apply();
        }
    }
}
