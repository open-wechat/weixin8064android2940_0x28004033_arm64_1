package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import org.json.JSONException;

/* loaded from: classes8.dex */
final class m1 implements com.tencent.mm.ipcinvoker.j {
    private m1() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) throws JSONException {
        com.tencent.mm.ipcinvoker.r rVar2;
        com.tencent.mm.ipcinvoker.r rVar3;
        com.tencent.mm.ipcinvoker.r rVar4;
        com.tencent.mm.ipcinvoker.r rVar5;
        AppBrandPrepareTask$PrepareParams appBrandPrepareTask$PrepareParams = (AppBrandPrepareTask$PrepareParams) obj;
        if (appBrandPrepareTask$PrepareParams == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPrepareTask", "PrepareCall invoke NULL input", null);
            if (rVar != null) {
                AppBrandPrepareTask$PrepareResult appBrandPrepareTask$PrepareResult = new AppBrandPrepareTask$PrepareResult();
                appBrandPrepareTask$PrepareResult.f79512d = o1.EVENT_PREPARE_DONE;
                appBrandPrepareTask$PrepareResult.f79514f = null;
                appBrandPrepareTask$PrepareResult.f79513e = null;
                appBrandPrepareTask$PrepareResult.f79515g = null;
                rVar.a(appBrandPrepareTask$PrepareResult);
                return;
            }
            return;
        }
        AppBrandInitConfigWC appBrandInitConfigWC = appBrandPrepareTask$PrepareParams.f79509f;
        String str = appBrandInitConfigWC.f28810x;
        String str2 = appBrandInitConfigWC.f72848d;
        int i16 = appBrandInitConfigWC.f72851g;
        int i17 = appBrandPrepareTask$PrepareParams.f79510g.f82713f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPrepareTask", "PrepareCall#invoke username[%s] appId[%s]", str, str2);
        j1 j1Var = new j1(this, rVar, str2, appBrandPrepareTask$PrepareParams, i16, str);
        x2 x2VarK = x2.k(appBrandPrepareTask$PrepareParams.f79509f.f28808w, true);
        if (x2VarK == null) {
            x2 x2Var = new x2(appBrandPrepareTask$PrepareParams.f79507d, appBrandPrepareTask$PrepareParams.f79509f, appBrandPrepareTask$PrepareParams.f79510g, appBrandPrepareTask$PrepareParams.f79511h);
            l1 l1Var = new l1(this, str, str2, rVar, x2Var, i16, i17, appBrandPrepareTask$PrepareParams);
            if (rg0.j1.i().f345513a.f345603d) {
                l1Var.b();
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPrepareTask", "prepareCall kernel startup not done yet, wait for it, username[%s] appId[%s]", str, str2);
                rg0.z1 z1Var = rg0.j1.i().f345513a;
                z1Var.a(z1Var.f345606g, l1Var);
            }
            x2VarK = x2Var;
        } else {
            AppBrandInitConfigWC appBrandInitConfigWC2 = appBrandPrepareTask$PrepareParams.f79509f;
            com.tencent.mm.plugin.appbrand.y5.b(22, str2, appBrandInitConfigWC2.L, i16, appBrandInitConfigWC2.f28816z);
            long j16 = x2VarK.f80456o;
            if (j16 > 0 && rVar != null) {
                AppBrandPrepareTask$PrepareResult appBrandPrepareTask$PrepareResult2 = new AppBrandPrepareTask$PrepareResult();
                appBrandPrepareTask$PrepareResult2.f79512d = o1.EVENT_NEED_DOWNLOAD;
                appBrandPrepareTask$PrepareResult2.f79517i = j16;
                rVar.a(appBrandPrepareTask$PrepareResult2);
            }
        }
        x2VarK.f80451h = j1Var;
        if (x2VarK.f80467t1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "setCallback, username[%s] appId[%s], invoke onFallbackBackupWxaAttrsRequested", x2VarK.f80460q, x2VarK.f80462r);
            j1Var.b();
            return;
        }
        if (x2VarK.f80469u1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "setCallback, username[%s], appId[%s], invoke notifyAppRestartOnLaunchRequested", x2VarK.f80460q, x2VarK.f80462r);
            j1Var.q();
            return;
        }
        if (x2VarK.f80452i && x2VarK.f80455n != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "[applaunch][ILaunchWxaAppInfoNotify] setResultCallback already done %s %d, errorAction=%s, sessionId:%s, instanceId:%s", x2VarK.f80462r, Integer.valueOf(x2VarK.f80464s), x2VarK.f80455n.a(1), x2VarK.f80476y, x2VarK.f80447d);
            x2VarK.i(x2VarK.f80455n);
            x2VarK.e("setCallback");
            x2VarK.c("setCallback");
        }
        if (x2VarK.f80463r1 && (rVar5 = ((j1) x2VarK.f80451h).f79813d) != null) {
            AppBrandPrepareTask$PrepareResult appBrandPrepareTask$PrepareResult3 = new AppBrandPrepareTask$PrepareResult();
            appBrandPrepareTask$PrepareResult3.f79512d = o1.EVENT_ON_SYNC_JSAPIINFO_START;
            rVar5.a(appBrandPrepareTask$PrepareResult3);
        }
        if (x2VarK.f80465s1 && (rVar4 = ((j1) x2VarK.f80451h).f79813d) != null) {
            AppBrandPrepareTask$PrepareResult appBrandPrepareTask$PrepareResult4 = new AppBrandPrepareTask$PrepareResult();
            appBrandPrepareTask$PrepareResult4.f79512d = o1.EVENT_ON_SYNC_APPID_ABTEST_INFO_START;
            rVar4.a(appBrandPrepareTask$PrepareResult4);
        }
        if (x2VarK.f80454m && x2VarK.f80451h != null && (rVar3 = ((j1) x2VarK.f80451h).f79813d) != null) {
            AppBrandPrepareTask$PrepareResult appBrandPrepareTask$PrepareResult5 = new AppBrandPrepareTask$PrepareResult();
            appBrandPrepareTask$PrepareResult5.f79516h = 100;
            appBrandPrepareTask$PrepareResult5.f79512d = o1.EVENT_DOWNLOAD_PROGRESS;
            rVar3.a(appBrandPrepareTask$PrepareResult5);
        }
        if (x2VarK.f80453l1 != null && x2VarK.f80453l1.booleanValue() && (rVar2 = ((j1) x2VarK.f80451h).f79813d) != null) {
            AppBrandPrepareTask$PrepareResult appBrandPrepareTask$PrepareResult6 = new AppBrandPrepareTask$PrepareResult();
            appBrandPrepareTask$PrepareResult6.f79512d = o1.EVENT_ON_SYNC_LAUNCH_START;
            rVar2.a(appBrandPrepareTask$PrepareResult6);
        }
        x2VarK.f();
    }
}
