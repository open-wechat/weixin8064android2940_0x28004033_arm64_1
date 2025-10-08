package com.tencent.mm.plugin.appbrand.jsapi.contact;

import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import wq4.ze3;

/* loaded from: classes8.dex */
public class j0 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ m0 f75843a;

    /* renamed from: b */
    public final /* synthetic */ h7 f75844b;

    /* renamed from: c */
    public final /* synthetic */ n0 f75845c;

    public j0(n0 n0Var, m0 m0Var, h7 h7Var) {
        this.f75845c = n0Var;
        this.f75843a = m0Var;
        this.f75844b = h7Var;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.protobuf.f fVar;
        if (i16 == 0 && i17 == 0 && (fVar = oVar.f66621b.f66604a) != null) {
            ze3 ze3Var = (ze3) fVar;
            m2.j("MicroMsg.JsApiPrivateEnterContact", "getsubbusinessinfo success, subBusinessUsername:%s", ze3Var.f415958d);
            x3.h(new i0(this, ze3Var));
        } else {
            m2.e("MicroMsg.JsApiPrivateEnterContact", "getsubbusinessinfo cgi failed, errType = %d, errCode = %d, errMsg = %s, rr.resp = %s", Integer.valueOf(i16), Integer.valueOf(i17), str, oVar.f66621b.f66604a);
            m0 m0Var = this.f75843a;
            if (m0Var != null) {
                ((f0) m0Var).a(false, "fail:cgi fail", null);
            }
        }
    }
}
