package com.tencent.mm.plugin.finder.profile;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.profile.uic.j2;
import com.tencent.mm.plugin.finder.profile.uic.n2;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.repairer.config.global.RepairerConfigLocationPoiDrawer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import dz0.na;
import fk2.f3;
import g32.r3;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.h0;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.ia;
import pp2.l8;
import s65.o3;
import s65.q3;
import v55.c1;
import wk5.i0;
import wq4.al2;
import wq4.fx4;
import wq4.hx4;
import wq4.kw5;
import wq4.qg2;
import wq4.xs2;
import wq4.yw4;
import wq4.zw5;

/* loaded from: classes2.dex */
public final class w extends o3 {

    /* renamed from: a */
    public final Activity f117582a;

    /* renamed from: b */
    public final al2 f117583b;

    /* renamed from: c */
    public final oh5.g f117584c;

    /* renamed from: d */
    public final oh5.g f117585d;

    /* renamed from: e */
    public final oh5.g f117586e;

    /* renamed from: f */
    public b0 f117587f;

    /* renamed from: g */
    public FinderProfilePoiDrawer f117588g;

    /* renamed from: h */
    public com.tencent.mm.protobuf.g f117589h;

    /* renamed from: i */
    public int f117590i;

    /* renamed from: j */
    public String f117591j;

    /* renamed from: k */
    public boolean f117592k;

    /* renamed from: l */
    public boolean f117593l;

    public w(Activity context, View header, al2 al2Var, int i16, kotlin.jvm.internal.i iVar) {
        al2Var = (i16 & 4) != 0 ? null : al2Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(header, "header");
        this.f117582a = context;
        this.f117583b = al2Var;
        this.f117584c = oh5.h.a(new p(header));
        this.f117585d = oh5.h.a(new r(header));
        this.f117586e = oh5.h.a(new q(header));
        this.f117590i = -1;
        this.f117591j = "";
        this.f117592k = true;
    }

    public static void h(w wVar, List list, boolean z16, boolean z17, int i16, Object obj) throws JSONException {
        if ((i16 & 1) != 0) {
            list = null;
        }
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        if ((i16 & 4) != 0) {
            z17 = false;
        }
        wVar.getClass();
        if (list == null || list.isEmpty()) {
            return;
        }
        if (z17 && wVar.f117593l) {
            return;
        }
        if (!z17) {
            wVar.f117593l = true;
        }
        String str = wVar.f117591j;
        if (str != null) {
            if (!(str.length() == 0)) {
                ah0.v.J(null, new v(list, str));
            }
        }
        wVar.i((zw5) ((qg2) list.get(0)).getCustom(0));
        if (list.size() == 1) {
            return;
        }
        ((RelativeLayout) ((oh5.n) wVar.f117586e).getValue()).setVisibility(0);
        ((LinearLayout) ((oh5.n) wVar.f117584c).getValue()).setOnClickListener(new l(wVar, z16, list));
    }

    @Override // s65.o3
    public void b(int i16) {
        l(true);
    }

    @Override // s65.o3
    public void c(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
    }

    public final void f(boolean z16) {
        b0 b0Var = this.f117587f;
        RefreshLoadMoreLayout refreshLoadMoreLayout = null;
        if (b0Var != null) {
            RefreshLoadMoreLayout refreshLoadMoreLayout2 = b0Var.f116392e;
            if (refreshLoadMoreLayout2 == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout = refreshLoadMoreLayout2;
        }
        if (refreshLoadMoreLayout == null) {
            return;
        }
        refreshLoadMoreLayout.setEnableLoadMore(z16);
    }

    public final TextView g() {
        return (TextView) ((oh5.n) this.f117585d).getValue();
    }

    public final void i(zw5 zw5Var) throws JSONException {
        String string;
        yw4 yw4Var;
        LinkedList linkedList;
        xs2 xs2Var;
        h0 h0Var = new h0();
        h0Var.f292782d = zw5Var;
        if (zw5Var == null) {
            j2 j2Var = (j2) n2.f117144s.get(this.f117591j);
            LinkedList<zw5> list = (j2Var == null || (xs2Var = j2Var.f116967j) == null) ? null : xs2Var.getList(0);
            if (list == null || list.isEmpty()) {
                linkedList = null;
            } else {
                linkedList = new LinkedList();
                for (zw5 zw5Var2 : list) {
                    qg2 qg2Var = new qg2();
                    qg2Var.set(0, zw5Var2);
                    linkedList.add(qg2Var);
                }
            }
            if (linkedList == null || linkedList.isEmpty()) {
                return;
            } else {
                h0Var.f292782d = (zw5) ((qg2) linkedList.get(0)).getCustom(0);
            }
        }
        if (h0Var.f292782d == null) {
            return;
        }
        boolean z16 = this.f117592k;
        oh5.g gVar = this.f117584c;
        if (!z16 || ((ad0) ((ia) n0.c(ia.class))).isTeenMode()) {
            ((LinearLayout) ((oh5.n) gVar).getValue()).setVisibility(8);
            return;
        }
        this.f117592k = false;
        ((LinearLayout) ((oh5.n) gVar).getValue()).setVisibility(0);
        TextView textViewG = g();
        fx4 fx4Var = ((zw5) h0Var.f292782d).f416444d;
        textViewG.setText((fx4Var == null || (yw4Var = fx4Var.f399475d) == null) ? null : yw4Var.f415576e);
        ((LinearLayout) ((oh5.n) gVar).getValue()).setOnClickListener(new m(this, h0Var));
        String str = this.f117591j;
        if (str != null) {
            if (!(str.length() == 0)) {
                ah0.v.J(null, new o(str, this));
            }
        }
        l(false);
        CharSequence text = g().getText();
        if (text == null || (string = text.toString()) == null) {
            string = "";
        }
        k(0, string, this.f117591j);
    }

    public final void j(Context context, yw4 yw4Var) {
        kotlin.jvm.internal.o.g(context, "context");
        hx4 hx4Var = yw4Var != null ? yw4Var.f415577f : null;
        if (hx4Var == null) {
            return;
        }
        kw5 kw5Var = new kw5();
        kw5Var.set(2, yw4Var.f415584p);
        kw5Var.set(1, Float.valueOf(hx4Var.f401130e));
        kw5Var.set(0, Float.valueOf(hx4Var.f401129d));
        kw5Var.set(4, yw4Var.f415579h);
        kw5Var.set(3, yw4Var.f415576e);
        kw5Var.set(5, yw4Var.f415575d);
        Intent intent = new Intent();
        intent.putExtra("key_location", kw5Var.toByteArray());
        intent.putExtra("key_from_type", l8.f329502f);
        RepairerConfigLocationPoiDrawer repairerConfigLocationPoiDrawer = new RepairerConfigLocationPoiDrawer();
        if (qy1.d.g().c(repairerConfigLocationPoiDrawer) == 1 || c1.f378898a.g(repairerConfigLocationPoiDrawer) == 1 || ((Number) a20.f118939a.g0().p()).intValue() == 0) {
            String string = kw5Var.getString(5);
            if (!(string != null && i0.w(string, "foursquare_", false))) {
                bv4.m mVarC = n0.c(j0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                na.a9((na) mVarC, context, intent, kw5Var, 0, 8, null);
                return;
            }
        }
        ((j0) n0.c(j0.class)).tg(context, intent);
    }

    public final void k(int i16, String str, String str2) throws JSONException {
        al2 al2Var;
        jz jzVar;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("poi_name", str);
        jSONObject.put("finderusername", str2);
        bv4.m mVarC = n0.c(f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        f3 f3Var = (f3) mVarC;
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = i0.r(string, ",", ";", false);
        al2 al2VarJ3 = this.f117583b;
        if (al2VarJ3 == null) {
            Activity context = this.f117582a;
            kotlin.jvm.internal.o.g(context, "context");
            if (context instanceof MMFragmentActivity) {
                jzVar = (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class);
            } else {
                jzVar = null;
            }
            if (jzVar != null) {
                al2VarJ3 = jzVar.J3();
                al2Var = al2VarJ3;
            } else {
                al2Var = null;
            }
        } else {
            al2Var = al2VarJ3;
        }
        f3.Ma(f3Var, i16, "channel_profile_poi", strR, al2Var, null, 16, null);
    }

    public final void l(boolean z16) {
        if (!z16 || this.f117590i != 0) {
            new r3(this.f117591j, this.f117589h).j().K(new u(this, z16));
            return;
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout = null;
        m2.j("Finder.UserPoiHandler", "[requestUserPoi] no load more", null);
        b0 b0Var = this.f117587f;
        if (b0Var != null) {
            RefreshLoadMoreLayout refreshLoadMoreLayout2 = b0Var.f116392e;
            if (refreshLoadMoreLayout2 == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout2.N(0);
        }
        b0 b0Var2 = this.f117587f;
        if (b0Var2 != null) {
            RefreshLoadMoreLayout refreshLoadMoreLayout3 = b0Var2.f116392e;
            if (refreshLoadMoreLayout3 == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout = refreshLoadMoreLayout3;
        }
        if (refreshLoadMoreLayout == null) {
            return;
        }
        refreshLoadMoreLayout.setEnableLoadMore(false);
    }
}
