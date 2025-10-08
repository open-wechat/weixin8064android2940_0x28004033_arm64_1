package v91;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import l23.e;
import l23.x;
import l23.z;
import oh5.l;
import ph5.c1;
import pk0.j;

/* loaded from: classes8.dex */
public class b extends b0 {
    @Override // l23.c0
    public String f() {
        return "postMessageToWeApp";
    }

    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        String strOptString = data.optString("bizName");
        String strOptString2 = data.optString("eventName");
        String strOptString3 = data.optString(StateEvent.Name.MESSAGE);
        m2.j("MicroMsg.MBJsApiPostMessageToWeApp", "bizName: " + strOptString + ", eventName: " + strOptString2 + ", message: " + strOptString3, null);
        boolean z16 = strOptString == null || strOptString.length() == 0;
        z zVar = x.f295370d;
        if (z16) {
            m2.e("MicroMsg.MBJsApiPostMessageToWeApp", "has no bizName", null);
            r().invoke(j(zVar, "has no bizName"));
            return;
        }
        if (strOptString2 == null || strOptString2.length() == 0) {
            m2.e("MicroMsg.MBJsApiPostMessageToWeApp", "has no eventName", null);
            r().invoke(j(zVar, "has no eventName"));
            return;
        }
        l[] lVarArr = new l[3];
        o.d(strOptString);
        lVarArr[0] = new l("bizName", strOptString);
        o.d(strOptString2);
        lVarArr[1] = new l("eventName", strOptString2);
        if (strOptString3 == null) {
            strOptString3 = "";
        }
        lVarArr[2] = new l(StateEvent.Name.MESSAGE, strOptString3);
        HashMap mapH = c1.h(lVarArr);
        e eVar = this.f295323a;
        if (eVar instanceof j) {
            o.e(eVar, "null cannot be cast to non-null type com.tencent.mm.magicbrush.plugin.scl.biz.IMagicCardStarterSclBizClass");
            ((j) eVar).h0("postMessageToWeApp", mapH, new a(this));
        } else {
            m2.e("MicroMsg.MBJsApiPostMessageToWeApp", "only support starter biz", null);
            r().invoke(j(zVar, "only support starter biz"));
        }
    }
}
