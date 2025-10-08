package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.qe;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class r implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ k6 f76207a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f76208b;

    /* renamed from: c */
    public final /* synthetic */ int f76209c;

    /* renamed from: d */
    public final /* synthetic */ v f76210d;

    public r(k6 k6Var, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16, v vVar) {
        this.f76207a = k6Var;
        this.f76208b = c0Var;
        this.f76209c = i16;
        this.f76210d = vVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        Bitmap bitmapA = qe.a(this.f76207a);
        if (bitmapA == null || bitmapA.isRecycled()) {
            e65.u.b().a(null);
            StringBuilder sb6 = new StringBuilder("save failed, appId=");
            com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f76208b;
            sb6.append(c0Var.getAppId());
            m2.e("MicroMsg.AppBrand.JsApiSaveRuntimeSnapshot", sb6.toString(), null);
            c0Var.a(this.f76209c, this.f76210d.o("fail"));
        }
        return bitmapA;
    }
}
