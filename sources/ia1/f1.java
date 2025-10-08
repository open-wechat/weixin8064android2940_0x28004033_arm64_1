package ia1;

import android.content.Context;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.net.URL;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import wq4.j64;
import wq4.l64;
import wq4.v37;

/* loaded from: classes4.dex */
public abstract class f1 {
    public static boolean a() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return vs4.c.a();
    }

    public static e1 b(Map map, String str) {
        e1 e1Var = new e1();
        HashMap map2 = null;
        try {
            if (a()) {
                r4 r4VarI = r4.I("weixin_mini_program_debug_info", 2, null);
                if (r4VarI != null) {
                    e1Var.f268735a = r4VarI.getString("weixin_mini_program_debug_host", "");
                    e1Var.f268736b = r4VarI.getInt("weixin_mini_program_debug_port", 0);
                    if (str != null && !str.isEmpty()) {
                        e1Var.f268737c = new URL(str).getHost();
                    }
                    m2.j("MicroMsg.DebugProxyUtils", "getMiniProgramDebugConfig, mmkvName:%s, customIp:%s, customPort:%d", "weixin_mini_program_debug_info", e1Var.f268735a, Integer.valueOf(e1Var.f268736b));
                } else {
                    m2.e("MicroMsg.DebugProxyUtils", "getMiniProgramDebugConfig, mmkv is null, mmkvName:%s", "weixin_mini_program_debug_info");
                }
            } else {
                m2.j("MicroMsg.DebugProxyUtils", "getMiniProgramDebugConfig, not debug environment", null);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.DebugProxyUtils", "getMiniProgramDebugConfig, exception", e16);
        }
        if (map != null) {
            if (a()) {
                try {
                    Context context = a3.f181960a;
                    if (context == null) {
                        m2.e("MicroMsg.DebugProxyUtils", "getWxpTestHeaders, MMApplicationContext.getContext() get a null context!", null);
                    } else {
                        int i16 = context.getSharedPreferences(a3.e(), 0).getInt("pay_uat_test_environment_id", 0);
                        if (i16 != 0) {
                            m2.j("MicroMsg.DebugProxyUtils", "getWxpTestHeaders, testId: %d", Integer.valueOf(i16));
                            v37 v37Var = new v37();
                            v37Var.f412217d = i16;
                            byte[] byteArray = v37Var.toByteArray();
                            m2.j("MicroMsg.DebugProxyUtils", "getWxpTestHeaders, info byte array length: %d", Integer.valueOf(byteArray.length));
                            l64 l64Var = new l64();
                            l64Var.f403802d = "WXPAY_TEST_ENV_INFO";
                            l64Var.f403803e = new com.tencent.mm.protobuf.g(byteArray, 0, byteArray.length);
                            m2.j("MicroMsg.DebugProxyUtils", "getWxpTestHeaders, item: %s", l64Var.toJSON());
                            LinkedList linkedList = new LinkedList();
                            linkedList.add(l64Var);
                            j64 j64Var = new j64();
                            j64Var.f402121e = 0;
                            j64Var.f402120d = linkedList;
                            m2.j("MicroMsg.DebugProxyUtils", "getWxpTestHeaders, header: %s", j64Var.toJSON());
                            String strEncodeToString = Base64.encodeToString(j64Var.toByteArray(), 2);
                            m2.j("MicroMsg.DebugProxyUtils", "getWxpTestHeaders, base64String: %s", strEncodeToString);
                            HashMap map3 = new HashMap();
                            map3.put("Wxp-Test", strEncodeToString);
                            map3.put("Wxp-Test-environmentId", String.valueOf(i16));
                            map2 = map3;
                        }
                    }
                } catch (Exception e17) {
                    m2.e("MicroMsg.DebugProxyUtils", "getWxpTestHeaders, exception", e17);
                }
            } else {
                m2.j("MicroMsg.DebugProxyUtils", "getWxpTestHeaders, not debug environment", null);
            }
            if (map2 != null) {
                e1Var.f268738d = map2;
                m2.j("MicroMsg.DebugProxyUtils", "setMiniProgramDebugProxy, Wxp-Test:%s, Wxp-Test-environmentId:%s", map2.get("Wxp-Test"), e1Var.f268738d.get("Wxp-Test-environmentId"));
            }
        }
        return e1Var;
    }
}
