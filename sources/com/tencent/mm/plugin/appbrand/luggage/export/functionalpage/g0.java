package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.opensdk.channel.MMessageActV2;
import com.tencent.mm.opensdk.modelbiz.WXLaunchWxaRedirectingPage;
import com.tencent.mm.pluginsdk.model.app.k1;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0005\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/luggage/export/functionalpage/NewSDKInvokeProcess$NewSdkInvokeBackData;", "kotlin.jvm.PlatformType", "data", "Lcom/tencent/mm/ipcinvoker/r;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "callback", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/plugin/appbrand/luggage/export/functionalpage/NewSDKInvokeProcess$NewSdkInvokeBackData;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes9.dex */
final class g0<InputType, ResultType> implements com.tencent.mm.ipcinvoker.i {

    /* renamed from: d, reason: collision with root package name */
    public static final g0 f80689d = new g0();

    public static void a(NewSDKInvokeProcess$NewSdkInvokeBackData newSDKInvokeProcess$NewSdkInvokeBackData, com.tencent.mm.ipcinvoker.r rVar, String str, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            str = null;
        }
        we1.b bVar = we1.b.f391271a;
        String str2 = newSDKInvokeProcess$NewSdkInvokeBackData.f80657d.f80660d;
        kotlin.jvm.internal.o.d(str2);
        bVar.a(str2);
        Bundle bundle = new Bundle();
        WXLaunchWxaRedirectingPage.Resp resp = new WXLaunchWxaRedirectingPage.Resp(Bundle.EMPTY);
        WechatNativeExtraDataInvokeFunctionalPage wechatNativeExtraDataInvokeFunctionalPage = newSDKInvokeProcess$NewSdkInvokeBackData.f80657d;
        String str3 = wechatNativeExtraDataInvokeFunctionalPage.f80660d;
        kotlin.jvm.internal.o.d(str3);
        resp.invokeTicket = str3;
        resp.callbackActivity = wechatNativeExtraDataInvokeFunctionalPage.f80667n;
        resp.errStr = str;
        resp.toBundle(bundle);
        k1.g(bundle);
        k1.h(bundle);
        Context context = a3.f181960a;
        MMessageActV2.Args args = new MMessageActV2.Args();
        args.targetPkgName = wechatNativeExtraDataInvokeFunctionalPage.f80666m;
        args.bundle = bundle;
        args.flags = 268435456;
        MMessageActV2.send(context, args);
        if (rVar != null) {
            df0.a.a(rVar);
        }
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        NewSDKInvokeProcess$NewSdkInvokeBackData newSDKInvokeProcess$NewSdkInvokeBackData = (NewSDKInvokeProcess$NewSdkInvokeBackData) obj;
        String str = newSDKInvokeProcess$NewSdkInvokeBackData.f80657d.f80660d;
        kotlin.jvm.internal.o.d(str);
        ma5.g gVarJ = new b(str, 3, newSDKInvokeProcess$NewSdkInvokeBackData.f80658e, null).j();
        gVarJ.b(new e0(newSDKInvokeProcess$NewSdkInvokeBackData, rVar));
        gVarJ.p(new f0(newSDKInvokeProcess$NewSdkInvokeBackData, rVar));
    }
}
