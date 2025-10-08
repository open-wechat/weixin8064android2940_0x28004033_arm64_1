package w61;

import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.mm.plugin.appbrand.appstorage.i3;
import com.tencent.mm.plugin.appbrand.jsapi.file.f2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;

/* loaded from: classes8.dex */
public final class s1 {

    /* renamed from: a */
    public static final s1 f389158a = new s1();

    public final d a(ge.n runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        d dVar = (d) runtime.Y(d.class);
        if (dVar != null) {
            return dVar;
        }
        AppBrandInitConfigLU appBrandInitConfigLUA0 = runtime.a0();
        String strA = appBrandInitConfigLUA0 != null ? rj.v.a(appBrandInitConfigLUA0.f28811x0) : null;
        if (strA == null) {
            m2.e("MicroMsg.AppBrand.SmStorageFactory", "getOrCreate, uin is null", null);
            return null;
        }
        String str = runtime.f70470m;
        if (str == null) {
            m2.e("MicroMsg.AppBrand.SmStorageFactory", "getOrCreate, appId is null", null);
            return null;
        }
        i3 i3VarC = f2.c(strA, str);
        com.tencent.mm.plugin.appbrand.appstorage.i1 i1VarMkdir = i3VarC.mkdir("wxfile://clientdata/TSMStorage", true);
        kotlin.jvm.internal.o.f(i1VarMkdir, "mkdir(...)");
        if (com.tencent.mm.plugin.appbrand.appstorage.i1.OK != i1VarMkdir && com.tencent.mm.plugin.appbrand.appstorage.i1.RET_ALREADY_EXISTS != i1VarMkdir) {
            m2.e("MicroMsg.AppBrand.SmStorageFactory", "getOrCreate, mkdir fail, ret: " + i1VarMkdir, null);
            return null;
        }
        String strI = w6.i(new r6(i3VarC.f71817d, "TSMStorage").o(), true);
        if (strI == null) {
            m2.e("MicroMsg.AppBrand.SmStorageFactory", "getOrCreate, smStorageRootPath is null", null);
            return null;
        }
        m2.j("MicroMsg.AppBrand.SmStorageFactory", "getOrCreate, uin: " + strA + ", appId: " + str + ", smStorageRootPath: " + strI, null);
        v1 v1Var = new v1(strI, str, strA, null);
        runtime.l(v1Var);
        return v1Var;
    }
}
