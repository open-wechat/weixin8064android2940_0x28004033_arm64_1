package nt0;

/* loaded from: classes7.dex */
public abstract class f7 {
    public static e7 a(String str) {
        return new e7("@black.android", null, str, null, true, true);
    }

    public static e7 b(String str, String str2) {
        com.tencent.mm.storage.g9 g9VarE0;
        String str3;
        e7 e7Var = null;
        if (str != null && str.length() > 0 && (g9VarE0 = ((com.tencent.mm.storage.h9) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Na()).e0(str)) != null) {
            if (g9VarE0.f183415e == 1) {
                String str4 = g9VarE0.f183412b;
                String str5 = g9VarE0.f183413c.f183397a;
                if (str5 == null) {
                    str5 = "";
                }
                String str6 = "" + str5.replace("@", "");
                if (str2 != null) {
                    str3 = str6 + str2;
                } else {
                    str3 = str6;
                }
                String str7 = g9VarE0.f183413c.f183397a;
                e7Var = new e7("@domain.android", str4, str3, str7 != null ? str7 : "", g9VarE0.c(), true);
            }
        }
        return e7Var;
    }

    public static e7 c(String str) {
        com.tencent.mm.storage.g9 g9VarE0 = ((com.tencent.mm.storage.h9) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Na()).e0("@t.qq.com");
        if (g9VarE0 == null) {
            return null;
        }
        return new e7("@t.qq.com", null, str, null, g9VarE0.c(), (g9VarE0.f183414d & 2) != 0);
    }
}
