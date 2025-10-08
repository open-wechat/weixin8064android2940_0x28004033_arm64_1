package com.tencent.mm.pluginsdk.ui.tools;

import java.util.Map;

/* loaded from: classes7.dex */
public class k0 extends rn0.h {

    /* renamed from: b, reason: collision with root package name */
    public int f181291b = 0;

    @Override // rn0.h
    public rn0.h a() {
        k0 k0Var = new k0();
        k0Var.f181291b = this.f181291b;
        return k0Var;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, rn0.q qVar, String str, dm.g gVar, int i16, int i17) {
        sb6.append("<directshare>");
        sb6.append(this.f181291b);
        sb6.append("</directshare>");
    }

    @Override // rn0.h
    public void d(Map map, rn0.q qVar) {
        String str = (String) map.get(".msg.appmsg.directshare");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        this.f181291b = com.tencent.mm.sdk.platformtools.x8.D1(str, 0);
    }
}
