package com.tencent.mm.plugin.webview.webcompt;

import gj4.x2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public final class m1 implements gj4.e {

    /* renamed from: a */
    public final /* synthetic */ r1 f177673a;

    public m1(r1 r1Var) {
        this.f177673a = r1Var;
    }

    @Override // gj4.e
    public final void c(String str, String str2, Map map) {
        HashMap map2 = new HashMap();
        kotlin.jvm.internal.o.d(str2);
        map2.put("err_msg", str2);
        if (map != null) {
            map2.putAll(map);
        }
        String strA = x2.a(str, map2, false, "");
        StringBuilder sb6 = new StringBuilder("WeixinWebCompt._callback(");
        kotlin.jvm.internal.o.d(str);
        sb6.append(a.c(str));
        sb6.append(", ");
        sb6.append(strA);
        sb6.append("['__params'])");
        r1.a(this.f177673a, sb6.toString());
    }
}
