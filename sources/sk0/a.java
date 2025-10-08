package sk0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import l23.x;
import l23.z;
import org.json.JSONException;
import pk0.c0;
import pk0.i;

/* loaded from: classes8.dex */
public class a extends b0 {
    @Override // l23.c0
    public String f() {
        return "createFrameSetRoot";
    }

    @Override // l23.b0
    public void s(a0 data) throws JSONException {
        o.g(data, "data");
        String strOptString = data.optString("bizName");
        String strOptString2 = data.optString("frameSetRootPath");
        String strOptString3 = data.optString("query");
        if (strOptString3 == null) {
            strOptString3 = "";
        }
        String str = strOptString3;
        m2.j("MicroMsg.MBJsApiCreateFrameSetRoot", "createFrameSetRoot bizName: " + strOptString + ", path: " + strOptString2, null);
        boolean z16 = true;
        boolean z17 = strOptString == null || strOptString.length() == 0;
        z zVar = x.f295370d;
        if (z17) {
            r().invoke(j(zVar, "bizName is null"));
            return;
        }
        if (strOptString2 != null && strOptString2.length() != 0) {
            z16 = false;
        }
        if (z16) {
            r().invoke(j(zVar, "frameSetRootPath is null"));
            return;
        }
        if (!(this.f295323a instanceof i)) {
            m2.e("MicroMsg.MBJsApiCreateFrameSetRoot", "only support starter biz", null);
            r().invoke(j(zVar, "only support starter biz"));
            return;
        }
        o.d(strOptString2);
        qk0.d dVar = new qk0.d(strOptString2, str, 0, 0, 12, null);
        Object obj = this.f295323a;
        o.e(obj, "null cannot be cast to non-null type com.tencent.mm.magicbrush.plugin.scl.biz.IMagicCardStarterSclBiz");
        ((c0) ((i) obj)).l0(dVar, false);
        m2.j("MicroMsg.MBJsApiCreateFrameSetRoot", "createFrameSetRoot frameSetRootPath: ".concat(strOptString2), null);
        r().invoke(k());
    }
}
