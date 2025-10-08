package com.tencent.mm.plugin.address.ui;

import android.view.MenuItem;
import java.util.HashMap;
import tw4.t4;

/* loaded from: classes10.dex */
public class x2 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ y2 f70271d;

    public x2(y2 y2Var) {
        this.f70271d = y2Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        HashMap map = new HashMap();
        y2 y2Var = this.f70271d;
        map.put("enter_scene_address", Integer.valueOf(y2Var.f70277f.f70135w));
        map.put("page_state", Integer.valueOf(y2Var.f70277f.f70137y ? 2 : 1));
        map.put("oper_enter_type", 2);
        if (menuItem.getItemId() == 3) {
            y2Var.f70277f.f70126n.b(new o01.p(y2Var.f70275d.f332028d), true);
            y2Var.f70275d = null;
            map.put("is_final_ack", 0);
        } else {
            map.put("is_final_ack", 1);
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).qc(50135, "delete_address", map, 33328);
    }
}
