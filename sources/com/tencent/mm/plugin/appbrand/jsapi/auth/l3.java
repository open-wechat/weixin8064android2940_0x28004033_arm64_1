package com.tencent.mm.plugin.appbrand.jsapi.auth;

import com.tencent.mm.plugin.appbrand.jsapi.oe;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class l3 extends n3 {

    /* renamed from: e */
    public final String f75162e;

    /* renamed from: f */
    public final f51.d f75163f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(h4 sharedContext, String str, f51.d errInfo, JSONObject jSONObject, int i16, kotlin.jvm.internal.i iVar) {
        super(sharedContext, null);
        str = (i16 & 2) != 0 ? null : str;
        kotlin.jvm.internal.o.g(sharedContext, "sharedContext");
        kotlin.jvm.internal.o.g(errInfo, "errInfo");
        this.f75162e = str;
        this.f75163f = errInfo;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.n3
    public void d() {
        h4 h4Var = this.f75074d;
        oe oeVar = h4Var.f75106e;
        j4 j4Var = h4Var.f75105d;
        JSONObject jSONObject = oeVar.f77596c;
        String str = this.f75162e;
        f51.d dVar = this.f75163f;
        int i16 = oeVar.f77598e;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = oeVar.f77595b;
        if (jSONObject == null) {
            lVar.a(i16, j4Var.q(str, dVar, null));
        } else {
            lVar.a(i16, j4Var.q(str, dVar, jSONObject));
        }
    }
}
