package tu;

import com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiPopupWindowInfo;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import mu.q;
import mu.v;
import ou.c0;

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
        c0 c0Var = (c0) this.f295323a;
        if (c0Var != null) {
            v vVar = c0Var.f322371x;
            vVar.getClass();
            vVar.g("dismissPopupWindow", MagicbrushBrand$MBApiPopupWindowInfo.newBuilder().build().toByteArray(), q.f306913d);
        }
        r().invoke(k());
    }
}
