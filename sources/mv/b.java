package mv;

import android.graphics.Color;
import com.tencent.mm.flutter.plugin.proto.MagicbrushBrand$MBApiPopupWindowInfo;
import com.tencent.mm.sdk.platformtools.m2;
import ev.s;
import ev.t;
import gv.v0;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;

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
        v0 v0Var = (v0) this.f295323a;
        if (v0Var != null) {
            t tVar = v0Var.f256342x;
            tVar.getClass();
            MagicbrushBrand$MBApiPopupWindowInfo.Builder builderNewBuilder = MagicbrushBrand$MBApiPopupWindowInfo.newBuilder();
            builderNewBuilder.setMask(zOptBoolean);
            builderNewBuilder.setMaskColor(color);
            tVar.g("showPopupWindow", builderNewBuilder.build().toByteArray(), s.f224085d);
        }
        r().invoke(k());
    }
}
