package ix4;

import com.tencent.mm.repairer.config.openway.RepairerConfigChattingMoreMenuShareOpen;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.c1;
import ph5.n0;

/* loaded from: classes3.dex */
public final class f0 {

    /* renamed from: a */
    public static final f0 f274998a = new f0();

    public final String a(List list) {
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i8 i8Var = (i8) it.next();
            arrayList.add("{\"msgid\":" + i8Var.P0() + ";\"msg_type\":" + zu4.o.d(i8Var) + ";\"inner_msg_type\":" + zu4.o.a(i8Var) + ";\"send_time\":" + i8Var.getCreateTime() + '}');
        }
        return n0.e0(arrayList, "#", null, null, 0, null, null, 62, null);
    }

    public final void b(List selectItems, String reportId, String str) {
        kotlin.jvm.internal.o.g(selectItems, "selectItems");
        kotlin.jvm.internal.o.g(reportId, "reportId");
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[5];
        lVarArr[0] = new oh5.l("selected_how_many_msgs_to_forward", Integer.valueOf(selectItems.size()));
        if (str == null) {
            str = "";
        }
        lVarArr[1] = new oh5.l("chat_username", str);
        lVarArr[2] = new oh5.l("selected_msg_list", a(selectItems));
        lVarArr[3] = new oh5.l("click_btn_name", reportId);
        int i16 = bs.x.f17578h0;
        lVarArr[4] = new oh5.l("style_type", Integer.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigChattingMoreMenuShareOpen()) == 1 ? 1 : 0));
        ((kq1.a) vVar).yc("bottom_options_controls", "view_clk", c1.j(lVarArr), 35480);
    }

    public final void c(List selectItems, boolean z16) {
        kotlin.jvm.internal.o.g(selectItems, "selectItems");
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[3];
        lVarArr[0] = new oh5.l("selected_how_many_msgs_to_forward", Integer.valueOf(selectItems.size()));
        lVarArr[1] = new oh5.l("selected_msg_list", a(selectItems));
        lVarArr[2] = new oh5.l("bind_mail_type", Integer.valueOf(z16 ? 2 : 3));
        ((kq1.a) vVar).hc("multi_select_msg_add_to_mail_end", null, c1.j(lVarArr), 35480);
    }
}
