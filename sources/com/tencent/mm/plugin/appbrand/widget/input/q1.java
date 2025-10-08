package com.tencent.mm.plugin.appbrand.widget.input;

import android.os.Looper;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes8.dex */
public enum q1 {
    ;


    /* renamed from: d */
    public static final Map f86370d;

    /* renamed from: e */
    public static final Set f86371e;

    /* renamed from: f */
    public static final t0.b f86372f;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(MimeTypes.BASE_TYPE_TEXT);
        hashSet.add("emoji");
        hashSet.add("number");
        hashSet.add("digit");
        hashSet.add("idcard");
        hashSet.add("CommercialScanCodePayment");
        hashSet.add("safe-password");
        hashSet.add("encrypt-text");
        hashSet.add("encrypt-number");
        hashSet.add("encrypt-digit");
        hashSet.add("encrypt-idcard");
        hashSet.add("encrypt-bankcard");
        f86371e = Collections.unmodifiableSet(hashSet);
        HashMap map = new HashMap(3);
        map.put("digit", 2);
        map.put("encrypt-digit", 2);
        map.put("number", 0);
        map.put("encrypt-number", 0);
        map.put("idcard", 1);
        map.put("encrypt-idcard", 1);
        map.put("encrypt-bankcard", 0);
        f86370d = Collections.unmodifiableMap(map);
        f86372f = new t0.b();
    }

    public static o4 a(com.tencent.mm.plugin.appbrand.page.p5 p5Var, int i16) {
        Set<o4> setC;
        if (p5Var != null && (setC = m.f86280a.c(p5Var)) != null) {
            for (o4 o4Var : setC) {
                if (o4Var != null) {
                    if (o4Var.h() != null && ((d4) ((s4) o4Var.h())).getInputId() == i16) {
                        return o4Var;
                    }
                }
            }
        }
        return null;
    }

    public static o4 b(com.tencent.mm.plugin.appbrand.page.p5 p5Var) {
        s4 s4Var;
        if (p5Var == null || (s4Var = (s4) f86372f.getOrDefault(p5Var, null)) == null) {
            return null;
        }
        return a(p5Var, ((d4) s4Var).getInputId());
    }

    public static boolean c(com.tencent.mm.plugin.appbrand.page.p5 p5Var, Integer num) {
        if (num == null) {
            try {
                s4 s4Var = (s4) f86372f.getOrDefault(p5Var, null);
                if (s4Var == null) {
                    return false;
                }
                num = Integer.valueOf(((d4) s4Var).getInputId());
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandInputService", th6, "[NOT CRASH]", new Object[0]);
                return false;
            }
        }
        o4 o4VarA = a(p5Var, num.intValue());
        if (o4VarA != null) {
            return o4VarA.hideKeyboard();
        }
        return false;
    }

    public static boolean d(String str) {
        return "encrypt-digit".equalsIgnoreCase(str) || "encrypt-number".equalsIgnoreCase(str) || "encrypt-idcard".equalsIgnoreCase(str) || "encrypt-bankcard".equalsIgnoreCase(str);
    }

    public static boolean e(String str) {
        return ("digit".equalsIgnoreCase(str) || "number".equalsIgnoreCase(str) || "idcard".equalsIgnoreCase(str)) || d(str);
    }

    public static boolean g(String str) {
        return "CommercialScanCodePayment".equalsIgnoreCase(str);
    }

    public static void h(com.tencent.mm.plugin.appbrand.page.p5 p5Var, s4 s4Var) {
        if (p5Var == null || s4Var == null) {
            return;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            zc1.k0.b(new p1(p5Var, s4Var));
            return;
        }
        t0.b bVar = f86372f;
        if (bVar.getOrDefault(p5Var, null) == s4Var) {
            bVar.remove(p5Var);
        }
    }

    public static q1 valueOf(String str) {
        s.e.a(Enum.valueOf(q1.class, str));
        return null;
    }
}
