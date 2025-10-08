package com.tencent.mm.plugin.appbrand.jsapi.pay;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes8.dex */
public class h2 implements h {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f77737a;

    /* renamed from: b */
    public final /* synthetic */ int f77738b;

    /* renamed from: c */
    public final /* synthetic */ i2 f77739c;

    public h2(i2 i2Var, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16) {
        this.f77739c = i2Var;
        this.f77737a = c0Var;
        this.f77738b = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.pay.h
    public void a(int i16, int i17, String str, Map map) {
        i2 i2Var = this.f77739c;
        int i18 = this.f77738b;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f77737a;
        if (i16 == 1) {
            c0Var.a(i18, i2Var.o("ok"));
            return;
        }
        if (i16 != 2) {
            c0Var.a(i18, i2Var.o("cancel"));
        } else if (x8.K0(str)) {
            c0Var.a(i18, i2Var.o("fail"));
        } else {
            c0Var.a(i18, i2Var.o(String.format("fail %s", str)));
        }
    }
}
