package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.cso.CsoLoader;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class i0 implements jh0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f28960a;

    public i0(z zVar, String str) {
        this.f28960a = str;
    }

    @Override // jh0.e
    public void loadLibrary(String str) {
        if (str.equals("mmwebrtc")) {
            String str2 = this.f28960a;
            m2.j("Luggage.BaseAppBrandServiceLogic", "load libmmwebrtc.so by path: %s", str2);
            CsoLoader.g(str2);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/luggage/sdk/jsapi/component/service/BaseAppBrandServiceLogic$2", "loadLibrary", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        ie0.a.f(obj, "com/tencent/luggage/sdk/jsapi/component/service/BaseAppBrandServiceLogic$2", "loadLibrary", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }
}
