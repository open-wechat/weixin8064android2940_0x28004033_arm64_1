package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.opensdk.channel.MMessageActV2;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.mm.opensdk.modelbiz.WXOpenBusinessView;

/* loaded from: classes9.dex */
public final class c8 implements com.tencent.mm.ipcinvoker.i<JsApiNavigateBackApplication$NavigateBackAppArgs, IPCBoolean> {
    public final boolean a(Bundle bundle, BaseResp baseResp, com.tencent.mm.pluginsdk.model.app.m mVar) {
        baseResp.toBundle(bundle);
        MMessageActV2.Args args = new MMessageActV2.Args();
        args.targetPkgName = mVar.field_packageName;
        args.bundle = bundle;
        args.flags = 268435456;
        com.tencent.mm.pluginsdk.model.app.k1.g(bundle);
        com.tencent.mm.pluginsdk.model.app.k1.h(bundle);
        return MMessageActV2.send(com.tencent.mm.sdk.platformtools.a3.f181960a, args);
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        boolean zA;
        JsApiNavigateBackApplication$NavigateBackAppArgs jsApiNavigateBackApplication$NavigateBackAppArgs = (JsApiNavigateBackApplication$NavigateBackAppArgs) obj;
        if (jsApiNavigateBackApplication$NavigateBackAppArgs == null) {
            zA = false;
        } else {
            ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
            String str = jsApiNavigateBackApplication$NavigateBackAppArgs.f74150d;
            com.tencent.mm.pluginsdk.model.app.m mVarI = com.tencent.mm.pluginsdk.model.app.w.i(str, true, true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiNavigateBackApplication", "NavigateBackAppTask appid %s", str);
            if (mVarI == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiNavigateBackApplication", "NavigateBackAppTask appinfo is null", null);
            } else {
                ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                if (!com.tencent.mm.sdk.platformtools.x8.K0(mVarI.field_packageName)) {
                    Bundle bundle = new Bundle();
                    String str2 = jsApiNavigateBackApplication$NavigateBackAppArgs.f74152f;
                    boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str2);
                    String str3 = jsApiNavigateBackApplication$NavigateBackAppArgs.f74151e;
                    if (zK0) {
                        WXLaunchMiniProgram.Resp resp = new WXLaunchMiniProgram.Resp(bundle);
                        resp.extMsg = str3;
                        resp.openId = mVarI.field_openId;
                        zA = a(bundle, resp, mVarI);
                    } else {
                        WXOpenBusinessView.Resp resp2 = new WXOpenBusinessView.Resp(bundle);
                        resp2.extMsg = str3;
                        resp2.openId = mVarI.field_openId;
                        resp2.errCode = jsApiNavigateBackApplication$NavigateBackAppArgs.f74153g;
                        resp2.businessType = str2;
                        resp2.transaction = com.tencent.mm.pluginsdk.ui.tools.e5.f181148a;
                        zA = a(bundle, resp2, mVarI);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiNavigateBackApplication", "NavigateBackAppTask packageName invalid", null);
                }
            }
            zA = false;
        }
        if (rVar != null) {
            rVar.a(new IPCBoolean(zA));
        }
    }
}
