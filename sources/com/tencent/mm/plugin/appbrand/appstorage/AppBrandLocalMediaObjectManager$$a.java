package com.tencent.mm.plugin.appbrand.appstorage;

import java.util.Collection;

/* loaded from: classes8.dex */
public final /* synthetic */ class AppBrandLocalMediaObjectManager$$a implements v55.m0 {
    @Override // v55.m0
    public final Object a() {
        Collection collection = AppBrandLocalMediaObjectManager.f71707a;
        String strD = vj0.b.D();
        if (!strD.endsWith("/")) {
            strD = strD.concat("/");
        }
        return strD + "wxafiles/";
    }
}
