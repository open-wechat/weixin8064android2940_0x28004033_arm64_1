package y60;

import bv4.n0;
import com.tencent.mm.pluginsdk.model.i0;
import com.tencent.mm.pluginsdk.ui.otherway.u;
import java.util.HashMap;
import lq1.v;
import oh5.l;
import ph5.c1;

/* loaded from: classes6.dex */
public final class f implements i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f430149a;

    public f(g gVar) {
        this.f430149a = gVar;
    }

    public void a(boolean z16, Object obj) {
        if (obj instanceof u) {
            l[] lVarArr = new l[4];
            lVarArr[0] = new l("popup_action_type", Integer.valueOf(z16 ? 1 : 0));
            g gVar = this.f430149a;
            u uVar = (u) obj;
            int i16 = (Integer) gVar.f430159j.get(uVar.b());
            if (i16 == null) {
                i16 = -1;
            }
            lVarArr[1] = new l("app_index", i16);
            lVarArr[2] = new l("app_name", uVar.a());
            lVarArr[3] = new l("app_type", Integer.valueOf(gVar.d(uVar)));
            HashMap mapH = c1.h(lVarArr);
            mapH.putAll(gVar.f430154e);
            ((kq1.a) ((v) n0.c(v.class))).yc("share_sheet_other_app_item_popup", "view_clk", mapH, 35480);
        }
    }

    public void b(Object obj) {
        if (obj instanceof u) {
            l[] lVarArr = new l[3];
            g gVar = this.f430149a;
            u uVar = (u) obj;
            int i16 = (Integer) gVar.f430159j.get(uVar.b());
            if (i16 == null) {
                i16 = -1;
            }
            lVarArr[0] = new l("app_index", i16);
            lVarArr[1] = new l("app_name", uVar.a());
            lVarArr[2] = new l("app_type", Integer.valueOf(gVar.d(uVar)));
            HashMap mapH = c1.h(lVarArr);
            mapH.putAll(gVar.f430154e);
            ((kq1.a) ((v) n0.c(v.class))).yc("share_sheet_other_app_item_popup", "view_exp", mapH, 35480);
        }
    }
}
