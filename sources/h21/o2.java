package h21;

import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;

/* loaded from: classes6.dex */
public final class o2 {
    public o2(kotlin.jvm.internal.i iVar) {
    }

    public final void a(WxUdrResource resource) throws Throwable {
        kotlin.jvm.internal.o.g(resource, "resource");
        com.tencent.mm.sdk.platformtools.m2.j("UDRBizWAGameIconInfoFeatureService", "unzipResource, resource info: %s", resource.toString());
        z7 z7VarA = z7.a(resource.getPath());
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        String str2 = resource.postPath;
        if (str2 == null) {
            return;
        }
        int iR = w6.R(w6.i(z7VarA.toString(), false), str2);
        if (iR < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("UDRBizWAGameIconInfoFeatureService", "postProcess unzip resource failed, projectId: %s, resourcePath: %s, outputPath: %s", resource.g(), resource.getPath(), str2);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("UDRBizWAGameIconInfoFeatureService", "unzip success, resource original path: %s, outputPath: %s", resource.getPath(), str2);
        }
        boolean z16 = iR >= 0;
        String path = resource.getPath();
        if (path.length() == 0) {
            return;
        }
        com.tencent.mm.sdk.platformtools.r4.H(path).putBoolean("ready", z16);
    }
}
