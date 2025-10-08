package e33;

import java.util.HashMap;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import l23.e;
import pk0.j;

/* loaded from: classes8.dex */
public final class b extends b0 {
    @Override // l23.c0
    public String f() {
        return "showMessagePopupMenu";
    }

    @Override // l23.c0
    public boolean n() {
        return true;
    }

    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        String strOptString = data.optString("frameSetId");
        int iOptInt = data.optInt("positionX");
        int iOptInt2 = data.optInt("positionY");
        o.d(strOptString);
        if (strOptString.length() == 0) {
            r().invoke(h(1, "empty frameSetId"));
            return;
        }
        e eVar = this.f295323a;
        o.e(eVar, "null cannot be cast to non-null type com.tencent.mm.magicbrush.plugin.scl.biz.IMagicCardStarterSclBizClass");
        HashMap map = new HashMap();
        map.put("framesetid", strOptString);
        map.put("posx", Integer.valueOf(iOptInt));
        map.put("posy", Integer.valueOf(iOptInt2));
        ((j) eVar).h0("showMessagePopupMenu", map, new a(this));
        r().invoke(k());
    }
}
