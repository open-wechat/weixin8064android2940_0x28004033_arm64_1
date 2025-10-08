package com.tencent.mm.plugin.appbrand.jsapi.scanner;

import java.util.List;

/* loaded from: classes3.dex */
public final class c implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f78043d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f78044e;

    public c(List list, di5.l lVar) {
        this.f78043d = list;
        this.f78044e = lVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        JsApiDetectImageCode$A8KeyRespDataList jsApiDetectImageCode$A8KeyRespDataList = (JsApiDetectImageCode$A8KeyRespDataList) obj;
        int size = this.f78043d.size();
        int size2 = jsApiDetectImageCode$A8KeyRespDataList.f78029d.size();
        di5.l lVar = this.f78044e;
        if (size != size2) {
            lVar.invoke(null);
        } else {
            lVar.invoke(jsApiDetectImageCode$A8KeyRespDataList.f78029d);
        }
    }
}
