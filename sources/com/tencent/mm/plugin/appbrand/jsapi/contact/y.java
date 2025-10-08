package com.tencent.mm.plugin.appbrand.jsapi.contact;

import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import wq4.ze3;

/* loaded from: classes8.dex */
public class y implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ b0 f75899a;

    /* renamed from: b */
    public final /* synthetic */ h7 f75900b;

    /* renamed from: c */
    public final /* synthetic */ AppBrandSysConfigWC f75901c;

    /* renamed from: d */
    public final /* synthetic */ c0 f75902d;

    public y(c0 c0Var, b0 b0Var, h7 h7Var, AppBrandSysConfigWC appBrandSysConfigWC) {
        this.f75902d = c0Var;
        this.f75899a = b0Var;
        this.f75900b = h7Var;
        this.f75901c = appBrandSysConfigWC;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.protobuf.f fVar;
        if (i16 == 0 && i17 == 0 && (fVar = oVar.f66621b.f66604a) != null) {
            ze3 ze3Var = (ze3) fVar;
            m2.j("MicroMsg.JsApiEnterContact", "getsubbusinessinfo success, subBusinessUsername:%s", ze3Var.f415958d);
            x3.h(new x(this, ze3Var));
        } else {
            m2.e("MicroMsg.JsApiEnterContact", "getsubbusinessinfo cgi failed, errType = %d, errCode = %d, errMsg = %s, rr.resp = %s", Integer.valueOf(i16), Integer.valueOf(i17), str, oVar.f66621b.f66604a);
            b0 b0Var = this.f75899a;
            if (b0Var != null) {
                ((w) b0Var).a(false, "fail:cgi fail", null);
            }
        }
    }
}
