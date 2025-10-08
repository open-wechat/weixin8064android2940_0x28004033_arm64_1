package com.tencent.mm.plugin.appbrand.jsapi.auth;

import java.util.HashMap;
import wq4.fr3;

/* loaded from: classes6.dex */
public final class t2 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f75272a;

    /* renamed from: b */
    public final /* synthetic */ int f75273b;

    /* renamed from: c */
    public final /* synthetic */ w2 f75274c;

    public t2(com.tencent.mm.plugin.appbrand.y yVar, int i16, w2 w2Var) {
        this.f75272a = yVar;
        this.f75273b = i16;
        this.f75274c = w2Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        oh5.o oVar = (oh5.o) obj;
        fr3 fr3Var = (fr3) oVar.f319915d;
        String str = (String) oVar.f319916e;
        String str2 = (String) oVar.f319917f;
        Integer numValueOf = fr3Var != null ? Integer.valueOf(fr3Var.f399330d) : null;
        int i16 = this.f75273b;
        com.tencent.mm.plugin.appbrand.y yVar = this.f75272a;
        w2 w2Var = this.f75274c;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            HashMap map = new HashMap();
            map.put("code", str);
            yVar.a(i16, w2Var.r("ok", map));
        } else if (numValueOf == null) {
            StringBuilder sb6 = new StringBuilder("fail invalid ");
            w2Var.getClass();
            if (kotlin.jvm.internal.o.b(str2, "/cgi-bin/mmbiz-bin/js-login")) {
                str2 = "js-login";
            } else if (kotlin.jvm.internal.o.b(str2, "/cgi-bin/mmbiz-bin/js-login-confirm")) {
                str2 = "js-login-confirm";
            }
            sb6.append(str2);
            sb6.append(" response");
            yVar.a(i16, w2Var.o(sb6.toString()));
        } else {
            StringBuilder sb7 = new StringBuilder("fail ");
            w2Var.getClass();
            if (kotlin.jvm.internal.o.b(str2, "/cgi-bin/mmbiz-bin/js-login")) {
                str2 = "js-login";
            } else if (kotlin.jvm.internal.o.b(str2, "/cgi-bin/mmbiz-bin/js-login-confirm")) {
                str2 = "js-login-confirm";
            }
            sb7.append(str2);
            sb7.append(" response errcode=");
            sb7.append(numValueOf);
            sb7.append(" errmsg=");
            sb7.append(fr3Var.f399331e);
            yVar.a(i16, w2Var.o(sb7.toString()));
        }
        return oh5.f0.f319900a;
    }
}
