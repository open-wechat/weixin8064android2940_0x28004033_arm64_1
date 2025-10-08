package com.tencent.mm.pluginsdk.ui.tools;

import java.util.Map;

/* loaded from: classes7.dex */
public final class o0 extends rn0.h {

    /* renamed from: b, reason: collision with root package name */
    public int f181350b;

    @Override // rn0.h
    public rn0.h a() {
        o0 o0Var = new o0();
        o0Var.f181350b = this.f181350b;
        return o0Var;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, rn0.q qVar, String str, dm.g gVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(sb6, "sb");
        sb6.append("<referfromscene>");
        sb6.append(this.f181350b);
        sb6.append("</referfromscene>");
    }

    @Override // rn0.h
    public void d(Map values, rn0.q content) {
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(content, "content");
        String str = (String) values.get(".msg.appmsg.referfromscene");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        this.f181350b = com.tencent.mm.sdk.platformtools.x8.D1(str, 0);
    }
}
