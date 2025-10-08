package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.cso.CsoLoader;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes6.dex */
public class n0 implements eg.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f29007a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f29008b;

    public n0(z zVar, String str, String str2) {
        this.f29007a = str;
        this.f29008b = str2;
    }

    @Override // eg.e
    public void loadLibrary(String str) {
        if (str.equals("magicar")) {
            String str2 = this.f29007a;
            m2.j("Luggage.BaseAppBrandServiceLogic", "load libmagciar.so by path: %s", str2);
            Set set = eo.d0.f222277a;
            eo.b0 b0Var = eo.b0.f222274a;
            System.load(str2);
            return;
        }
        if (str.equals("weslam")) {
            String str3 = this.f29008b;
            m2.j("Luggage.BaseAppBrandServiceLogic", "load libweslam.so by path: %s", str3);
            Set set2 = eo.d0.f222277a;
            eo.b0 b0Var2 = eo.b0.f222274a;
            System.load(str3);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/luggage/sdk/jsapi/component/service/BaseAppBrandServiceLogic$7", "loadLibrary", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        ie0.a.f(obj, "com/tencent/luggage/sdk/jsapi/component/service/BaseAppBrandServiceLogic$7", "loadLibrary", "(Ljava/lang/String;)V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }
}
