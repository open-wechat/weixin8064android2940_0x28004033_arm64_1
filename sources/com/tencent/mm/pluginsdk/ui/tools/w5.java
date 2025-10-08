package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.vd;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class w5 implements p3 {

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f181484a;

    /* renamed from: b, reason: collision with root package name */
    public final o3 f181485b;

    /* renamed from: c, reason: collision with root package name */
    public final n3 f181486c;

    /* renamed from: d, reason: collision with root package name */
    public di5.a f181487d;

    /* renamed from: e, reason: collision with root package name */
    public di5.a f181488e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.i1 f181489f;

    /* renamed from: g, reason: collision with root package name */
    public final qo4.w1 f181490g;

    /* renamed from: h, reason: collision with root package name */
    public di5.p f181491h;

    /* renamed from: i, reason: collision with root package name */
    public di5.l f181492i;

    /* renamed from: j, reason: collision with root package name */
    public final String f181493j;

    /* renamed from: k, reason: collision with root package name */
    public final oh5.g f181494k;

    public w5(MMActivity context, o3 config, n3 creator) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(config, "config");
        kotlin.jvm.internal.o.g(creator, "creator");
        this.f181484a = context;
        this.f181485b = config;
        this.f181486c = creator;
        ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).getClass();
        this.f181490g = new com.tencent.mm.pluginsdk.forward.m();
        String str = ((IPCString) com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, new IPCString(config.f181359h), g5.class)).f64406d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBMenuBottomSheetHelper", "init defaultPkgName:" + str, null);
        kotlin.jvm.internal.o.f(str, "also(...)");
        this.f181493j = str;
        this.f181494k = oh5.h.a(new v5(this));
    }

    public static final void a(w5 w5Var, MenuItem menuItem) {
        i5 i5Var;
        w5Var.getClass();
        i5[] i5VarArrValues = i5.values();
        int length = i5VarArrValues.length;
        boolean zSa = false;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                i5Var = null;
                break;
            }
            i5Var = i5VarArrValues[i16];
            if (i5Var.ordinal() == menuItem.getItemId()) {
                break;
            } else {
                i16++;
            }
        }
        o3 o3Var = w5Var.f181485b;
        if (i5Var != null) {
            ((kw.m) ((lw.h0) bv4.n0.c(lw.h0.class))).aa(Integer.toString(w5Var.hashCode()), o3Var.f181355d, com.tencent.mm.sdk.platformtools.z2.a(o3Var.f181357f), i5Var.f181265d, o3Var.f181359h, w5Var.f181486c.b5());
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBMenuBottomSheetHelper", "dealMenuClick: " + menuItem.getItemId(), null);
        int itemId = menuItem.getItemId();
        i5[] i5VarArr = i5.f181264e;
        MMActivity mMActivity = w5Var.f181484a;
        if (itemId == 0) {
            gg5.t0.j(o3Var.f181355d);
            if (o3Var.f181363l ? true : w5Var.c()) {
                com.tencent.mm.xwebutil.i.f(w5Var.f181484a, o3Var.f181356e, o3Var.f181357f, o3Var.f181355d, o3Var.f181361j, o3Var.f181362k, w5Var.c());
                return;
            } else {
                tw4.e1.D(mMActivity, o3Var.f181364m, "", mMActivity.getResources().getString(R.string.l_e), false, l5.f181318d);
                return;
            }
        }
        if (itemId == 1) {
            di5.a aVar = w5Var.f181487d;
            if (aVar != null) {
                aVar.invoke();
                return;
            }
            return;
        }
        if (itemId == 3) {
            if (o3Var.f181354c != null) {
                mx2.i iVar = (mx2.i) bv4.n0.c(mx2.i.class);
                HandOff handOff = o3Var.f181354c;
                kotlin.jvm.internal.o.d(handOff);
                iVar.F5(handOff);
                return;
            }
            return;
        }
        if (itemId == 5) {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(mMActivity);
            r1Var.g(mMActivity.getString(R.string.g_6));
            r1Var.a(true);
            r1Var.m(R.string.f45976i4);
            r1Var.l(new m5(w5Var));
            r1Var.i(n5.f181344a);
            r1Var.o();
            return;
        }
        if (itemId == 6) {
            gg5.t0.i(o3Var.f181355d);
            ((u60.n) ((t60.k) bv4.n0.c(t60.k.class))).aa(mMActivity, new o5(w5Var));
            return;
        }
        if (itemId == 4) {
            ((u60.n) ((t60.k) bv4.n0.c(t60.k.class))).aa(mMActivity, new p5(w5Var));
            return;
        }
        if (itemId == 8) {
            MultiTaskInfo multiTaskInfo = o3Var.f181352a.f13397a;
            if (((com.tencent.mm.plugin.multitask.p1) ((com.tencent.mm.plugin.multitask.l0) bv4.n0.c(com.tencent.mm.plugin.multitask.l0.class))).da() && multiTaskInfo != null) {
                zSa = ((com.tencent.mm.plugin.multitask.p1) ((com.tencent.mm.plugin.multitask.l0) bv4.n0.c(com.tencent.mm.plugin.multitask.l0.class))).sa(multiTaskInfo);
            }
            o3Var.f181352a.B(!zSa);
            return;
        }
        if (itemId == 9) {
            ((com.tencent.mm.plugin.ball.service.d) o3Var.f181353b).H1(true, 2);
            w5Var.d("view_clk");
            return;
        }
        if (itemId == 10) {
            n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
            String str = o3Var.f181356e;
            ((m70.g) b0Var).da(mMActivity, str != null ? str : "", new q5(w5Var));
            return;
        }
        if (itemId == 7) {
            vd.f(mMActivity.getTaskId(), null);
            return;
        }
        if (itemId == 13) {
            di5.a aVar2 = w5Var.f181488e;
            if (aVar2 != null) {
                aVar2.invoke();
                return;
            }
            return;
        }
        if (itemId == 2) {
            bs.a0 a0Var = (bs.a0) bv4.n0.c(bs.a0.class);
            String str2 = o3Var.f181356e;
            String str3 = o3Var.f181357f;
            String str4 = o3Var.f181355d;
            String strValueOf = String.valueOf(mMActivity.hashCode());
            String str5 = o3Var.f181358g;
            ((as.s) a0Var).getClass();
            com.tencent.mm.pluginsdk.model.g3.q(mMActivity, str2, str3, str4, strValueOf, "FROM_SCENE_OPEN_BY_QB", str5);
            return;
        }
        if (itemId == 11) {
            bs.a0 a0Var2 = (bs.a0) bv4.n0.c(bs.a0.class);
            String str6 = o3Var.f181356e;
            String str7 = o3Var.f181357f;
            String str8 = o3Var.f181355d;
            String strValueOf2 = String.valueOf(mMActivity.hashCode());
            String str9 = o3Var.f181358g;
            ((as.s) a0Var2).getClass();
            com.tencent.mm.pluginsdk.model.g3.q(mMActivity, str6, str7, str8, strValueOf2, "SEARCH_IN_FILE", str9);
            return;
        }
        if (itemId == 12) {
            bs.a0 a0Var3 = (bs.a0) bv4.n0.c(bs.a0.class);
            MMActivity mMActivity2 = w5Var.f181484a;
            String str10 = o3Var.f181356e;
            String str11 = str10 == null ? "" : str10;
            String str12 = o3Var.f181357f;
            String str13 = str12 == null ? "" : str12;
            String str14 = o3Var.f181355d;
            String str15 = str14 == null ? "" : str14;
            String strValueOf3 = String.valueOf(mMActivity.hashCode());
            String str16 = o3Var.f181358g;
            String str17 = str16 == null ? "" : str16;
            n3 n3Var = w5Var.f181486c;
            ((as.s) a0Var3).getClass();
            new com.tencent.mm.pluginsdk.ui.x2(mMActivity2, str11, str13, str15, strValueOf3, str17, n3Var).f181635h.A();
        }
    }

    public void b() {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f181489f;
        if (i1Var != null) {
            i1Var.M1 = false;
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var2 = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f181484a, 0, false);
        this.f181489f = i1Var2;
        o3 o3Var = this.f181485b;
        if (!o3Var.f181368q) {
            if (o3Var.f181363l ? true : c()) {
                ((com.tencent.mm.pluginsdk.forward.m) this.f181490g).ga(this.f181484a, i1Var2, 1, null, new k5(this));
            }
        }
        i1Var2.f198461i = new r5(this, i1Var2);
        i1Var2.f198463m = new s5(this, i1Var2);
        i1Var2.f198469q = new t5(this);
        i1Var2.f198475t = new u5(this);
    }

    public final boolean c() {
        o3 o3Var = this.f181485b;
        return !o3Var.f181363l && ((gs.g) ((hs.z) bv4.n0.c(hs.z.class))).Fa() && o3Var.f181365n;
    }

    public final void d(String str) {
        HashMap map = new HashMap();
        map.put("btn_scene", 7);
        map.put("view_id", "float_win_btn");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc(str, map, 33488);
    }
}
