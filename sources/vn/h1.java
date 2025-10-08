package vn;

import com.tencent.mm.sdk.platformtools.MultiProcessSharedPreferences;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.Map;

/* loaded from: classes9.dex */
public class h1 {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f384828b;

    /* renamed from: a, reason: collision with root package name */
    public Map f384829a = null;

    public void a(Map map) {
        this.f384829a = map;
    }

    public void b(int i16) {
        f384828b = true;
        r4 r4Var = (r4) MultiProcessSharedPreferences.b(a3.f181960a, "system_config_prefs", 4);
        r4Var.getClass();
        r4Var.putInt("update_swip_back_status", i16);
    }
}
