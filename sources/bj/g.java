package bj;

import com.tencent.mm.plugin.appbrand.appcache.h8;
import com.tencent.mm.plugin.appbrand.appcache.u3;
import com.tencent.mm.plugin.appbrand.appcache.v3;
import com.tencent.mm.plugin.appbrand.appcache.w8;
import com.tencent.mm.plugin.appbrand.appstorage.i1;
import com.tencent.mm.plugin.appbrand.appstorage.x0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import zc1.e0;

/* loaded from: classes6.dex */
public final class g extends x0 {

    /* renamed from: d */
    public u3 f16396d;

    public final u3 b() {
        w8 w8VarB = k.f16403a.b();
        if (w8VarB == null) {
            m2.j("MagicPlayablePackageManager", "record null", null);
            return null;
        }
        String str = w8VarB.field_pkgPath;
        m2.j("MagicPlayablePackageManager", "pkgPath:" + str, null);
        if (!w6.k(str)) {
            return null;
        }
        h8 h8Var = new h8(str);
        h8Var.a();
        this.f16396d = h8Var;
        return h8Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 readFile(String url, e0 pByteBuffer) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(pByteBuffer, "pByteBuffer");
        u3 u3Var = this.f16396d;
        return u3Var != null ? v3.c(u3Var, url, pByteBuffer) : i1.RET_NOT_EXISTS;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 readFile(String url, long j16, long j17, e0 pByteBuffer) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(pByteBuffer, "pByteBuffer");
        u3 u3Var = this.f16396d;
        return u3Var != null ? v3.b(u3Var, url, j16, j17, pByteBuffer) : i1.RET_NOT_EXISTS;
    }
}
