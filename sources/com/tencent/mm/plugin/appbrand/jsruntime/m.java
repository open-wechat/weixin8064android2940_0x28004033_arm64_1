package com.tencent.mm.plugin.appbrand.jsruntime;

import com.tencent.mm.appbrand.commonjni.AppBrandJsBridgeBinding;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.u8;
import com.tencent.mm.plugin.appbrand.z8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ z f79089d;

    /* renamed from: e */
    public final /* synthetic */ String f79090e;

    /* renamed from: f */
    public final /* synthetic */ String f79091f;

    /* renamed from: g */
    public final /* synthetic */ int f79092g;

    /* renamed from: h */
    public final /* synthetic */ String f79093h;

    /* renamed from: i */
    public final /* synthetic */ n f79094i;

    public m(n nVar, z zVar, String str, String str2, int i16, String str3) {
        this.f79094i = nVar;
        this.f79089d = zVar;
        this.f79090e = str;
        this.f79091f = str2;
        this.f79092g = i16;
        this.f79093h = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        z zVar = this.f79089d;
        a0 a0Var = zVar != null ? new a0() : null;
        if (a0Var != null) {
            a0Var.f79049a = System.currentTimeMillis();
        }
        n nVar = this.f79094i;
        if (nVar.f79105e == null) {
            nVar.f79105e = new AppBrandJsBridgeBinding();
            m2.j("MicroMsg.AppBrandJ2V8Context", "nativeCreateRuntime triggered by subscribeHandler", null);
            nVar.f79105e.createRuntime(nVar.Q(), nVar.L());
        }
        AppBrandJsBridgeBinding appBrandJsBridgeBinding = nVar.f79105e;
        boolean z16 = x8.f182599a;
        String str = this.f79090e;
        if (str == null) {
            str = "";
        }
        String str2 = this.f79091f;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = this.f79093h;
        appBrandJsBridgeBinding.subscribeHandler(str, str2, this.f79092g, str3 != null ? str3 : "");
        if (a0Var != null) {
            a0Var.f79050b = System.currentTimeMillis();
            u8 u8Var = (u8) zVar;
            u8Var.getClass();
            Long lValueOf = Long.valueOf(a0Var.f79050b - a0Var.f79049a);
            t8 t8Var = u8Var.f84058b;
            m2.j("MicroMsg.AppBrandService", "injectConfig end by AddonDirectEvaluation, cost=%dms, hash=%d", lValueOf, Integer.valueOf(t8Var.hashCode()));
            z8 z8Var = new z8(null);
            t8Var.f83772J = z8Var;
            z8Var.f86933a = u8Var.f84057a;
            z8Var.f86934b = a0Var.f79049a;
            z8Var.f86935c = a0Var.f79050b;
            z8Var.f86936d = a0Var;
        }
    }
}
