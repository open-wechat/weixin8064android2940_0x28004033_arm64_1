package n33;

import bv4.n0;
import com.tencent.mm.plugin.magicbrush.n5;
import com.tencent.mm.plugin.magicbrush.o4;
import com.tencent.mm.plugin.magicbrush.x3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import l23.x;

/* loaded from: classes8.dex */
public final class b extends b0 {
    @Override // l23.c0
    public String f() {
        return "stopListenToEvent";
    }

    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        String strOptString = data.optString("eventName");
        m2.j("MBJsApiStopListenToEvent", "eventName:" + strOptString, null);
        try {
            o.d(strOptString);
            ((n5) ((x3) n0.c(x3.class))).ga(e().f302069a, o4.valueOf(strOptString));
            r().invoke(k());
        } catch (IllegalArgumentException unused) {
            m2.e("MBJsApiStopListenToEvent", "eventName error", null);
            r().invoke(i(x.f295370d));
        }
    }
}
