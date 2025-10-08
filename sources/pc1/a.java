package pc1;

import android.content.res.Configuration;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public abstract class a {
    public static final boolean a(k6 rt5, Configuration oldConfig, Configuration newConfig) {
        o.g(rt5, "rt");
        o.g(oldConfig, "oldConfig");
        o.g(newConfig, "newConfig");
        boolean zF = rt5.P() != null ? rt5.P().f() : false;
        boolean z16 = (newConfig.uiMode & 48) != (oldConfig.uiMode & 48);
        boolean zF2 = oj.F();
        boolean zI = oj.I();
        m2.j("MicroMsg.AppBandDarkModeHelper", "darkModeThemeChanged  isDarkModeSupportForCurrentWxa=%b  isNightModeEnableForWeChat=%b  isDarkModeFollowSystem=%b  nightModeChanged=%b", Boolean.valueOf(zF), Boolean.valueOf(zF2), Boolean.valueOf(zI), Boolean.valueOf(z16));
        if (!zF || !zF2 || !z16 || !zI) {
            return false;
        }
        StringBuilder sb6 = new StringBuilder("Theme change into ");
        sb6.append(32 == (newConfig.uiMode & 48) ? "NIGHT" : "DAY");
        sb6.append(" mode");
        m2.j("MicroMsg.AppBandDarkModeHelper", sb6.toString(), null);
        return true;
    }
}
