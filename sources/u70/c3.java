package u70;

import com.tencent.mm.repairer.config.remark.RepairerConfigRecommendRemarkEnable;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class c3 implements wv4.h {
    @Override // wv4.h
    public boolean addToPeriod() {
        return true;
    }

    public final String b(String postPath, String name) {
        kotlin.jvm.internal.o.g(postPath, "postPath");
        kotlin.jvm.internal.o.g(name, "name");
        r6 r6Var = new r6(postPath, name);
        if (r6Var.m()) {
            return r6Var.o();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemarkUdrConfig", name + " does not exist at " + r6Var.o(), null);
        return null;
    }

    @Override // wv4.h
    public HashMap getParameter() {
        HashMap map = new HashMap();
        map.put("RecommendRemarkEnable", Integer.valueOf(qy1.d.g().c(new RepairerConfigRecommendRemarkEnable()) != 1 ? 0 : 1));
        return map;
    }

    @Override // wv4.h
    public String getProjectId() {
        return "ilinkres_0f34f0cc";
    }

    @Override // wv4.h
    public void postProcess(WxUdrResource resource) throws Throwable {
        kotlin.jvm.internal.o.g(resource, "resource");
        String str = resource.postPath;
        if (str != null) {
            String path = resource.getPath();
            if (!(path.length() == 0)) {
                if (!(str.length() == 0)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemarkUdrConfig", "checkAndUnzip zipFilePath:" + path + " unzipFolder: " + str, null);
                    if ((path.length() == 0) || !w6.k(path)) {
                        return;
                    }
                    String strConcat = str.concat("_temp");
                    w6.f(strConcat);
                    w6.f(str);
                    w6.v(strConcat);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemarkUdrConfig", "unZip result unzipStatus: " + w6.R(path, strConcat) + " moveDirStatus: " + w6.w(strConcat, str), null);
                    return;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemarkUdrConfig", "unZip fail path empty, zipFilePath: " + path + " unzipFolder: " + str, null);
        }
    }
}
