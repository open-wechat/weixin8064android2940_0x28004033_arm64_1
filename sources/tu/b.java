package tu;

import android.graphics.Color;
import com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiPopupWindowInfo;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import mu.u;
import mu.v;
import ou.c0;

/* loaded from: classes8.dex */
public final class b extends b0 {
    @Override // l23.c0
    public String f() {
        return "showPopupWindow";
    }

    @Override // l23.c0
    public boolean n() {
        return true;
    }

    @Override // l23.b0
    public void s(a0 data) {
        int color;
        o.g(data, "data");
        boolean zOptBoolean = data.optBoolean("mask");
        try {
            color = Color.parseColor(data.optString("maskColor"));
        } catch (IllegalArgumentException unused) {
            m2.e("MicroMsg.MBJsApiShowPopupWindow", data.optString("maskColor"), null);
            color = 0;
        }
        c0 c0Var = (c0) this.f295323a;
        if (c0Var != null) {
            v vVar = c0Var.f322371x;
            vVar.getClass();
            MagicbrushBrand$MBApiPopupWindowInfo.Builder builderNewBuilder = MagicbrushBrand$MBApiPopupWindowInfo.newBuilder();
            builderNewBuilder.setMask(zOptBoolean);
            builderNewBuilder.setMaskColor(color);
            vVar.g("showPopupWindow", builderNewBuilder.build().toByteArray(), u.f306917d);
        }
        r().invoke(k());
    }
}
