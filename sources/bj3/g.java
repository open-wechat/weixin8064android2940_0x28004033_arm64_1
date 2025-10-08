package bj3;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.udr.e0;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import kotlin.jvm.internal.o;
import zv4.u;

/* loaded from: classes6.dex */
public final class g implements wv4.h {
    @Override // wv4.h
    public boolean addToPeriod() {
        return true;
    }

    @Override // wv4.h
    public String getProjectId() {
        return "ilinkres_806b4baf";
    }

    @Override // wv4.h
    public void postProcess(WxUdrResource resource) {
        String strB;
        o.g(resource, "resource");
        m2.j("UDRSecondCutPromotionItems", "resource info: %s", resource.toString());
        z7 z7VarA = z7.a(resource.getPath());
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        if (((e0) n0.c(e0.class)) == null || (strB = u.f447749a.b(resource)) == null) {
            return;
        }
        if (w6.R(w6.i(z7VarA.toString(), false), strB) < 0) {
            m2.e("UDRSecondCutPromotionItems", "postProcess unzip resource failed, projectId: %s, resourcePath: %s, outputPath: %s", resource.g(), resource.getPath(), strB);
        } else {
            m2.j("UDRSecondCutPromotionItems", "unzip success, resource original path: %s, outputPath: %s", resource.getPath(), strB);
        }
    }
}
