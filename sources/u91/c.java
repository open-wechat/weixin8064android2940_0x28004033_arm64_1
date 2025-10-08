package u91;

import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import l23.x;
import org.json.JSONObject;
import t91.i;
import t91.x0;
import t91.z;
import ym5.l;

/* loaded from: classes8.dex */
public final class c extends b0 {
    @Override // l23.c0
    public String f() {
        return "postMessageToMiniprogram";
    }

    @Override // l23.b0
    public void s(a0 data) {
        i iVar;
        c0 c0Var;
        o.g(data, "data");
        x0 x0Var = (x0) this.f295323a;
        if (x0Var == null || (iVar = x0Var.f362721x) == null) {
            r().invoke(i(x.f295369c));
            return;
        }
        String strOptString = data.optString("appId");
        if (strOptString == null || strOptString.length() == 0) {
            r().invoke(i(x.f295370d));
            return;
        }
        String strOptString2 = data.optString(StateEvent.Name.MESSAGE);
        z zVar = (z) iVar;
        if (l.c(zVar.f362726a.f70470m, strOptString) && (c0Var = (c0) zVar.f362726a.f70473p) != null) {
            JSONObject jSONObject = new JSONObject();
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            c0Var.e("onMessageFromMagicBrushFrame", jSONObject.put(StateEvent.Name.MESSAGE, strOptString2).put("biz", zVar.f362727b).toString(), 0);
        }
        r().invoke(k());
    }
}
