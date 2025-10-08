package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.opensdk.channel.MMessageActV2;
import com.tencent.mm.opensdk.modelbiz.WXLaunchWxaRedirectingPage;
import com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.WechatNativeExtraDataInvokeFunctionalPage;
import com.tencent.mm.pluginsdk.model.app.k1;
import com.tencent.mm.sdk.platformtools.a3;
import j11.w0;

/* loaded from: classes9.dex */
public interface b {
    static void a(b bVar, WechatNativeExtraDataInvokeFunctionalPage invokeArgs, Context context, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: backToApp");
        }
        if ((i16 & 2) != 0) {
            context = null;
        }
        if ((i16 & 4) != 0) {
            str = null;
        }
        bVar.getClass();
        kotlin.jvm.internal.o.g(invokeArgs, "invokeArgs");
        Bundle bundle = new Bundle();
        WXLaunchWxaRedirectingPage.Resp resp = new WXLaunchWxaRedirectingPage.Resp(Bundle.EMPTY);
        String str2 = invokeArgs.f80660d;
        kotlin.jvm.internal.o.d(str2);
        resp.invokeTicket = str2;
        resp.callbackActivity = invokeArgs.f80667n;
        resp.errStr = str;
        resp.toBundle(bundle);
        k1.g(bundle);
        k1.h(bundle);
        we1.b bVar2 = we1.b.f391271a;
        String str3 = invokeArgs.f80660d;
        kotlin.jvm.internal.o.d(str3);
        Activity activityA = bVar2.a(str3);
        if (activityA != null) {
            activityA.overridePendingTransition(0, 0);
        }
        if (context == null) {
            context = a3.f181960a;
        }
        MMessageActV2.Args args = new MMessageActV2.Args();
        args.targetPkgName = invokeArgs.f80666m;
        args.bundle = bundle;
        args.flags = 268435456;
        MMessageActV2.send(context, args);
    }

    String b();

    void c(WechatNativeExtraDataInvokeFunctionalPage wechatNativeExtraDataInvokeFunctionalPage, w0 w0Var);
}
