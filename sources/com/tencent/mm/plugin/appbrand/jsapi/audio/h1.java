package com.tencent.mm.plugin.appbrand.jsapi.audio;

import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class h1 implements s3.f {

    /* renamed from: d */
    public final /* synthetic */ t8 f74736d;

    /* renamed from: e */
    public final /* synthetic */ JSONObject f74737e;

    /* renamed from: f */
    public final /* synthetic */ int f74738f;

    /* renamed from: g */
    public final /* synthetic */ k1 f74739g;

    public h1(k1 k1Var, t8 t8Var, JSONObject jSONObject, int i16) {
        this.f74739g = k1Var;
        this.f74736d = t8Var;
        this.f74737e = jSONObject;
        this.f74738f = i16;
    }

    @Override // s3.f
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (i16 != 116) {
            return;
        }
        k1 k1Var = this.f74739g;
        int i17 = this.f74738f;
        t8 t8Var = this.f74736d;
        if (iArr == null || iArr.length <= 0 || iArr[0] != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Record.JsApiOperateRecorder", "operateRecorder, SYS_PERM_DENIED", null);
            t8Var.a(i17, k1Var.o("fail:system permission denied"));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Record.JsApiOperateRecorder", "PERMISSION_GRANTED, do invoke again", null);
            k1Var.A(t8Var, this.f74737e, i17);
        }
    }
}
