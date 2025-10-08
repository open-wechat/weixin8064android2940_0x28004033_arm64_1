package l23;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkg$Info;
import com.tencent.mm.plugin.appbrand.appcache.u3;
import com.tencent.mm.plugin.appbrand.appcache.v3;
import com.tencent.mm.plugin.appbrand.appstorage.i1;
import com.tencent.mm.plugin.appbrand.appstorage.x0;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.InputStream;
import java.util.Map;

/* loaded from: classes6.dex */
public final class i0 extends x0 {

    /* renamed from: d, reason: collision with root package name */
    public final u3 f295334d;

    public i0(u3 pkg) {
        kotlin.jvm.internal.o.g(pkg, "pkg");
        this.f295334d = pkg;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public boolean accept(String str) {
        if (str == null) {
            str = "";
        }
        Map map = v3.f71598a;
        u3 u3Var = this.f295334d;
        kotlin.jvm.internal.o.g(u3Var, "<this>");
        WxaPkg$Info wxaPkg$InfoOpenReadPartialInfo = u3Var.openReadPartialInfo(str);
        i1 i1Var = i1.OK;
        return (wxaPkg$InfoOpenReadPartialInfo != null ? i1Var : i1.RET_NOT_EXISTS) == i1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 access(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        m2.j("MicroMsg.MBAssetPkgFileSystem", "access", null);
        Map map = v3.f71598a;
        u3 u3Var = this.f295334d;
        kotlin.jvm.internal.o.g(u3Var, "<this>");
        return u3Var.openReadPartialInfo(url) != null ? i1.OK : i1.RET_NOT_EXISTS;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 readFile(String url, zc1.e0 pByteBuffer) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(pByteBuffer, "pByteBuffer");
        m2.j("MicroMsg.MBAssetPkgFileSystem", "read File,url:".concat(url), null);
        return v3.c(this.f295334d, url, pByteBuffer);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public InputStream readStream(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        m2.j("MicroMsg.MBAssetPkgFileSystem", "read readStream,url:".concat(url), null);
        return this.f295334d.c(url);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 readFile(String url, long j16, long j17, zc1.e0 pByteBuffer) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(pByteBuffer, "pByteBuffer");
        m2.j("MicroMsg.MBAssetPkgFileSystem", "read File,url:" + url + ",position:" + j16 + ",length:" + j17, null);
        return v3.b(this.f295334d, url, j16, j17, pByteBuffer);
    }
}
