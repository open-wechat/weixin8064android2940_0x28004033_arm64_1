package com.tencent.mm.plugin.appbrand.appstorage;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import com.tencent.mm.sdk.platformtools.x8;
import h21.b5;
import h21.c5;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public abstract class z1 {

    /* renamed from: a */
    public static final int f71927a;

    /* renamed from: b */
    public static final Object[] f71928b;

    static {
        y1[] y1VarArr = y1.f71925d;
        f71927a = 4;
        f71928b = new Object[]{n1.NO_SUCH_KEY};
    }

    public static final void a(String appId, int i16, di5.l getter, di5.p setter) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(getter, "getter");
        kotlin.jvm.internal.o.g(setter, "setter");
        int[] iArrF = f(appId, getter, setter);
        if (ph5.z.D(iArrF, i16)) {
            return;
        }
        JSONArray jSONArray = new JSONArray((Collection) ph5.v.e(iArrF));
        jSONArray.put(i16);
        String strD = d(appId, "@@@TOTAL@STORAGE@ID@@@");
        String string = jSONArray.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        setter.invoke(strD, string);
    }

    public static final int b(String str, String str2) {
        if (str == null) {
            str = "";
        }
        int length = str.length();
        if (str2 == null) {
            str2 = "";
        }
        return length + str2.length();
    }

    public static final boolean c(int i16) {
        return i16 < 0 || i16 > f71927a;
    }

    public static final String d(String appId, String key) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(key, "key");
        return e(0, appId, key, "++");
    }

    public static final String e(int i16, String appId, String key, String separator) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(separator, "separator");
        StringBuilder sb6 = new StringBuilder();
        if (i16 > 0) {
            sb6.append(i16);
            sb6.append(separator);
        }
        sb6.append(appId);
        sb6.append(separator);
        sb6.append(key);
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public static final int[] f(String appId, di5.l getter, di5.p setter) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(getter, "getter");
        kotlin.jvm.internal.o.g(setter, "setter");
        String strD = d(appId, "@@@TOTAL@STORAGE@ID@@@");
        if (x8.K0(strD)) {
            return new int[]{0};
        }
        String str = (String) getter.invoke(strD);
        if (x8.K0(str)) {
            return new int[]{0};
        }
        JSONArray jSONArray = new JSONArray(str);
        if (jSONArray.length() <= 0) {
            return new int[]{0};
        }
        int length = jSONArray.length();
        ArrayList arrayList = new ArrayList(length);
        for (int i16 = 0; i16 < length; i16++) {
            arrayList.add(Integer.valueOf(jSONArray.getInt(i16)));
        }
        if (!arrayList.contains(0)) {
            arrayList.add(0);
        }
        return ph5.n0.P0(arrayList);
    }

    public static final int g(int i16, String appId) {
        int i17;
        int i18;
        kotlin.jvm.internal.o.g(appId, "appId");
        if (kotlin.jvm.internal.o.b("wxGlobal", appId)) {
            return AppBrandGlobalSystemConfig.b().f72788n;
        }
        b5 b5VarB = null;
        if (i16 != 0 && i16 != 2) {
            h21.u0 u0Var = h21.v0.f258388e;
            u0Var.getClass();
            if (TextUtils.isEmpty(appId)) {
                i17 = -1;
            } else {
                synchronized (u0Var.f258381a) {
                    i17 = u0Var.f258381a.get(appId.hashCode(), -1);
                }
            }
            if (i17 <= 0) {
                try {
                    b5VarB = c5.f258142b.b(appId, "dynamicInfo");
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppServiceSettingsResolver", e16, "queryWithAppId(%s)", appId);
                }
                Object[] objArr = new Object[2];
                objArr[0] = appId;
                objArr[1] = Integer.valueOf(b5VarB != null ? b5VarB.E0().f258385a.f72989e : -1);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppServiceSettingsResolver", "readAppOpendataLocalStorageMaxSizeInBytes, appId = %s, MaxLocalstorageSize = %d", objArr);
                i18 = b5VarB != null ? b5VarB.E0().f258385a.f72989e : 5;
                h21.u0 u0Var2 = h21.v0.f258388e;
                u0Var2.getClass();
                if (!TextUtils.isEmpty(appId)) {
                    synchronized (u0Var2.f258381a) {
                        u0Var2.f258381a.put(appId.hashCode(), i18);
                    }
                }
                i17 = i18;
            }
            return i17 * 1048576;
        }
        h21.u0 u0Var3 = h21.v0.f258387d;
        u0Var3.getClass();
        if (TextUtils.isEmpty(appId)) {
            i17 = -1;
        } else {
            synchronized (u0Var3.f258381a) {
                i17 = u0Var3.f258381a.get(appId.hashCode(), -1);
            }
        }
        if (i17 > 0) {
            return i17 * 1048576;
        }
        try {
            b5VarB = c5.f258142b.b(appId, "dynamicInfo");
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppServiceSettingsResolver", e17, "queryWithAppId(%s)", appId);
        }
        Object[] objArr2 = new Object[2];
        objArr2[0] = appId;
        objArr2[1] = Integer.valueOf(b5VarB != null ? b5VarB.E0().f258385a.f72988d : -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppServiceSettingsResolver", "readAppFileStorageMaxSizeInBytes, appId = %s, MaxLocalstorageSize = %d", objArr2);
        i18 = b5VarB != null ? b5VarB.E0().f258385a.f72988d : 5;
        h21.u0 u0Var4 = h21.v0.f258387d;
        u0Var4.getClass();
        if (!TextUtils.isEmpty(appId)) {
            synchronized (u0Var4.f258381a) {
                u0Var4.f258381a.put(appId.hashCode(), i18);
            }
        }
        i17 = i18;
        return i17 * 1048576;
    }

    public static final void h(String appId, int i16, di5.l getter, di5.p setter) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(getter, "getter");
        kotlin.jvm.internal.o.g(setter, "setter");
        List listW0 = ph5.z.w0(f(appId, getter, setter));
        ((ArrayList) listW0).remove(Integer.valueOf(i16));
        String strD = d(appId, "@@@TOTAL@STORAGE@ID@@@");
        String string = new JSONArray((Collection) listW0).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        setter.invoke(strD, string);
    }
}
