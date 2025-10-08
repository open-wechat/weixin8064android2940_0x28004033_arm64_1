package gv4;

import java.lang.reflect.Field;

/* loaded from: classes11.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static String f256421a = "";

    /* renamed from: b, reason: collision with root package name */
    public static boolean f256422b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f256423c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f256424d;

    public static final Object a(String str) {
        try {
            Class<?> cls = Class.forName(f256421a + ".svg.SVGBuildConfig");
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(cls);
        } catch (ClassNotFoundException e16) {
            d.c("MicroMSG.WeChatSVGConfig", e16, "ClassNotFoundException", new Object[0]);
            return null;
        } catch (IllegalAccessException e17) {
            d.c("MicroMSG.WeChatSVGConfig", e17, "IllegalAccessException", new Object[0]);
            return null;
        } catch (IllegalArgumentException e18) {
            d.c("MicroMSG.WeChatSVGConfig", e18, "IllegalArgumentException", new Object[0]);
            return null;
        } catch (NoSuchFieldException e19) {
            d.c("MicroMSG.WeChatSVGConfig", e19, "NoSuchFieldException", new Object[0]);
            return null;
        }
    }

    public static final boolean b() {
        if (!f256422b) {
            Object objA = a("WxSVGCode");
            if (objA == null) {
                f256423c = false;
            } else {
                f256423c = ((Boolean) objA).booleanValue();
            }
            d.b("MicroMSG.WeChatSVGConfig", "Initialized mUsingWeChatSVGCode %s", Boolean.valueOf(f256423c));
            f256422b = true;
        }
        return !f256423c;
    }
}
