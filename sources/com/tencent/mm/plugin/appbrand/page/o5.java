package com.tencent.mm.plugin.appbrand.page;

import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/page/o5;", "Lcom/tencent/mm/plugin/appbrand/jsapi/f0;", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class o5 implements com.tencent.mm.plugin.appbrand.jsapi.f0 {

    /* renamed from: d */
    public final ICommLibReader f81845d;

    /* renamed from: e */
    public final com.tencent.mm.plugin.appbrand.appcache.y3 f81846e;

    /* renamed from: f */
    public final oh5.g f81847f;

    public o5(ICommLibReader iCommLibReader, com.tencent.mm.plugin.appbrand.appcache.y3 wxaPkgFileProvider) {
        kotlin.jvm.internal.o.g(wxaPkgFileProvider, "wxaPkgFileProvider");
        this.f81845d = iCommLibReader;
        this.f81846e = wxaPkgFileProvider;
        this.f81847f = oh5.h.a(new n5(this));
    }

    public final boolean a() {
        return ((Boolean) ((oh5.n) this.f81847f).getValue()).booleanValue();
    }
}
