package com.tencent.mm.plugin.appbrand.jsapi;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class q3 implements r53.v2 {

    /* renamed from: a */
    public final /* synthetic */ l f77961a;

    /* renamed from: b */
    public final /* synthetic */ int f77962b;

    /* renamed from: c */
    public final /* synthetic */ r3 f77963c;

    public q3(l lVar, int i16, r3 r3Var) {
        this.f77961a = lVar;
        this.f77962b = i16;
        this.f77963c = r3Var;
    }

    @Override // r53.v2
    public final void a(boolean z16, String str, String str2) {
        r3 r3Var = this.f77963c;
        int i16 = this.f77962b;
        l lVar = this.f77961a;
        if (z16) {
            if (str2 == null || str2.length() == 0) {
                HashMap map = new HashMap();
                map.put("openId", str2);
                if (lVar != null) {
                    lVar.a(i16, r3Var.r("ok", map));
                    return;
                }
                return;
            }
        }
        if (lVar != null) {
            lVar.a(i16, r3Var.o("fail"));
        }
    }
}
