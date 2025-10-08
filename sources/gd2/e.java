package gd2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.vfs.r6;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import wv4.h;

/* loaded from: classes.dex */
public final class e implements h {
    @Override // wv4.h
    public HashMap getParameter() {
        HashMap map = new HashMap();
        map.put("InnerVersion", 2);
        map.put("InnerVersion_Karaoke", 2);
        return map;
    }

    @Override // wv4.h
    public String getProjectId() {
        return "ilinkres_68d95938";
    }

    @Override // wv4.h
    public void postProcess(WxUdrResource resource) throws Throwable {
        o.g(resource, "resource");
        m2.j("URDLiveKTVSoFeatureServ", "project rsp: " + resource.getPath() + " postPath: " + resource.postPath, null);
        String strO = new r6(resource.postPath, "lib_ktv_so").o();
        o.f(strO, "getAbsolutePath(...)");
        id2.e.a(resource.getPath(), strO);
    }
}
