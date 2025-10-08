package com.tencent.mm.plugin.appbrand.launching.teenmode;

import android.app.Activity;
import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.ipc.u;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import di5.p;
import di5.q;
import java.util.Map;
import kotlin.jvm.internal.o;
import l44.a0;
import l44.z;
import nt0.w1;
import wk5.i0;

/* loaded from: classes8.dex */
public final class l {

    /* renamed from: a */
    public static final l f80344a = new l();

    public final void a(Context context, AppBrandInitConfigWC appBrandInitConfigWC, final q qVar) {
        if (appBrandInitConfigWC == null) {
            qVar.invoke(1, "", Boolean.FALSE);
            return;
        }
        String strS = w1.s();
        rn0.q qVar2 = new rn0.q();
        qVar2.f347435i = 33;
        qVar2.f347423f = appBrandInitConfigWC.f72849e;
        qVar2.f347499y = appBrandInitConfigWC.f72850f;
        qVar2.f347434h2 = appBrandInitConfigWC.f72848d;
        qVar2.f347430g2 = appBrandInitConfigWC.f28810x;
        qVar2.f347498x2 = appBrandInitConfigWC.L;
        qVar2.f347494w2 = appBrandInitConfigWC.f72851g;
        String str = "<fromusr>" + strS + "</fromusr><type>49</type><content>" + x8.p(rn0.q.t(qVar2, null, null)) + "</content>";
        o.f(str, "toString(...)");
        a0 a0Var = (a0) n0.c(a0.class);
        o.e(context, "null cannot be cast to non-null type android.app.Activity");
        String appId = appBrandInitConfigWC.f72848d;
        o.f(appId, "appId");
        a0Var.g2((Activity) context, 0, 1, "weapp_".concat(appId), context.getString(R.string.a5_), context.getString(R.string.a59, appBrandInitConfigWC.f72849e), str, !appBrandInitConfigWC.f(), new z(qVar) { // from class: com.tencent.mm.plugin.appbrand.launching.teenmode.AppBrandTeenModeTempAuthMgr$sam$com_tencent_mm_plugin_teenmode_api_ITeenModeService_AuthorizationReqResultCallback$0
            private final /* synthetic */ q function;

            {
                o.g(qVar, "function");
                this.function = qVar;
            }

            @Override // l44.z
            public final /* synthetic */ void onResult(int i16, String str2, boolean z16) {
                this.function.invoke(Integer.valueOf(i16), str2, Boolean.valueOf(z16));
            }
        });
    }

    public final void b(Context context, AppBrandInitConfigWC config, final p afterCheckAuthCallback) {
        o.g(config, "config");
        o.g(afterCheckAuthCallback, "afterCheckAuthCallback");
        m2.j("MicroMsg.AppBrandTeenModeTempAuthMgr", "jumpToSendAuthorizationReqUI appId:" + config.f72848d + " isMMProcess:" + a3.q() + ' ', null);
        if (a3.q() && context != null) {
            a(context, config, new AppBrandTeenModeTempAuthMgr$jumpToSendAuthorizationReqUI$1(afterCheckAuthCallback));
            return;
        }
        if (context == null) {
            context = a3.f181960a;
        }
        AppBrandTeenModeTempAuthMgr$IPCGoAuthRequest appBrandTeenModeTempAuthMgr$IPCGoAuthRequest = new AppBrandTeenModeTempAuthMgr$IPCGoAuthRequest();
        appBrandTeenModeTempAuthMgr$IPCGoAuthRequest.setInitConfig(config);
        u uVar = new u() { // from class: com.tencent.mm.plugin.appbrand.launching.teenmode.AppBrandTeenModeTempAuthMgr$jumpToSendAuthorizationReqUI$3
            @Override // com.tencent.mm.plugin.appbrand.ipc.u
            public void onReceiveResult(AppBrandTeenModeTempAuthMgr$IPCGoAuthResult appBrandTeenModeTempAuthMgr$IPCGoAuthResult) {
                String strU;
                m2.j("MicroMsg.AppBrandTeenModeTempAuthMgr", "IProcessResultReceiver got", null);
                if (appBrandTeenModeTempAuthMgr$IPCGoAuthResult == null) {
                    m2.j("MicroMsg.AppBrandTeenModeTempAuthMgr", "IProcessResultReceiver got result null", null);
                    return;
                }
                m2.j("MicroMsg.AppBrandTeenModeTempAuthMgr", "IProcessResultReceiver got bizKey:" + appBrandTeenModeTempAuthMgr$IPCGoAuthResult.getBizKey() + " canGoOn:" + appBrandTeenModeTempAuthMgr$IPCGoAuthResult.getCanGoOn(), null);
                p pVar = afterCheckAuthCallback;
                String bizKey = appBrandTeenModeTempAuthMgr$IPCGoAuthResult.getBizKey();
                String str = "";
                if (bizKey != null && (strU = i0.u(bizKey, "weapp_", "", false)) != null) {
                    str = strU;
                }
                pVar.invoke(str, Boolean.valueOf(appBrandTeenModeTempAuthMgr$IPCGoAuthResult.getCanGoOn()));
            }
        };
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(context, AppBrandProcessProxyUI.class, appBrandTeenModeTempAuthMgr$IPCGoAuthRequest, uVar, null);
    }
}
