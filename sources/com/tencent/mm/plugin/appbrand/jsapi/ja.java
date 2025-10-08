package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Intent;

/* loaded from: classes14.dex */
public class ja implements ue.k {

    /* renamed from: a */
    public final /* synthetic */ JsApiOpenWeRunSetting$OpenWeRunSetting f76549a;

    public ja(JsApiOpenWeRunSetting$OpenWeRunSetting jsApiOpenWeRunSetting$OpenWeRunSetting) {
        this.f76549a = jsApiOpenWeRunSetting$OpenWeRunSetting;
    }

    @Override // ue.k
    public void onResult(int i16, Intent intent) {
        JsApiOpenWeRunSetting$OpenWeRunSetting jsApiOpenWeRunSetting$OpenWeRunSetting = this.f76549a;
        if (i16 == -1) {
            jsApiOpenWeRunSetting$OpenWeRunSetting.f74164g.a(jsApiOpenWeRunSetting$OpenWeRunSetting.f74165h, jsApiOpenWeRunSetting$OpenWeRunSetting.f74163f.o("ok"));
            jsApiOpenWeRunSetting$OpenWeRunSetting.r();
        } else if (i16 == 0) {
            jsApiOpenWeRunSetting$OpenWeRunSetting.f74164g.a(jsApiOpenWeRunSetting$OpenWeRunSetting.f74165h, jsApiOpenWeRunSetting$OpenWeRunSetting.f74163f.o("cancel"));
            jsApiOpenWeRunSetting$OpenWeRunSetting.r();
        } else {
            jsApiOpenWeRunSetting$OpenWeRunSetting.f74164g.a(jsApiOpenWeRunSetting$OpenWeRunSetting.f74165h, jsApiOpenWeRunSetting$OpenWeRunSetting.f74163f.o("fail"));
            jsApiOpenWeRunSetting$OpenWeRunSetting.r();
        }
    }
}
