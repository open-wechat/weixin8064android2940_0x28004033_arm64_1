package kv;

import com.tencent.mm.flutter.plugin.proto.d0;
import com.tencent.mm.flutter.plugin.proto.e0;
import com.tencent.mm.sdk.platformtools.m2;
import gv.u0;
import gv.v0;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import l23.x;
import oh5.f0;

/* loaded from: classes8.dex */
public final class g extends b0 {
    @Override // l23.c0
    public String f() {
        return "setTimelineWidgetStatus";
    }

    @Override // l23.c0
    public boolean n() {
        return true;
    }

    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        String strOptString = data.optString("frameSetName");
        boolean zOptBoolean = data.optBoolean("isCompete");
        f0 f0Var = null;
        m2.j("MBJsApiSetTimelineWidgetStatus", "frameSetName: " + strOptString + ", isCompete: " + zOptBoolean, null);
        v0 v0Var = (v0) this.f295323a;
        if (v0Var != null) {
            o.d(strOptString);
            f fVar = new f(this, strOptString);
            d0 d0VarJ = e0.j();
            d0VarJ.f63967d |= 1;
            d0VarJ.f63968e = strOptString;
            d0VarJ.onChanged();
            long j16 = zOptBoolean ? 1L : 0L;
            d0VarJ.f63967d |= 2;
            d0VarJ.f63969f = j16;
            d0VarJ.onChanged();
            v0Var.f256342x.g("setTimelineWidgetStatus", d0VarJ.build().toByteArray(), new u0(fVar));
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            r().invoke(j(x.f295369c, "context null"));
        }
    }
}
