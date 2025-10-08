package bj;

import com.tencent.mm.plugin.appbrand.appcache.h8;
import com.tencent.mm.plugin.appbrand.appcache.u3;
import com.tencent.mm.plugin.appbrand.appcache.w8;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.sdk.platformtools.m2;
import j23.t;
import l23.k0;
import oh5.f0;
import ph5.b0;
import ph5.p0;

/* loaded from: classes6.dex */
public final class i implements t {

    /* renamed from: d, reason: collision with root package name */
    public final g f16398d = new g();

    /* renamed from: e, reason: collision with root package name */
    public final w8 f16399e;

    /* renamed from: f, reason: collision with root package name */
    public final q f16400f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f16401g;

    public i() {
        k kVar = k.f16403a;
        this.f16399e = kVar.b();
        String strT = kVar.a().t("AppID", "");
        String strT2 = kVar.a().t("ModuleName", "");
        int iN = kVar.a().n("VersionType", 0);
        kotlin.jvm.internal.o.d(strT);
        kotlin.jvm.internal.o.d(strT2);
        this.f16400f = new q(strT, iN, strT2);
        this.f16401g = oh5.h.a(new h(this));
    }

    @Override // j23.t
    public String a(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // j23.t
    public t1 b() {
        return this.f16398d;
    }

    @Override // j23.t
    public String d() {
        oh5.g gVar = this.f16401g;
        Object value = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        m2.j("MagicPlayablePkgManagement", "providePackageMD5 md5:".concat((String) value), null);
        Object value2 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        return (String) value2;
    }

    @Override // j23.t
    public void f(di5.l cb6) {
        f0 f0Var;
        kotlin.jvm.internal.o.g(cb6, "cb");
        q qVar = this.f16400f;
        String str = "game.js";
        if (qVar.f16420c.length() > 0) {
            str = qVar.f16420c + "game.js";
        }
        m2.j("MagicPlayablePkgManagement", "provideEncryptedPath:" + str, null);
        u3 u3VarB = this.f16398d.b();
        if (u3VarB != null) {
            String strB = ((h8) u3VarB).b();
            kotlin.jvm.internal.o.f(strB, "getPkgPath(...)");
            cb6.invoke(b0.c(new k0(strB, str)));
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MagicPlayablePkgManagement", "provideEncryptedPath: pkg not found", null);
            cb6.invoke(p0.f327427d);
        }
    }

    @Override // j23.t
    public String g() {
        w8 w8Var = this.f16399e;
        String str = w8Var != null ? w8Var.field_appId : null;
        if (str == null) {
            str = "MagicPlayableService";
        }
        m2.j("MagicPlayablePkgManagement", "provideAppId appId:".concat(str), null);
        return str;
    }
}
