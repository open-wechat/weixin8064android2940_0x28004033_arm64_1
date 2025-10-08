package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.map.geolocation.sapp.TencentLocationUtils;
import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObject;
import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObjectManager;
import java.util.Calendar;

/* loaded from: classes10.dex */
public class i4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f77016d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f77017e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f77018f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ double f77019g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m4 f77020h;

    public i4(m4 m4Var, boolean z16, String str, double d16, double d17) {
        this.f77020h = m4Var;
        this.f77016d = z16;
        this.f77017e = str;
        this.f77018f = d16;
        this.f77019g = d17;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16;
        String str = this.f77017e;
        m4 m4Var = this.f77020h;
        boolean z16 = this.f77016d;
        String strT = z16 ? m4Var.t(str) : str;
        n4 n4VarC = o4.C(strT);
        AppBrandLocalMediaObject appBrandLocalMediaObjectB = AppBrandLocalMediaObjectManager.b(m4Var.f77085d.f76820d, strT, null, z16 | true);
        if (appBrandLocalMediaObjectB == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMultiMedia", "handle image from mm-sight camera, get null obj from path: %s", str);
            JsApiChooseMultiMedia$ChooseResult jsApiChooseMultiMedia$ChooseResult = m4Var.f77086e;
            jsApiChooseMultiMedia$ChooseResult.f76833d = -2;
            m4Var.finishProcess(jsApiChooseMultiMedia$ChooseResult);
            return;
        }
        long timeInMillis = Calendar.getInstance().getTimeInMillis() / 1000;
        double dDistanceBetween = -1.0d;
        if (ru0.b.a(this.f77018f) && ru0.b.b(this.f77019g)) {
            if (m4Var.x() != null) {
                j16 = timeInMillis;
                dDistanceBetween = TencentLocationUtils.distanceBetween(r6.f181919d, r6.f181920e, this.f77018f, this.f77019g);
            } else {
                j16 = timeInMillis;
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiChooseMultiMedia", "calculate X fail, locData is null. pic_Path: %s.", str);
            }
        } else {
            j16 = timeInMillis;
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiChooseMultiMedia", "calculate X fail, lat/long is invalid. pic_Path: %s.", str);
        }
        String strW = m4Var.w(j16, dDistanceBetween);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMultiMedia", "handle image from mm-sight is done.", null);
        JsApiChooseMultiMedia$ChooseResult jsApiChooseMultiMedia$ChooseResult2 = m4Var.f77086e;
        jsApiChooseMultiMedia$ChooseResult2.f76833d = -1;
        jsApiChooseMultiMedia$ChooseResult2.f76834e = m4.C(appBrandLocalMediaObjectB.f71700d, appBrandLocalMediaObjectB.f71705i, n4VarC.f77099a, n4VarC.f77100b, n4VarC.f77101c, strW);
        m4Var.finishProcess(m4Var.f77086e);
    }
}
