package vn;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public abstract class a1 {
    public static boolean a() throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            String str = (String) cls.getMethod("getOsBrand", new Class[0]).invoke(cls, new Object[0]);
            m2.j("MicroMsg.HarmonyOSHelper", "OsBrand: %s", str);
            return "harmony".equals(str);
        } catch (ClassNotFoundException unused) {
            m2.e("MicroMsg.HarmonyOSHelper", "occured ClassNotFoundException", null);
            return false;
        } catch (NoSuchMethodException unused2) {
            m2.e("MicroMsg.HarmonyOSHelper", "occured NoSuchMethodException", null);
            return false;
        } catch (Exception unused3) {
            m2.e("MicroMsg.HarmonyOSHelper", "occur other problem", null);
            return false;
        }
    }
}
