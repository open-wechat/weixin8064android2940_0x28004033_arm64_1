package com.tencent.mm.plugin.appbrand.jsapi.file;

import android.util.ArrayMap;

/* loaded from: classes8.dex */
public final class s0 implements com.tencent.mm.plugin.appbrand.utils.b3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayMap f76340a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f76341b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ je.c f76342c;

    public s0(ArrayMap arrayMap, String str, je.c cVar) {
        this.f76340a = arrayMap;
        this.f76341b = str;
        this.f76342c = cVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.b3
    public void b(String str) {
        String str2;
        if (str == null || str.length() == 0) {
            str2 = "fail";
        } else {
            str2 = "fail " + str;
        }
        this.f76340a.put(this.f76341b, str2);
        this.f76342c.a();
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.b3
    public void onSuccess(String str) {
        this.f76340a.put(this.f76341b, "ok");
        this.f76342c.a();
    }
}
