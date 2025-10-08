package jj;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;
import wv4.h;
import x33.i;

/* loaded from: classes.dex */
public final class e implements h {
    @Override // wv4.h
    public HashMap getParameter() throws Throwable {
        HashMap map = new HashMap();
        String strBa = ((w33.e) ((i) n0.c(i.class))).Ba("MagicAdBrandService");
        String strBa2 = ((w33.e) ((i) n0.c(i.class))).Ba("MagicAdPublicService");
        try {
            map.put("adBrandServiceVersionNumber", Integer.valueOf(new JSONObject(strBa).optInt("numberVersion")));
            map.put("adPublicServiceVersionNumber", Integer.valueOf(new JSONObject(strBa2).optInt("numberVersion")));
            m2.j("MicroMsg.UDRMagicAdOnnxFeatureService", "getParameter: " + map, null);
        } catch (Exception e16) {
            m2.n("MicroMsg.UDRMagicAdOnnxFeatureService", e16, "", new Object[0]);
        }
        return map;
    }

    @Override // wv4.h
    public String getProjectId() {
        return "ilinkres_dd118769";
    }
}
