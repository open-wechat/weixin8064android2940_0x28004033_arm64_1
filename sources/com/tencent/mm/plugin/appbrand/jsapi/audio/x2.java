package com.tencent.mm.plugin.appbrand.jsapi.audio;

import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class x2 implements s3.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t8 f74838d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f74839e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f74840f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b3 f74841g;

    public x2(b3 b3Var, t8 t8Var, JSONObject jSONObject, int i16) {
        this.f74841g = b3Var;
        this.f74838d = t8Var;
        this.f74839e = jSONObject;
        this.f74840f = i16;
    }

    @Override // s3.f
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (i16 != 116) {
            return;
        }
        b3 b3Var = this.f74841g;
        int i17 = this.f74840f;
        t8 t8Var = this.f74838d;
        if (iArr == null || iArr.length <= 0 || iArr[0] != 0) {
            t8Var.a(i17, b3Var.o("fail:system permission denied"));
        } else {
            b3Var.A(t8Var, this.f74839e, i17);
        }
    }
}
