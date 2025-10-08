package n22;

import com.tencent.mm.plugin.finder.service.p3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import pp2.f5;

/* loaded from: classes.dex */
public final /* synthetic */ class c extends kotlin.jvm.internal.m implements di5.l {
    public c(Object obj) {
        super(1, obj, e.class, "handleMenuItemClick", "handleMenuItemClick(Lcom/tencent/mm/feature/location/api/POIMoreActionSheetMenuId;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        r40.o0 p06 = (r40.o0) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        e eVar = (e) this.receiver;
        eVar.getClass();
        m2.j("MicroMsg.BasicPOIMoreActionSheet", "handleMenuItemClick: " + p06, null);
        int iOrdinal = p06.ordinal();
        if (iOrdinal == 0) {
            ((f5) bv4.n0.c(f5.class)).getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("view_id", "forward_button_in_menu_in_poi_page");
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("view_clk", null, linkedHashMap, 27051);
            eVar.a("forward_friend_more_poi");
        } else if (iOrdinal == 2) {
            eVar.a("copy_more_poi");
        } else if (iOrdinal == 3) {
            ((f5) bv4.n0.c(f5.class)).getClass();
            p3 p3Var = p3.f118731a;
            p3Var.c(null, false, true, "poi_info_from_qqmap_guide", null);
            ((f5) bv4.n0.c(f5.class)).getClass();
            p3Var.c(null, true, false, "click_report_addr_in_menu_in_poi_page", new LinkedHashMap());
            eVar.a("feedback_more_poi");
        }
        return oh5.f0.f319900a;
    }
}
