package l81;

import com.tencent.mm.plugin.appbrand.appstorage.k1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.util.zip.ZipInputStream;
import wk5.i0;

/* loaded from: classes6.dex */
public final class k {

    /* renamed from: a */
    public static final k f296584a = new k();

    /* renamed from: b */
    public static final oh5.g f296585b = oh5.h.a(j.f296583d);

    public final r6 a(com.tencent.mm.plugin.appbrand.jsapi.l component, String zipPath) {
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(zipPath, "zipPath");
        boolean z16 = true;
        if (!i0.w(zipPath, "wxfile://", true) && !i0.w(zipPath, "http", true)) {
            zipPath = component.getAppId() + '_' + zipPath;
        }
        byte[] bytes = zipPath.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String strG = rj.k.g(bytes);
        if (strG != null && strG.length() != 0) {
            z16 = false;
        }
        if (!z16) {
            return new r6((r6) ((oh5.n) f296585b).getValue(), strG);
        }
        m2.s("MicroMsg.AppBrand.AppBrandUnzipLogic", "getUnzipDir, unzipPathName is empty", null);
        return null;
    }

    public final r6 b(ZipInputStream zipInputStream, r6 unzipDir) {
        kotlin.jvm.internal.o.g(zipInputStream, "zipInputStream");
        kotlin.jvm.internal.o.g(unzipDir, "unzipDir");
        int iJ = k1.j(zipInputStream, unzipDir.o());
        m2.j("MicroMsg.AppBrand.AppBrandUnzipLogic", "unzip, unzipRet: " + iJ, null);
        if (iJ != 0) {
            return null;
        }
        if (h.f296578a.b(unzipDir)) {
            return unzipDir;
        }
        m2.s("MicroMsg.AppBrand.AppBrandUnzipLogic", "unzip, record fail", null);
        return null;
    }
}
