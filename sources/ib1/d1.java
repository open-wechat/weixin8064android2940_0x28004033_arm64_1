package ib1;

import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* loaded from: classes8.dex */
public abstract class d1 {

    /* renamed from: a, reason: collision with root package name */
    public static final List f269089a = Arrays.asList("scope.userLocation", "scope.camera");

    public static String a(String str, AppBrandRuntime appBrandRuntime) {
        str.getClass();
        if (str.equals("scope.camera")) {
            return appBrandRuntime.f70463d.getString(R.string.a0_);
        }
        h21.g gVar = (h21.g) ((HashMap) appBrandRuntime.P().f258352n).get(str);
        if (gVar == null) {
            return null;
        }
        return gVar.f258199b;
    }

    public static boolean b(String str, h21.o0 o0Var) {
        String[] strArr;
        boolean z16;
        if (!f269089a.contains(str)) {
            if (!(o0Var instanceof AppBrandSysConfigLU) || (strArr = ((AppBrandSysConfigLU) o0Var).Y.U) == null) {
                return false;
            }
            int length = strArr.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    z16 = false;
                    break;
                }
                if (Objects.equals(strArr[i16], str)) {
                    z16 = true;
                    break;
                }
                i16++;
            }
            if (!z16) {
                return false;
            }
        }
        str.getClass();
        if (str.equals("scope.userLocation")) {
            return o0Var.f258273n;
        }
        return true;
    }
}
