package j00;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.finder.live.viewmodel.q9;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.MiniAppInfo;
import dz0.d2;
import dz0.pa;
import h21.e3;
import j11.w0;
import java.net.URLDecoder;
import m00.h0;
import md2.j4;
import qb2.ge;
import s00.x0;
import wq4.al2;
import wq4.hj0;
import wq4.ln2;
import wq4.yw3;

@cv4.b
/* loaded from: classes3.dex */
public final class m extends w implements h0 {
    public void aa(Context context, ln2 shopWindow, String sceneNote, Boolean bool) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(shopWindow, "shopWindow");
        kotlin.jvm.internal.o.g(sceneNote, "sceneNote");
        d2 d2Var = (d2) ((pa) n0.c(pa.class));
        d2Var.getClass();
        w0 w0Var = new w0();
        w0Var.f275952b = shopWindow.getString(4);
        w0Var.f275960f = shopWindow.getString(5);
        w0Var.f275950a = shopWindow.getString(6);
        w0Var.f275967k = bool != null ? bool.booleanValue() ? 1008 : 1007 : 1176;
        w0Var.f275968l = sceneNote;
        j4 j4Var = j4.f304079a;
        w0Var.f275954c = j4Var.x();
        e3 e3Var = e3.POPUP;
        w0Var.R = e3Var;
        w0Var.S = e3Var;
        if (shopWindow.getInteger(35) != 0) {
            ge geVar = new ge();
            String string = shopWindow.getString(7);
            if (string == null) {
                string = "";
            }
            geVar.f334414v = string;
            w0Var.f275965i = geVar;
            x0 x0Var = (x0) n0.c(x0.class);
            String string2 = shopWindow.getString(15);
            ((v4) x0Var).gc(string2 != null ? string2 : "", w0Var);
            ((oc) ((b5) n0.c(b5.class))).Ia(context, w0Var);
            return;
        }
        FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
        finderJumpInfo.setJumpinfo_type(6);
        yw3 yw3Var = new yw3();
        yw3Var.set(0, shopWindow.getString(8));
        yw3Var.set(1, shopWindow.getString(9));
        yw3Var.set(2, URLDecoder.decode(shopWindow.getString(7), rv.f32703b));
        finderJumpInfo.setLite_app_info(yw3Var);
        MiniAppInfo miniAppInfo = new MiniAppInfo();
        miniAppInfo.setApp_id(shopWindow.getString(4));
        miniAppInfo.setPath(shopWindow.getString(5));
        miniAppInfo.setAppusername(shopWindow.getString(6));
        miniAppInfo.setVersion_type(j4Var.x());
        finderJumpInfo.setMini_app_info(miniAppInfo);
        x0 x0Var2 = (x0) n0.c(x0.class);
        String string3 = shopWindow.getString(15);
        String str = string3 != null ? string3 : "";
        ((v4) x0Var2).getClass();
        q9.f110896h.b(str, finderJumpInfo);
        pa.Y6(d2Var, context, finderJumpInfo, w0Var, 0, null, 24, null);
    }

    public void da(al2 al2Var, int i16, hj0 extStats) {
        kotlin.jvm.internal.o.g(extStats, "extStats");
        ((d2) ((pa) n0.c(pa.class))).yc(al2Var, i16, extStats);
    }
}
