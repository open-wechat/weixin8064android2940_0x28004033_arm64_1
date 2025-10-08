package com.tencent.mm.ui.brandservice;

import android.view.MenuItem;
import bu0.x2;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.BizPlaceTopChangeEvent;
import com.tencent.mm.modelsimple.d0;
import com.tencent.mm.modelsimple.h1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.q3;
import com.tencent.mm.ui.p3;
import com.tencent.mm.ui.tools.u0;
import lv0.b0;
import nt0.b2;
import nt0.g9;
import nt0.n8;
import s53.h0;
import tw4.e1;
import tw4.t4;
import wq4.m80;
import wq4.oh5;

/* loaded from: classes7.dex */
public class g implements t4 {

    /* renamed from: d */
    public final /* synthetic */ BrandServiceNotifyUI f186431d;

    public g(BrandServiceNotifyUI brandServiceNotifyUI) {
        this.f186431d = brandServiceNotifyUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        BrandServiceNotifyUI brandServiceNotifyUI = this.f186431d;
        if (itemId == 1) {
            d3 d3VarN = ((o3) n8.b().r()).n(brandServiceNotifyUI.f186414p, true);
            if (d3VarN == null) {
                m2.e("MicroMsg.BrandServiceConversationUI", "changed biz stick status failed, contact is null, talker = " + brandServiceNotifyUI.f186414p, null);
                return;
            }
            if (d3VarN.z2()) {
                g0.INSTANCE.c(13307, d3VarN.h1(), 1, 2, 2);
                b2.y0(brandServiceNotifyUI.f186414p, true, true);
            } else {
                g0.INSTANCE.c(13307, d3VarN.h1(), 1, 1, 2);
                b2.q0(brandServiceNotifyUI.f186414p, true, true);
            }
            BizPlaceTopChangeEvent bizPlaceTopChangeEvent = new BizPlaceTopChangeEvent();
            bizPlaceTopChangeEvent.f51352g.f214434a = d3VarN.h1();
            bizPlaceTopChangeEvent.e();
            return;
        }
        if (itemId == 2) {
            u0.b(x2.Ka().g1(brandServiceNotifyUI.f186414p), brandServiceNotifyUI, ((o3) n8.b().r()).n(brandServiceNotifyUI.f186414p, true), false, null, 2);
            return;
        }
        if (itemId != 3) {
            if (itemId != 4) {
                return;
            }
            p3.b(brandServiceNotifyUI, new f(this));
            return;
        }
        String str = brandServiceNotifyUI.f186414p;
        if (x8.K0(str)) {
            m2.e("MicroMsg.BrandServiceConversationUI", "Delete Conversation and messages fail because username is null or nil.", null);
            return;
        }
        i8 i8VarR7 = ((k8) n8.b().v()).r7(str);
        m80 m80Var = new m80();
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = str == null ? "" : str;
        oh5Var.f406578e = true;
        m80Var.f404751d = oh5Var;
        m80Var.f404753f = i8VarR7.P0();
        ((b0) n8.b().x()).f(new h0(8, m80Var));
        brandServiceNotifyUI.f186420v = false;
        g9.h(str, new e(brandServiceNotifyUI, e1.P(brandServiceNotifyUI, brandServiceNotifyUI.getString(R.string.yv), brandServiceNotifyUI.getString(R.string.zq), true, true, new d(brandServiceNotifyUI))));
        ((o90.e) ((p90.j) n0.c(p90.j.class))).getClass();
        h1.L(str, 15);
        d3 d3VarN2 = ((o3) n8.b().r()).n(str, true);
        com.tencent.mm.storage.p3 p3VarP = ((q3) n8.b().s()).p(str);
        ((q3) n8.b().s()).k(str);
        if (d3VarN2 != null && !x8.K0(d3VarN2.h1())) {
            d3VarN2.setType(d3VarN2.getType() & (-2049));
            ((o3) n8.b().r()).o0(str, d3VarN2);
        }
        if (p3VarP != null) {
            if (p3VarP.g2(4194304) || (d3VarN2 != null && d3VarN2.o2() && !d3VarN2.u2() && p3VarP.F0() < x2.hb())) {
                n8.e().g(new d0(str, null));
            }
        }
    }
}
