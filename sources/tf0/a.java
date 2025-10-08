package tf0;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import qy1.d;

/* loaded from: classes6.dex */
public abstract class a {
    public static boolean a() {
        return x8.O(d.g().j("clicfg_plugin_kara_abi_32_open", "1", false, true), 1) != 0;
    }

    public static boolean b() {
        return z.f182626k && x8.O(d.g().j("clicfg_plugin_kara_few_shot_open", "0", false, true), 0) != 0;
    }

    public static boolean c() {
        return x8.O(d.g().j("clicfg_kara_live_home_open_data_collection", "1", true, true), 1) != 0;
    }
}
