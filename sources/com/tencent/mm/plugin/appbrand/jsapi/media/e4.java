package com.tencent.mm.plugin.appbrand.jsapi.media;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class e4 implements s3.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f76938d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f76939e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f76940f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o4 f76941g;

    public e4(o4 o4Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        this.f76941g = o4Var;
        this.f76938d = lVar;
        this.f76939e = jSONObject;
        this.f76940f = i16;
    }

    @Override // s3.f
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (i16 != 113) {
            return;
        }
        o4 o4Var = this.f76941g;
        int i17 = this.f76940f;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f76938d;
        if (iArr == null || iArr.length <= 0 || iArr[0] != 0) {
            lVar.a(i17, o4Var.o("fail:system permission denied"));
        } else {
            o4Var.A(lVar, this.f76939e, i17);
        }
    }
}
