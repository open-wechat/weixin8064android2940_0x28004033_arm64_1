package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage;

import android.text.TextUtils;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.luggage.sdk.processes.main.LuggageRegisterTask;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainerWC;
import com.tencent.mm.plugin.appbrand.MiniProgramNavigationBackResult;
import com.tencent.mm.plugin.appbrand.appcache.AssetReader;
import com.tencent.mm.plugin.appbrand.appcache.h7;
import com.tencent.mm.plugin.appbrand.appcache.p7;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.backgroundfetch.r0;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.ipc.MMToClientEvent;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.ui.ka;
import com.tencent.mm.plugin.appbrand.ui.tc;
import com.tencent.mm.plugin.appbrand.w6;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class t extends k6 {
    public static final /* synthetic */ int Z2 = 0;
    public volatile d X2;
    public s Y2;

    public t(AppBrandRuntimeContainerWC appBrandRuntimeContainerWC) {
        super(appBrandRuntimeContainerWC);
    }

    @Override // com.tencent.mm.plugin.appbrand.k6, ge.n, com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public da1.g B() {
        return new da1.e();
    }

    @Override // com.tencent.mm.plugin.appbrand.k6, com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public g3 C() {
        return new k(this);
    }

    @Override // com.tencent.mm.plugin.appbrand.k6, ge.n, com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void C0() {
        je.g.b("clearDuplicatedInstanceOnAppCreate", new w6(this));
        v2();
        com.tencent.mm.plugin.appbrand.report.quality.c.i(this);
        i iVar = i.f80692d;
        W0(kb1.x.class, iVar);
        W0(a41.c.class, iVar);
        V0(new q(this));
        if ("1".equals(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_wxa_appbrand_functional_use_real_comm_lib, "1", true)) && h7.f71175c) {
            ICommLibReader iCommLibReaderB = p7.b();
            if (iCommLibReaderB == null) {
                iCommLibReaderB = AssetReader.f71010m;
            }
            Z1(iCommLibReaderB);
            d(iCommLibReaderB);
        } else {
            AssetReader assetReader = AssetReader.f71010m;
            Z1(assetReader);
            d(assetReader);
        }
        new LuggageRegisterTask(this).d();
        U().setRequestedOrientation(1);
        x91.a.a(this.f70470m);
        Map map = com.tencent.mm.plugin.appbrand.media.record.h.f80873a;
        String str = this.f70470m;
        com.tencent.mm.plugin.appbrand.jsapi.h5_interact.a aVar = new com.tencent.mm.plugin.appbrand.jsapi.h5_interact.a();
        MMToClientEvent.x(str, aVar);
        this.M.a(new com.tencent.mm.plugin.appbrand.jsapi.h5_interact.b(aVar));
        r0.x(this);
    }

    @Override // com.tencent.mm.plugin.appbrand.k6, com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public t8 E() {
        return new f();
    }

    @Override // com.tencent.mm.plugin.appbrand.k6
    /* renamed from: L2 */
    public final n g2() {
        return (n) super.g2();
    }

    @Override // com.tencent.mm.plugin.appbrand.k6, ge.n, com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void N0() {
        d dVar = this.X2;
        AppBrandInitConfigWC appBrandInitConfigWCA0 = a0();
        String invokeData = !TextUtils.isEmpty(appBrandInitConfigWCA0.S) ? appBrandInitConfigWCA0.S : appBrandInitConfigWCA0.D.f72904q;
        boolean z16 = !TextUtils.isEmpty(a0().S);
        dVar.getClass();
        kotlin.jvm.internal.o.g(invokeData, "invokeData");
        t tVar = dVar.f80679a;
        w m0Var = tVar.a0().f28797l1 != null ? new m0(tVar) : z16 ? new l0(tVar) : new b0(tVar);
        dVar.f80680b = m0Var;
        m0Var.a(invokeData);
    }

    @Override // com.tencent.mm.plugin.appbrand.k6, ge.n, com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public void O0(AppBrandInitConfig appBrandInitConfig, Object obj) {
        super.O0(appBrandInitConfig, obj);
        s sVar = this.Y2;
        if (sVar != null) {
            com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi.n nVar = (com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi.n) sVar;
            nVar.getClass();
            MiniProgramNavigationBackResult miniProgramNavigationBackResult = obj instanceof MiniProgramNavigationBackResult ? (MiniProgramNavigationBackResult) obj : null;
            m2.j("MicroMsg.AppBrand.FunctionalJsApiNavigateToMiniProgram", "onReceiveReturnData navigateToAppId:" + appBrandInitConfig.f72848d + " result:" + miniProgramNavigationBackResult, null);
            HashMap map = new HashMap();
            if ((miniProgramNavigationBackResult != null ? miniProgramNavigationBackResult.f70547e : null) != null) {
                map.put(WxaLiteAppInfo.KEY_EXTRA_DATA, miniProgramNavigationBackResult.f70547e);
            }
            if ((miniProgramNavigationBackResult != null ? miniProgramNavigationBackResult.f70548f : null) != null) {
                map.put("privateExtraData", miniProgramNavigationBackResult.f70548f);
            }
            nVar.f80721a.a(nVar.f80722b, nVar.f80723c.r("ok", map));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.k6
    public t31.b j2() {
        return t31.b.f360378a;
    }

    @Override // com.tencent.mm.plugin.appbrand.k6, com.tencent.mm.plugin.appbrand.AppBrandRuntime
    public tc y() {
        return new ka(this.f70463d);
    }
}
