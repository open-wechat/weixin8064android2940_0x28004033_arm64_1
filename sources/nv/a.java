package nv;

import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.y3;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;

/* loaded from: classes.dex */
public final class a extends b0 {
    @Override // l23.c0
    public String f() {
        return "getOldAdInfo";
    }

    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        r4 r4VarH = r4.H("__WebJsEngineLocalData__");
        o.f(r4VarH, "getMMKV(...)");
        y3 y3Var = new y3(r4VarH, 15552000L);
        String strOptString = data.optString("key");
        o.d(strOptString);
        String strS = y3Var.s(strOptString, "");
        HashMap map = new HashMap();
        map.put("value", strS);
        r().invoke(l(map));
    }
}
