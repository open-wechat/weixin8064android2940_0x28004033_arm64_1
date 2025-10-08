package rf4;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.Map;

/* loaded from: classes10.dex */
public class a1 {

    /* renamed from: a */
    public String f344970a;

    /* renamed from: b */
    public String f344971b;

    /* renamed from: c */
    public int f344972c;

    /* renamed from: d */
    public String f344973d;

    /* renamed from: e */
    public String f344974e;

    /* renamed from: f */
    public String f344975f;

    /* renamed from: g */
    public String f344976g;

    public static a1 a() {
        return b(da.c((String) ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().i(y2.USERINFO_BALANCE_FREEZE_MESSAGE_STRING_SYNC, ""), "sysmsg", null));
    }

    public static a1 b(Map map) {
        if (map == null) {
            return null;
        }
        a1 a1Var = new a1();
        a1Var.f344970a = (String) map.get(".sysmsg.paymsg.BalanceNotice.wording");
        a1Var.f344971b = (String) map.get(".sysmsg.paymsg.BalanceNotice.wording_color");
        a1Var.f344973d = (String) map.get(".sysmsg.paymsg.BalanceNotice.bg_color");
        a1Var.f344974e = (String) map.get(".sysmsg.paymsg.BalanceNotice.route_url");
        a1Var.f344975f = (String) map.get(".sysmsg.paymsg.BalanceNotice.left_icon");
        a1Var.f344976g = (String) map.get(".sysmsg.paymsg.BalanceNotice.right_icon");
        a1Var.f344972c = x8.O((String) map.get(".sysmsg.paymsg.BalanceNotice.wording_size"), 14);
        return a1Var;
    }

    public static void c(String str) {
        ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().j(y2.USERINFO_BALANCE_FREEZE_MESSAGE_STRING_SYNC, str);
    }
}
