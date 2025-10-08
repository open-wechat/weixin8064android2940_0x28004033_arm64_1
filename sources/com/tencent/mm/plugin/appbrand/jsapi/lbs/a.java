package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class a implements ue.o {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f76604a;

    /* renamed from: b */
    public final /* synthetic */ JSONObject f76605b;

    /* renamed from: c */
    public final /* synthetic */ int f76606c;

    /* renamed from: d */
    public final /* synthetic */ b f76607d;

    public a(b bVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        this.f76607d = bVar;
        this.f76604a = lVar;
        this.f76605b = jSONObject;
        this.f76606c = i16;
    }

    @Override // ue.o
    public void b(String[] strArr, int[] iArr) {
        int i16 = this.f76606c;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f76604a;
        b bVar = this.f76607d;
        if (iArr != null && iArr.length > 0 && iArr[0] == 0) {
            m2.j("MicroMsg.AppBrand.BaseLbsAsyncJsApi", "PERMISSION_GRANTED, do invoke again", null);
            bVar.A(lVar, this.f76605b, i16);
        } else {
            m2.e("MicroMsg.AppBrand.BaseLbsAsyncJsApi", "SYS_PERM_DENIED", null);
            bVar.f76609g = true;
            lVar.a(i16, bVar.o("fail:system permission denied"));
        }
    }
}
