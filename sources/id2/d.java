package id2;

import com.tencent.cso.CsoLoader;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import oh5.f0;
import oh5.l;
import vn.w0;

/* loaded from: classes8.dex */
public abstract class d {

    /* renamed from: a */
    public final String f269350a = g();

    /* JADX WARN: Removed duplicated region for block: B:44:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id2.d.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final int b(WxUdrResource wxUdrResource) {
        List<Map> list;
        if (wxUdrResource != null && (list = wxUdrResource.f184896y) != null) {
            for (Map map : list) {
                if (map.containsKey(c())) {
                    return x8.D1((String) map.get(c()), 0);
                }
            }
        }
        return 0;
    }

    public abstract String c();

    public abstract int d();

    public abstract String e();

    public final String f(String unZipPath, String folder, String file) {
        o.g(unZipPath, "unZipPath");
        o.g(folder, "folder");
        o.g(file, "file");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(unZipPath);
        sb6.append('/');
        sb6.append(folder);
        sb6.append('/');
        sb6.append(w0.q() ? "arm64-v8a" : "armeabi-v7a");
        sb6.append('/');
        sb6.append(file);
        return sb6.toString();
    }

    public abstract String g();

    public final boolean h(String path) {
        o.g(path, "path");
        r6 r6Var = new r6(z7.a(path));
        return r6Var.x() && r6Var.m() && r6Var.z() > 0;
    }

    public abstract boolean i(WxUdrResource wxUdrResource);

    public final b j(WxUdrResource wxUdrResource) throws Throwable {
        String str = wxUdrResource.postPath;
        if (str == null || str.length() == 0) {
            return new b(false, "postPath empty");
        }
        String str2 = wxUdrResource.postPath + "/lib_ktv_so";
        boolean zI = i(wxUdrResource);
        String str3 = this.f269350a;
        if (zI) {
            m2.j(str3, "loadResource file exit, unZipPath: " + str2, null);
            return l(wxUdrResource);
        }
        m2.j(str3, "loadResource secondUnZip", null);
        e.a(wxUdrResource.getPath(), str2);
        if (!i(wxUdrResource)) {
            return new b(false, "unZipFail_".concat(str2));
        }
        m2.j(str3, "loadResource file second exit, unZipPath: ".concat(str2), null);
        return l(wxUdrResource);
    }

    public final l k(String soFilePath) {
        String str = this.f269350a;
        o.g(soFilePath, "soFilePath");
        try {
            m2.j(str, "loadSo soPathDir: ".concat(soFilePath), null);
            CsoLoader csoLoader = CsoLoader.f27464a;
            CsoLoader.h(soFilePath);
            return new l(Boolean.TRUE, "");
        } catch (Throwable th6) {
            String message = th6.getMessage();
            String str2 = message != null ? message : "";
            m2.e(str, "loadSoError: " + f0.f319900a, null);
            return new l(Boolean.FALSE, str2);
        }
    }

    public abstract b l(WxUdrResource wxUdrResource);
}
