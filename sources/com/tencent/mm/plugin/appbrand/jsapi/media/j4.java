package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.map.geolocation.sapp.TencentLocationUtils;
import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalVideoObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import java.util.Calendar;

/* loaded from: classes10.dex */
public class j4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f77039d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ double f77040e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f77041f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m4 f77042g;

    public j4(m4 m4Var, String str, double d16, double d17) {
        this.f77042g = m4Var;
        this.f77039d = str;
        this.f77040e = d16;
        this.f77041f = d17;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        String str = this.f77039d;
        com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        boolean zB = !z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b);
        m4 m4Var = this.f77042g;
        if (!zB) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMultiMedia", "take media camera, mVideoFilePath is %s, the file not exist, fail", str);
            JsApiChooseMultiMedia$ChooseResult jsApiChooseMultiMedia$ChooseResult = m4Var.f77086e;
            jsApiChooseMultiMedia$ChooseResult.f76833d = -2;
            m4Var.finishProcess(jsApiChooseMultiMedia$ChooseResult);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMultiMedia", "take media camera, the mVideoFilePath file exist, success", null);
        m4Var.f77086e.f76833d = -1;
        AppBrandLocalVideoObject appBrandLocalVideoObjectS = m4Var.s(str, false);
        if (appBrandLocalVideoObjectS == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMultiMedia", "addVideoItem fail ,mVideoFilePath is %s", str);
            JsApiChooseMultiMedia$ChooseResult jsApiChooseMultiMedia$ChooseResult2 = m4Var.f77086e;
            jsApiChooseMultiMedia$ChooseResult2.f76833d = -2;
            m4Var.finishProcess(jsApiChooseMultiMedia$ChooseResult2);
            return;
        }
        String strU = m4Var.u(str);
        String strR = !x8.K0(strU) ? m4Var.r(strU) : "";
        long timeInMillis = Calendar.getInstance().getTimeInMillis() / 1000;
        double dDistanceBetween = -1.0d;
        if (ru0.b.a(this.f77040e) && ru0.b.b(this.f77041f)) {
            if (m4Var.x() != null) {
                dDistanceBetween = TencentLocationUtils.distanceBetween(r5.f181919d, r5.f181920e, this.f77040e, this.f77041f);
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiChooseMultiMedia", "calculate X fail, locData is null. video_Path: %s.", str);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiChooseMultiMedia", "calculate X fail, lat/long is invalid. video_Path: %s.", str);
        }
        m4Var.f77086e.f76834e = m4.D(appBrandLocalVideoObjectS.f71700d, appBrandLocalVideoObjectS.f71711o, appBrandLocalVideoObjectS.f71712p, appBrandLocalVideoObjectS.f71713q, appBrandLocalVideoObjectS.f71710n, strR, m4Var.w(timeInMillis, dDistanceBetween));
        m4Var.finishProcess(m4Var.f77086e);
    }
}
