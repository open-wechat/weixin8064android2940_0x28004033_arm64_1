package com.tencent.mm.plugin.appbrand.jsruntime;

import android.content.Context;
import com.eclipsesource.mmv8.MultiContextV8;
import com.eclipsesource.mmv8.V8;
import com.tencent.mm.appbrand.v8.IJSRuntime$Config;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import fk.r3;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public abstract class n0 {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean[] f79106a = {false};

    public static t a(Context context, int i16, boolean z16, String str, boolean z17, byte[] bArr, String str2, boolean z18, int i17, boolean z19, boolean z26, boolean z27, int i18, com.tencent.mm.plugin.appbrand.jsapi.m mVar, fk.o oVar) {
        b();
        IJSRuntime$Config iJSRuntime$Config = new IJSRuntime$Config();
        iJSRuntime$Config.f51290a = str;
        iJSRuntime$Config.f51291b = str2;
        iJSRuntime$Config.f51292c = z18;
        iJSRuntime$Config.f51293d = bArr;
        iJSRuntime$Config.f51294e = i17;
        iJSRuntime$Config.f51295f = "1";
        iJSRuntime$Config.f51296g = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_appbrand_jsbridge_function_direct_evaluate, true);
        iJSRuntime$Config.f51297h = z27;
        iJSRuntime$Config.f51298i = z19;
        iJSRuntime$Config.f51299j = z26;
        iJSRuntime$Config.f51303n = new WeakReference(mVar);
        iJSRuntime$Config.f51302m = z17;
        iJSRuntime$Config.f51301l = i18;
        iJSRuntime$Config.f51306q = oVar;
        o0 o0Var = new o0(iJSRuntime$Config);
        int iN = r4.I("MicroMsg.AppBrandJsRuntimeFactory", 2, null).n("V8MinimalCodeLength", 1024);
        fk.a aVar = (fk.a) o0Var.f79053f;
        aVar.getClass();
        nh5.a.g(null, iN >= 0);
        aVar.f229933r = iN;
        MultiContextV8 multiContextV8 = aVar.f229916a;
        if (multiContextV8 != null) {
            multiContextV8.setMinimalCodeLength(iN);
        }
        if (o0Var instanceof g) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(434L, 5L, 1L, false);
            m2.j("MicroMsg.AppBrandJsRuntimeFactory", "Using AppBrandJ2V8BasedJsEngine", null);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(434L, 6L, 1L, false);
            m2.j("MicroMsg.AppBrandJsRuntimeFactory", "Using AppBrandNodeJSBasedJsEngine", null);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(434L, 0L, 1L, false);
        return o0Var;
    }

    public static void b() {
        boolean z16;
        boolean[] zArr = f79106a;
        if (zArr[0]) {
            z16 = true;
        } else {
            synchronized (zArr) {
                z16 = zArr[0];
            }
        }
        if (z16) {
            return;
        }
        String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_v8_init_flag_v8_98, "--min_semi_space_size=4 --max_semi_space_size=8 --wasm_lazy_compilation", true);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        String str2 = "--verify_snapshot_checksum";
        if (!x8.K0(strFa)) {
            str2 = strFa + " --verify_snapshot_checksum";
        }
        if (f2.f79071a.b()) {
            str2 = str2 + " " + f2.f79073c;
        }
        m2.j("MicroMsg.AppBrandJsRuntimeFactory", "set v8 flag:%s", str2);
        V8.setFlags(str2);
        zArr[0] = true;
        r3.f230102c = new m0();
    }

    public static void c(int i16) {
        if (i16 >= 0) {
            r4.I("MicroMsg.AppBrandJsRuntimeFactory", 2, null).x("V8MinimalCodeLength", i16);
        }
    }
}
