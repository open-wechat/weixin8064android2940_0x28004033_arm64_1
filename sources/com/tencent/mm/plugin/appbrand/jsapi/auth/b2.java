package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;

/* loaded from: classes6.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandProxyUIProcessTask$ProcessRequest f74948d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        super(1);
        this.f74948d = appBrandProxyUIProcessTask$ProcessRequest;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ImageView img = (ImageView) obj;
        kotlin.jvm.internal.o.g(img, "img");
        vu0.a aVarB = vu0.a.b();
        String iconURL = ((JsApiGetPhoneNumberForFakeNative$GetPhoneNumRequest) this.f74948d).getIconURL();
        wu0.f fVar = new wu0.f();
        fVar.f417299t = true;
        fVar.f417294o = R.drawable.bgo;
        fVar.f417282c = true;
        aVarB.h(iconURL, img, fVar.a());
        return oh5.f0.f319900a;
    }
}
