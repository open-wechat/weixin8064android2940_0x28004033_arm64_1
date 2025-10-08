package go3;

import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class q2 implements wv4.h {
    public final String b(String str) {
        if (str == null) {
            return null;
        }
        com.tencent.mm.udr.e0 e0Var = (com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class);
        WxUdrResource wxUdrResourceMa = e0Var != null ? ((com.tencent.mm.udr.r0) e0Var).ma("ilinkres_0753d60a", str) : null;
        if (wxUdrResourceMa == null) {
            com.tencent.mm.sdk.platformtools.m2.j("ScanUdrResourceFeatureService", "udr resouce for " + str + " null", null);
        } else {
            if (w6.k(wxUdrResourceMa.getPath())) {
                com.tencent.mm.sdk.platformtools.m2.j("ScanUdrResourceFeatureService", "udr resouce for " + str + ", path exsit: " + wxUdrResourceMa.getPath(), null);
                return wxUdrResourceMa.getPath();
            }
            com.tencent.mm.sdk.platformtools.m2.j("ScanUdrResourceFeatureService", "udr resouce for " + str + ", path not exsit: " + wxUdrResourceMa.getPath(), null);
        }
        return null;
    }

    @Override // wv4.h
    public HashMap getParameter() {
        HashMap map = new HashMap();
        if (nt0.b2.X()) {
            map.put("OverseaUser", "1");
        } else {
            map.put("OverseaUser", "0");
        }
        com.tencent.mm.sdk.platformtools.m2.j("ScanUdrResourceFeatureService", "udr paramater: " + map, null);
        return map;
    }

    @Override // wv4.h
    public String getProjectId() {
        return "ilinkres_0753d60a";
    }
}
