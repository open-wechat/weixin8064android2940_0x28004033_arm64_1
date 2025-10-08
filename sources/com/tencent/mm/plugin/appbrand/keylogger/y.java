package com.tencent.mm.plugin.appbrand.keylogger;

import com.tencent.mm.plugin.appbrand.report.quality.s1;
import com.tencent.mm.plugin.appbrand.report.quality.u1;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class y {

    /* renamed from: a, reason: collision with root package name */
    public static final x f79336a = new x();

    public static void a(String str, y81.a aVar, String str2, String str3) {
        v vVar = t.f79331a;
        String str4 = ((y81.h) aVar).f432835a;
        long jA = f79336a.a(str4, str, aVar);
        List list = (List) ((HashMap) vVar.f79332a).get(str4);
        if (list == null) {
            return;
        }
        for (int i16 = 0; i16 < list.size(); i16++) {
            u1 u1Var = (u1) ((y81.e) list.get(i16));
            u1Var.getClass();
            u1Var.e(str, aVar, jA, s1.f83263e);
        }
    }
}
