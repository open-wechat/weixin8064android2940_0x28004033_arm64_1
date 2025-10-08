package u91;

import android.content.Context;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import l23.e;
import l23.z;
import t91.x0;

/* loaded from: classes8.dex */
public final class b extends b0 {
    @Override // l23.c0
    public String f() {
        return "createMagicBrushFrameSetRoot";
    }

    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        if (!data.has(ConstantsKinda.INTENT_LITEAPP_PATH)) {
            r().invoke(i(new z(1, "fail")));
            return;
        }
        String strOptString = data.optString(ConstantsKinda.INTENT_LITEAPP_PATH, oa.b.INDEX);
        String strOptString2 = data.optString("query", "");
        boolean zOptBoolean = data.optBoolean("useClientClick", false);
        e eVar = this.f295323a;
        o.e(eVar, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.magicbrush_frame.mb_host.MagicSclMBFrameBiz");
        x0 x0Var = (x0) eVar;
        o.d(strOptString);
        o.d(strOptString2);
        m2.j(x0Var.A, "createFrameSetRoot: " + x0Var.B, null);
        if (x0Var.B == null) {
            Context context = a3.f181960a;
            o.f(context, "getContext(...)");
            x0Var.B = x0Var.G(x0Var, context, "MagicWeAppMagicBrushFrame", strOptString, strOptString2, zOptBoolean);
        }
        r().invoke(k());
    }
}
