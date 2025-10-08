package h21;

import android.os.Build;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appcache.e7;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Objects;
import wq4.b17;
import wq4.t07;
import wq4.u20;
import wq4.v07;
import wq4.yf5;

/* loaded from: classes8.dex */
public class z0 extends com.tencent.mm.plugin.appbrand.networking.d {

    /* renamed from: o, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f258422o;

    /* renamed from: p, reason: collision with root package name */
    public final t07 f258423p;

    public z0(String str, String str2, boolean z16) {
        u20 u20Var = new u20();
        u20Var.f411239f = 1;
        this(str, str2, z16, null, 0, u20Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public String A() {
        String str = this.f258423p.f410375g;
        boolean z16 = x8.f182599a;
        return str == null ? "" : str;
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public String B() {
        String str = this.f258423p.f410372d;
        boolean z16 = x8.f182599a;
        return str == null ? "" : str;
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d, com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        super.v(i16, i17, str, (v07) fVar, n1Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CgiWxaAttrSync", "onCgiBack errType:%d, errCode:%d, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public ma5.g r() {
        com.tencent.mm.protobuf.f fVar = this.f258422o.f66620a.f66594a;
        if (com.tencent.mm.plugin.appbrand.networking.a.a(((t07) fVar).f410374f, ((t07) fVar).f410372d)) {
            return null;
        }
        return ma5.h.b(new y0(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public void v(int i16, int i17, String str, yf5 yf5Var, com.tencent.mm.modelbase.n1 n1Var) {
        super.v(i16, i17, str, (v07) yf5Var, n1Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CgiWxaAttrSync", "onCgiBack errType:%d, errCode:%d, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public String w() {
        String str = this.f258423p.f410374f;
        boolean z16 = x8.f182599a;
        return str == null ? "" : str;
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public u20 z() {
        return this.f258423p.f410377i;
    }

    public z0(String str, String str2, boolean z16, String str3, int i16, u20 u20Var) {
        com.tencent.mm.protobuf.g gVarF;
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        t07 t07Var = new t07();
        this.f258423p = t07Var;
        t07Var.f410372d = str;
        if (z16) {
            gVarF = null;
        } else {
            gVarF = x8.K0(str) ? com.tencent.mm.plugin.appbrand.config.p.f(str2) : p3.r1(h9.Pa().G1(str, "syncVersion"));
        }
        t07Var.f410373e = gVarF;
        t07Var.f410374f = str2;
        t07Var.f410375g = str3;
        t07Var.f410376h = i16;
        Objects.requireNonNull(u20Var);
        t07Var.f410377i = u20Var;
        t07Var.f410379n = vn.w0.m();
        t07Var.f410380o = Build.VERSION.RELEASE;
        ICommLibReader iCommLibReaderA = e7.a();
        if (iCommLibReaderA != null) {
            b17 b17Var = new b17();
            t07Var.f410378m = b17Var;
            b17Var.f395251d = iCommLibReaderA.i();
        }
        lVar.f66574a = t07Var;
        lVar.f66575b = new v07();
        lVar.f66577d = 1151;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaattr/wxaattrsync";
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f258422o = oVarA;
        k(oVarA);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CgiWxaAttrSync", "<init> hash:%d, username:%s, appId:%s, cleanUpdate:%b, instanceId:%s, scene:%d, source:%s", Integer.valueOf(hashCode()), str, str2, Boolean.valueOf(z16), str3, Integer.valueOf(i16), ht0.a.a(u20Var));
    }
}
