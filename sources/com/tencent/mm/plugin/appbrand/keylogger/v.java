package com.tencent.mm.plugin.appbrand.keylogger;

import com.tencent.mm.plugin.appbrand.report.quality.s1;
import com.tencent.mm.plugin.appbrand.report.quality.u1;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class v {

    /* renamed from: a */
    public final Map f79332a = new HashMap();

    public v(r rVar) {
    }

    public void a(String str, String str2, y81.a aVar, long j16) {
        List list = (List) ((HashMap) this.f79332a).get(str);
        if (list == null) {
            return;
        }
        for (int i16 = 0; i16 < list.size(); i16++) {
            u1 u1Var = (u1) ((y81.e) list.get(i16));
            u1Var.getClass();
            u1Var.e(str2, aVar, j16, s1.f83263e);
        }
    }

    public final void b(String str, u uVar) {
        List list = (List) ((HashMap) this.f79332a).get(str);
        if (list == null) {
            return;
        }
        for (int i16 = 0; i16 < list.size(); i16++) {
            uVar.a((y81.e) list.get(i16));
        }
    }
}
