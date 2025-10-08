package com.tencent.mm.plugin.appbrand.jsapi.media;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class r4 implements s3.f {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f77188d;

    /* renamed from: e */
    public final /* synthetic */ JSONObject f77189e;

    /* renamed from: f */
    public final /* synthetic */ int f77190f;

    /* renamed from: g */
    public final /* synthetic */ y4 f77191g;

    public r4(y4 y4Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        this.f77191g = y4Var;
        this.f77188d = lVar;
        this.f77189e = jSONObject;
        this.f77190f = i16;
    }

    @Override // s3.f
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (i16 != 115) {
            return;
        }
        y4 y4Var = this.f77191g;
        int i17 = this.f77190f;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f77188d;
        if (iArr == null || iArr.length <= 0 || iArr[0] != 0) {
            lVar.a(i17, y4Var.o("fail:system permission denied"));
        } else {
            y4Var.A(lVar, this.f77189e, i17);
        }
    }
}
