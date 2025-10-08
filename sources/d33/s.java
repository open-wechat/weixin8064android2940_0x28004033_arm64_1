package d33;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.service.q4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import l23.a0;
import l23.b0;
import l23.x;
import l23.z;
import org.json.JSONArray;

/* loaded from: classes.dex */
public final class s extends b0 {
    @Override // l23.c0
    public String f() {
        return "preloadMiniProgramContacts";
    }

    @Override // l23.b0
    public void s(a0 data) {
        kotlin.jvm.internal.o.g(data, "data");
        boolean zHas = data.has("userNames");
        z zVar = x.f295370d;
        LinkedList linkedListT = null;
        if (zHas) {
            Object objOpt = data.opt("userNames");
            if (objOpt instanceof String) {
                try {
                    linkedListT = t(new JSONArray((String) objOpt));
                } catch (Exception e16) {
                    r().invoke(i(x.f295369c));
                    m2.e("MicroMsg.MBJsApiPreloadMiniProgramContacts", e16.toString(), null);
                    return;
                }
            } else if (objOpt instanceof JSONArray) {
                linkedListT = t((JSONArray) objOpt);
            }
        } else {
            r().invoke(i(zVar));
        }
        if (x8.L0(linkedListT)) {
            r().invoke(i(zVar));
        } else {
            ((q4) n0.c(q4.class)).F6(linkedListT);
            r().invoke(k());
        }
    }

    public final LinkedList t(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return new LinkedList();
        }
        LinkedList linkedList = new LinkedList();
        int length = jSONArray.length();
        for (int i16 = 0; i16 < length; i16++) {
            linkedList.add(jSONArray.optString(i16));
        }
        return linkedList;
    }
}
