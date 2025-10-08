package n22;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import pp2.f5;

/* loaded from: classes.dex */
public final /* synthetic */ class d extends kotlin.jvm.internal.m implements di5.l {
    public d(Object obj) {
        super(1, obj, e.class, "handleRecentForwardMenuItemClick", "handleRecentForwardMenuItemClick(Ljava/lang/String;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str = (String) obj;
        e eVar = (e) this.receiver;
        eVar.getClass();
        m2.j("MicroMsg.BasicPOIMoreActionSheet", "handleRecentForwardMenuItemClick: " + str, null);
        if (str != null && !kotlin.jvm.internal.o.b(str, "")) {
            HashMap map = new HashMap();
            map.put("chat_name", str);
            ((f5) bv4.n0.c(f5.class)).getClass();
            map.put("view_id", "forward_recent_user_in_menu_in_poi_page");
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("view_clk", null, map, 27051);
            eVar.a("forward_recent_more_poi");
        }
        return oh5.f0.f319900a;
    }
}
