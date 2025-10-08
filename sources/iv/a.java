package iv;

import com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiShowCustomHalfScreenDialog;
import ev.r;
import ev.t;
import gv.v0;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;

/* loaded from: classes8.dex */
public final class a extends b0 {
    @Override // l23.c0
    public String f() {
        return "showCustomHalfScreenDialog";
    }

    @Override // l23.c0
    public boolean n() {
        return true;
    }

    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        String strOptString = data.optString("extra");
        v0 v0Var = (v0) this.f295323a;
        if (v0Var != null) {
            o.d(strOptString);
            t tVar = v0Var.f256342x;
            tVar.getClass();
            MagicbrushBrand$MBApiShowCustomHalfScreenDialog.Builder builderNewBuilder = MagicbrushBrand$MBApiShowCustomHalfScreenDialog.newBuilder();
            builderNewBuilder.setExtra(strOptString);
            tVar.g("showCustomHalfScreenDialog", builderNewBuilder.build().toByteArray(), new r(strOptString));
        }
        r().invoke(k());
    }
}
