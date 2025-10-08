package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.plugin.finder.storage.a20;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class k1 {

    /* renamed from: a, reason: collision with root package name */
    public static final wk5.t f96830a;

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f96831b;

    static {
        a20 a20Var = a20.f118939a;
        String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_finder_at_email_regex_android, "", true);
        if (strFa == null || kotlin.jvm.internal.o.b(strFa, "")) {
            strFa = "^@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderConfig", "endStr: ".concat(strFa), null);
        }
        f96830a = new wk5.t(strFa);
        ArrayList arrayList = new ArrayList();
        for (String str : a20Var.d()) {
            try {
                arrayList.add(new wk5.t(str));
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderAtUtil", "ENDCHARS parse crash, crashStr=" + str + ", error=" + th6, null);
            }
        }
        f96831b = arrayList;
    }
}
