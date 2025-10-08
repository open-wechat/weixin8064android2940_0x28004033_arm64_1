package com.tencent.mm.plugin.profile.ui.tab;

import android.content.Intent;
import android.content.res.Resources;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.BizPlaceTopChangeEvent;
import com.tencent.mm.plugin.profile.ui.ContactInfoUI;
import com.tencent.mm.plugin.profile.ui.newbizinfo.NewBizInfoSettingUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import tw4.t4;
import wq4.hh;
import wq4.hk;
import wq4.v15;
import wq4.wp5;
import wq4.xp5;

/* loaded from: classes7.dex */
public final class c3 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ ContactWidgetTabBizInfo f145182d;

    public c3(ContactWidgetTabBizInfo contactWidgetTabBizInfo) {
        this.f145182d = contactWidgetTabBizInfo;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        String string;
        int i17;
        hh hhVar;
        com.tencent.mm.storage.p3 p3VarP;
        int itemId = menuItem.getItemId();
        ContactWidgetTabBizInfo contactWidgetTabBizInfo = this.f145182d;
        int i18 = contactWidgetTabBizInfo.U;
        ContactInfoUI contactInfoUI = contactWidgetTabBizInfo.f145141d;
        if (itemId == i18) {
            com.tencent.mm.storage.d3 d3Var = contactWidgetTabBizInfo.f145148m;
            String strH1 = d3Var != null ? d3Var.h1() : null;
            com.tencent.mm.storage.d3 d3Var2 = contactWidgetTabBizInfo.f145148m;
            fg3.g.b(d3Var2 != null ? d3Var2.h1() : null, 800, contactWidgetTabBizInfo.f145150o, contactWidgetTabBizInfo.f145144g, contactInfoUI.getIntent());
            ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
            ex4.a aVar = new ex4.a();
            com.tencent.mm.storage.d3 d3Var3 = contactWidgetTabBizInfo.f145148m;
            strH1 = d3Var3 != null ? d3Var3.h1() : null;
            if (strH1 == null) {
                strH1 = "";
            }
            aVar.p(strH1);
            ds2.r rVar = new ds2.r();
            HashSet hashSet = rVar.f215822g;
            if (strH1 == null) {
                strH1 = "";
            }
            hashSet.add(strH1);
            rVar.f215817b = contactWidgetTabBizInfo.f145147l1;
            rVar.f215819d.f215830a = 8;
            ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da(contactInfoUI, aVar, rVar);
            return;
        }
        if (itemId == contactWidgetTabBizInfo.V) {
            Intent intent = new Intent();
            intent.setClass(contactInfoUI, NewBizInfoSettingUI.class);
            com.tencent.mm.storage.d3 d3Var4 = contactWidgetTabBizInfo.f145148m;
            intent.putExtra("Contact_User", d3Var4 != null ? d3Var4.h1() : null);
            intent.putExtra("key_start_biz_profile_setting_from_scene", 2);
            intent.putExtra("key_profile_enter_timestamp", contactWidgetTabBizInfo.f145144g);
            if (contactInfoUI.getIntent() != null) {
                intent.putExtras(contactInfoUI.getIntent());
            }
            ContactInfoUI contactInfoUI2 = contactWidgetTabBizInfo.f145141d;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(contactInfoUI2, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizInfo", "jumpToSettingUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            contactInfoUI2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(contactInfoUI2, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizInfo", "jumpToSettingUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        if (itemId == contactWidgetTabBizInfo.W) {
            com.tencent.mm.storage.d3 d3Var5 = contactWidgetTabBizInfo.f145148m;
            fg3.g.b(d3Var5 != null ? d3Var5.h1() : null, k51.f.CTRL_INDEX, contactWidgetTabBizInfo.f145150o, contactWidgetTabBizInfo.f145144g, contactInfoUI.getIntent());
            com.tencent.mm.storage.d3 d3Var6 = contactWidgetTabBizInfo.f145148m;
            nt0.g0.a(d3Var6 != null ? d3Var6.h1() : null, true);
            com.tencent.mm.storage.d3 d3Var7 = contactWidgetTabBizInfo.f145148m;
            if (d3Var7 != null && ((gu.g2) ((iu.j) bv4.n0.c(iu.j.class))).sa() && d3Var7.p2()) {
                if (((gu.g2) ((iu.j) bv4.n0.c(iu.j.class))).fa(d3Var7.h1()) && (p3VarP = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().p(d3Var7.h1())) != null && kotlin.jvm.internal.o.b("service_officialaccounts", p3VarP.Z0())) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetTabBizInfo", "dealBrandEcsPlaceTopLogic place top out brand ecs box:%s", d3Var7.h1());
                    ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().O(d3Var7.h1());
                }
            }
            BizPlaceTopChangeEvent bizPlaceTopChangeEvent = new BizPlaceTopChangeEvent();
            com.tencent.mm.storage.d3 d3Var8 = contactWidgetTabBizInfo.f145148m;
            bizPlaceTopChangeEvent.f51352g.f214434a = d3Var8 != null ? d3Var8.h1() : null;
            bizPlaceTopChangeEvent.e();
            com.tencent.mm.storage.d3 d3Var9 = contactWidgetTabBizInfo.f145148m;
            if (bu0.z.l(d3Var9 != null ? d3Var9.h1() : null)) {
                tw4.e1.S(contactInfoUI, contactInfoUI.getString(R.string.gqg));
                return;
            }
            return;
        }
        if (itemId == contactWidgetTabBizInfo.X) {
            com.tencent.mm.storage.d3 d3Var10 = contactWidgetTabBizInfo.f145148m;
            nt0.b2.y0(d3Var10 != null ? d3Var10.h1() : null, true, true);
            com.tencent.mm.storage.d3 d3Var11 = contactWidgetTabBizInfo.f145148m;
            if (d3Var11 != null && ((gu.g2) ((iu.j) bv4.n0.c(iu.j.class))).sa() && d3Var11.p2()) {
                if (((gu.g2) ((iu.j) bv4.n0.c(iu.j.class))).fa(d3Var11.h1())) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetTabBizInfo", "dealBrandEcsPlaceTopLogic un place top to brand ecs box:%s", d3Var11.h1());
                    com.tencent.mm.storage.q3 q3VarGa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
                    String strH12 = d3Var11.h1();
                    kotlin.jvm.internal.o.f(strH12, "getUsername(...)");
                    q3VarGa.R(new String[]{strH12}, "service_officialaccounts");
                }
            }
            com.tencent.mm.storage.d3 d3Var12 = contactWidgetTabBizInfo.f145148m;
            fg3.g.b(d3Var12 != null ? d3Var12.h1() : null, 904, contactWidgetTabBizInfo.f145150o, contactWidgetTabBizInfo.f145144g, contactInfoUI.getIntent());
            BizPlaceTopChangeEvent bizPlaceTopChangeEvent2 = new BizPlaceTopChangeEvent();
            com.tencent.mm.storage.d3 d3Var13 = contactWidgetTabBizInfo.f145148m;
            bizPlaceTopChangeEvent2.f51352g.f214434a = d3Var13 != null ? d3Var13.h1() : null;
            bizPlaceTopChangeEvent2.e();
            com.tencent.mm.storage.d3 d3Var14 = contactWidgetTabBizInfo.f145148m;
            if (bu0.z.l(d3Var14 != null ? d3Var14.h1() : null)) {
                tw4.e1.S(contactInfoUI, contactInfoUI.getString(R.string.ama));
                return;
            }
            return;
        }
        if (itemId == contactWidgetTabBizInfo.Y) {
            com.tencent.mm.storage.d3 d3Var15 = contactWidgetTabBizInfo.f145148m;
            if (d3Var15 == null || x8.K0(d3Var15.h1())) {
                return;
            }
            com.tencent.mm.storage.d3 d3Var16 = contactWidgetTabBizInfo.f145148m;
            fg3.g.b(d3Var16 != null ? d3Var16.h1() : null, 601, contactWidgetTabBizInfo.f145150o, contactWidgetTabBizInfo.f145144g, contactInfoUI.getIntent());
            Intent intent2 = new Intent();
            Object[] objArr = new Object[1];
            com.tencent.mm.storage.d3 d3Var17 = contactWidgetTabBizInfo.f145148m;
            objArr[0] = d3Var17 != null ? d3Var17.h1() : null;
            String str = String.format(contactWidgetTabBizInfo.f145153p1, Arrays.copyOf(objArr, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            intent2.putExtra("rawUrl", str);
            intent2.putExtra("key_menu_hide_expose", true);
            oq4.l.j(contactInfoUI, "webview", ".ui.tools.WebViewUI", intent2, null);
            return;
        }
        if (itemId == contactWidgetTabBizInfo.Z) {
            v vVar = contactWidgetTabBizInfo.f145160w;
            if (vVar != null) {
                vVar.f();
                return;
            }
            return;
        }
        if (itemId != contactWidgetTabBizInfo.f145152p0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ContactWidgetTabBizInfo", "default onMMMenuItemSelected err", null);
            return;
        }
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        int i19 = contactWidgetTabBizInfo.G;
        f0Var.f292775d = i19;
        if (i19 == 1) {
            f0Var.f292775d = 2;
            string = contactInfoUI.getResources().getString(R.string.hnp);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            i17 = R.raw.icons_filled_done;
        } else {
            if (i19 != 2) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ContactWidgetTabBizInfo", "illegal block status, dismiss.", null);
                return;
            }
            f0Var.f292775d = 1;
            string = contactInfoUI.getResources().getString(R.string.hmq);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            i17 = R.raw.icons_filled_eyes_off;
        }
        wp5 wp5Var = new wp5();
        hk hkVar = contactWidgetTabBizInfo.f145151p;
        if (hkVar != null && (hhVar = hkVar.f400830d) != null) {
            strH1 = hhVar.f400787d;
        }
        wp5Var.f413607e = strH1;
        v15 v15Var = new v15();
        v15Var.f412154d = f0Var.f292775d;
        wp5Var.f413606d = v15Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 4431;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/bizattr/setprofilesetting";
        lVar.f66575b = new xp5();
        lVar.f66574a = wp5Var;
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), new h3(contactWidgetTabBizInfo, f0Var, string, i17));
    }
}
