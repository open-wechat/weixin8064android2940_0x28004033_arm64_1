package h21;

import com.tencent.mm.plugin.appbrand.app.h9;

/* loaded from: classes4.dex */
public abstract class d1 {
    public static String a(String str) {
        return String.format("%s#NotifyMessageStatus", str);
    }

    public static String b(String str, int i16) {
        return h9.ya() == null ? "" : h9.ya().G0(String.format("%s_%s_config", str, Integer.valueOf(i16)), "");
    }

    public static void c(String str, int i16, int i17) {
        if (h9.ya() == null) {
            return;
        }
        h9.ya().x2(String.format("%s_%s_local_version", str, Integer.valueOf(i16)), i17 + "");
    }

    public static void d(String str, int i16, int i17) {
        if (h9.ya() == null) {
            return;
        }
        h9.ya().x2(String.format("%s_%s_server_version", str, Integer.valueOf(i16)), i17 + "");
    }
}
