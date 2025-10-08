package f91;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appcache.e7;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.launching.e9;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;
import wq4.b17;
import wq4.kv3;
import wq4.lv3;
import wq4.u20;
import wq4.wz6;

/* loaded from: classes8.dex */
public final class n extends com.tencent.mm.modelbase.i {

    /* renamed from: m */
    public final String f227475m;

    /* renamed from: n */
    public final String f227476n;

    public n(String str, String str2) {
        this.f227475m = str;
        this.f227476n = str2;
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) throws Throwable {
        lv3 lv3Var = (lv3) fVar;
        m2.j("MicroMsg.AppBrand.CgiPrefetchLaunchWxaApp", "onCgiBack, instance[" + hashCode() + "] errType[" + i16 + "] errCode[" + i17 + "] errMsg[" + str + "], accHasReady[" + j1.a() + ']', null);
        if (j1.a()) {
            String str2 = lv3Var != null ? lv3Var.f404435m : null;
            if (!(str2 == null || str2.length() == 0) && ha1.a.a(i16, i17, lv3Var)) {
                e9 e9VarCa = h9.Ca();
                kotlin.jvm.internal.o.d(lv3Var);
                String str3 = lv3Var.f404435m;
                kotlin.jvm.internal.o.d(str3);
                e9VarCa.G0(str3, lv3Var);
            }
        }
    }

    @Override // com.tencent.mm.modelbase.i
    public ma5.g j() {
        String str = this.f227475m;
        if (str == null || str.length() == 0) {
            return ma5.h.b(new m(this));
        }
        StringBuilder sb6 = new StringBuilder("run() with username[");
        sb6.append(str);
        sb6.append("] enterPath[");
        String str2 = this.f227476n;
        sb6.append(str2);
        sb6.append("] instance[");
        sb6.append(hashCode());
        sb6.append(']');
        m2.j("MicroMsg.AppBrand.CgiPrefetchLaunchWxaApp", sb6.toString(), null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        kv3 kv3Var = new kv3();
        kv3Var.f403491q = str;
        wz6 wz6Var = new wz6();
        wz6Var.f413873g = str2;
        kv3Var.f403482e = wz6Var;
        kv3Var.f403492r = true;
        kv3Var.f403493s = true;
        b17 b17Var = new b17();
        ICommLibReader iCommLibReaderA = e7.a();
        b17Var.f395251d = iCommLibReaderA != null ? iCommLibReaderA.i() : -1;
        kv3Var.f403485h = b17Var;
        u20 u20Var = new u20();
        u20Var.f411239f = 1;
        kv3Var.f403497w = u20Var;
        lVar.f66574a = kv3Var;
        lVar.f66577d = 1122;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaattr/launchwxaapp";
        lVar.f66575b = new lv3();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.m mVar = oVarA.f66620a;
        com.tencent.mm.protobuf.f fVar = mVar.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.LaunchWxaAppRequest");
        e91.d.L((kv3) fVar);
        com.tencent.mm.protobuf.f fVar2 = mVar.f66594a;
        kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.LaunchWxaAppRequest");
        e91.d.K((kv3) fVar2);
        k(oVarA);
        ma5.g gVarJ = super.j();
        kotlin.jvm.internal.o.d(gVarJ);
        return gVarJ;
    }
}
