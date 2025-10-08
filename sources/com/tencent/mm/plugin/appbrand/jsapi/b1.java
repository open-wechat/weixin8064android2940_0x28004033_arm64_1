package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Intent;
import android.net.Uri;
import java.util.List;

/* loaded from: classes4.dex */
public final class b1 {

    /* renamed from: a, reason: collision with root package name */
    public static final b1 f75360a = new b1();

    public final boolean a(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.CheckIsThirdAppInstalledLogic", "checkByDeepLinkUrl, deepLinkUrl: " + str, null);
        if (str == null) {
            return false;
        }
        List listW1 = com.tencent.mm.sdk.platformtools.x8.w1(com.tencent.mm.sdk.platformtools.a3.f181960a, new Intent("android.intent.action.VIEW", Uri.parse(str)));
        return !(listW1 == null || listW1.isEmpty());
    }
}
