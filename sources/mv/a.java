package mv;

import com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiPopupWindowInfo;
import com.tencent.mm.sdk.platformtools.m2;
import ev.m;
import ev.t;
import gv.v0;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;

/* loaded from: classes8.dex */
public final class a extends b0 {
    @Override // l23.c0
    public String f() {
        return "dismissPopupWindow";
    }

    @Override // l23.c0
    public boolean n() {
        return true;
    }

    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        m2.j("MBJsApiDismissPopupWindow", "data:".concat(data.a()), null);
        v0 v0Var = (v0) this.f295323a;
        if (v0Var != null) {
            t tVar = v0Var.f256342x;
            tVar.getClass();
            tVar.g("dismissPopupWindow", MagicbrushBrand$MBApiPopupWindowInfo.newBuilder().build().toByteArray(), m.f224080d);
        }
        r().invoke(k());
    }
}
