package pu;

import com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiShowCustomHalfScreenDialog;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import mu.t;
import mu.v;
import ou.c0;

/* loaded from: classes8.dex */
public final class a extends b0 {
    @Override // l23.c0
    public String f() {
        return "showCustomHalfScreenDialog";
    }

    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        String strOptString = data.optString("extra");
        c0 c0Var = (c0) this.f295323a;
        if (c0Var != null) {
            o.d(strOptString);
            v vVar = c0Var.f322371x;
            vVar.getClass();
            MagicbrushBrand$MBApiShowCustomHalfScreenDialog.Builder builderNewBuilder = MagicbrushBrand$MBApiShowCustomHalfScreenDialog.newBuilder();
            builderNewBuilder.setExtra(strOptString);
            vVar.g("showCustomHalfScreenDialog", builderNewBuilder.build().toByteArray(), new t(strOptString));
        }
        r().invoke(k());
    }
}
