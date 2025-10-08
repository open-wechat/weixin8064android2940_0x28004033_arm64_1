package com.tencent.mm.plugin.fav.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.gk;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.Vector;
import wq4.hl0;
import wq4.lm0;
import wq4.tl0;
import wq4.um2;
import wq4.zk0;

/* loaded from: classes13.dex */
public class FavoriteIndexUI extends FavBaseUI implements w02.h, a12.m {
    public static final /* synthetic */ int Y = 0;
    public com.tencent.mm.plugin.fav.ui.adapter.c P;
    public a12.j Q;
    public vz1.d2 R;
    public vz1.d2 W;
    public long N = 0;
    public int S = 0;
    public final int[] T = new int[2];
    public final com.tencent.mm.modelbase.u0 U = new db(this);
    public final AdapterView.OnItemLongClickListener V = new fb(this);
    public final View.OnClickListener X = new la(this);

    public static void e7(FavoriteIndexUI favoriteIndexUI, Context context, int i16, com.tencent.mm.plugin.fav.ui.adapter.c cVar, vz1.d2 d2Var) {
        String str;
        int i17;
        boolean z16;
        favoriteIndexUI.getClass();
        long jI = ho.c.i();
        int i18 = R.string.c_s;
        if (4105 == i16) {
            jL = cVar != null ? cVar.l() : 0L;
            str = "fav_multi_send,";
        } else if (4106 == i16) {
            jL = d2Var != null ? d2Var.field_datatotalsize : 0L;
            if (d2Var.field_type == 18) {
                jI = ho.c.h();
                i17 = R.string.c_t;
            } else {
                jI = ho.c.i();
                i17 = R.string.c_u;
            }
            i18 = i17;
            str = "fav_trans_send,";
        } else {
            str = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteMenuHelper", "%s totalSize:%s, maxLimitSize:%s", str, Long.valueOf(jL), Long.valueOf(jI));
        if (jL > jI) {
            tw4.e1.S(context, context.getString(i18, com.tencent.mm.sdk.platformtools.x8.e0(jI)));
            z16 = true;
        } else {
            z16 = false;
        }
        if (!z16 && ob.g(context, i16, cVar, d2Var)) {
            vz1.j2.a(".ui.transmit.SelectConversationUI");
        }
    }

    public static boolean g7(List list, Context context, DialogInterface.OnClickListener onClickListener) {
        tl0 tl0Var;
        hl0 hl0Var;
        if (list == null || list.isEmpty()) {
            return true;
        }
        vz1.l2 l2Var = new vz1.l2();
        Iterator it = list.iterator();
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i26 = 0;
        int i27 = 0;
        boolean z16 = false;
        while (true) {
            int i28 = 2;
            if (!it.hasNext()) {
                break;
            }
            vz1.d2 d2Var = (vz1.d2) it.next();
            if (d2Var != null && (tl0Var = d2Var.field_favProto) != null && tl0Var.f410838f != null) {
                int i29 = d2Var.field_type;
                if (i29 == 3) {
                    i19++;
                } else if (i29 == 19 && b0.a(tl0Var.I)) {
                    i26++;
                } else if ((d2Var.field_type == 5 && vz1.t2.a(d2Var.field_favProto.f410842m)) || (d2Var.field_type == 24 && (hl0Var = d2Var.field_favProto.P) != null && hl0Var.f400877t)) {
                    i27++;
                } else {
                    Iterator it5 = d2Var.field_favProto.f410838f.iterator();
                    int i36 = 0;
                    while (it5.hasNext()) {
                        int i37 = ((zk0) it5.next()).O1;
                        if (i37 == i28) {
                            i16++;
                        } else {
                            if (i37 == 1) {
                                i17++;
                            } else {
                                i36++;
                            }
                            i28 = 2;
                        }
                    }
                    if (l2Var.a(d2Var)) {
                        i18++;
                        if (i36 > 0) {
                            i36--;
                        }
                    }
                    if (!z16 && i36 == d2Var.field_favProto.f410838f.size()) {
                        z16 = true;
                    }
                }
            }
        }
        if (1 != list.size()) {
            if (i16 <= 0 && i17 <= 0 && i18 <= 0 && i19 <= 0 && i26 <= 0 && i27 <= 0) {
                return true;
            }
            if (z16) {
                tw4.e1.A(context, context.getString(R.string.ca1), "", context.getString(R.string.bb1), context.getString(R.string.baz), onClickListener, null, R.color.aaq);
                return false;
            }
            tw4.e1.S(context, context.getString(R.string.ca0));
            return false;
        }
        if (((vz1.d2) list.get(0)).field_type == 14 && (i16 > 0 || i17 > 0)) {
            tw4.e1.S(context, context.getString(R.string.c_v));
            return false;
        }
        if (i16 > 0) {
            tw4.e1.S(context, context.getString(R.string.c_w, Integer.valueOf(((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).lb(((vz1.d2) list.get(0)).field_type))));
            return false;
        }
        if (i17 > 0) {
            int i38 = ((vz1.d2) list.get(0)).field_type;
            if (i38 == 2) {
                tw4.e1.S(context, context.getString(R.string.c_y));
                return false;
            }
            if (i38 != 4) {
                if (i38 == 8) {
                    tw4.e1.S(context, context.getString(R.string.c_x));
                    return false;
                }
                if (i38 != 16) {
                    return false;
                }
            }
            tw4.e1.S(context, context.getString(R.string.c_z));
            return false;
        }
        if (i18 > 0) {
            tw4.e1.S(context, context.getString(R.string.e));
            return false;
        }
        if (i19 > 0) {
            tw4.e1.S(context, context.getString(R.string.f));
            return false;
        }
        if (i26 > 0) {
            tw4.e1.S(context, context.getString(R.string.c));
            return false;
        }
        if (i27 <= 0) {
            return true;
        }
        tw4.e1.S(context, context.getString(R.string.g));
        return false;
    }

    @Override // w02.h
    public void H4(long j16, boolean z16) {
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = this.P;
        if (cVar.f94919q) {
            this.Q.b(cVar.k() > 0);
            P6(this.P.k());
        }
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI
    public boolean M6() {
        return ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().getCount() > 0;
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI
    public void Q6() {
        showOptionMenu(11, false);
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI
    public void S6() {
        h7();
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI
    public com.tencent.mm.plugin.fav.ui.adapter.b T6() {
        if (this.P == null) {
            com.tencent.mm.plugin.fav.ui.adapter.c cVar = new com.tencent.mm.plugin.fav.ui.adapter.c(getContext(), this.f94741u, false);
            this.P = cVar;
            cVar.f94912h = new ha(this);
            cVar.f94927y = this;
            cVar.C = 1;
            cVar.F = this.f94732i;
        }
        return this.P;
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI
    public Set U6() {
        return new HashSet();
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI
    public vz1.p3 V6() {
        return null;
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI
    public View.OnClickListener W6() {
        return this.X;
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI
    public String X6() {
        return is4.a.r(this, R.string.cb1);
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI
    public void Z6() {
        super.Z6();
        this.f94739s.a(false);
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI
    public void b7() {
        this.f94739s.post(new ia(this));
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI
    public void c7() {
        this.f94733m.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.bi7, 0, 0);
        this.f94733m.setCompoundDrawablePadding(is4.a.b(getContext(), 10));
        this.f94733m.setText(R.string.ca7);
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI
    public void d7() {
        super.d7();
        this.f94735o.post(new eb(this));
    }

    public final void f7(List list, String str, String str2, boolean z16) throws UnsupportedEncodingException {
        if (list == null || list.isEmpty() || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            return;
        }
        boolean zE4 = com.tencent.mm.storage.d3.E4(str2);
        vz1.l2 l2Var = new vz1.l2();
        LinkedList<vz1.d2> linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            vz1.d2 d2Var = (vz1.d2) it.next();
            if (!l2Var.c(d2Var)) {
                vz1.f2.d(d2Var.field_localId, 1, 0, this.S);
                linkedList.add(d2Var);
                vz1.y2.c(zE4 ? vz1.w2.Chatroom : vz1.w2.Chat, d2Var, vz1.x2.Samll, zE4 ? nt0.s1.o(str2) : 0);
            }
        }
        if (linkedList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteIndexUI", "after filter, nothing", null);
            tw4.e1.S(getApplicationContext(), getString(R.string.cck));
            return;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(getContext(), "", getString(R.string.cax), true, false, null);
        y5 y5Var = new y5();
        y5Var.f95940b = str2;
        y5Var.f95941c = str;
        y5Var.f95943e = linkedList;
        y5Var.f95942d = z16;
        q5.h(getContext(), y5Var, new ra(this, r3VarP, str2, linkedList));
        LinkedList linkedList2 = new LinkedList();
        for (vz1.d2 d2Var2 : linkedList) {
            if (d2Var2 != null && d2Var2.field_type == 5) {
                tl0 tl0Var = d2Var2.field_favProto;
                lm0 lm0Var = tl0Var.f410842m;
                String strEncode = "";
                String str3 = lm0Var != null ? lm0Var.f404222h : "";
                if (tl0Var.f410836d != null && com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                    str3 = d2Var2.field_favProto.f410836d.f395721y;
                }
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                    try {
                        strEncode = URLEncoder.encode(str3, rv.f32703b);
                    } catch (UnsupportedEncodingException e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FavoriteIndexUI", e16, "", new Object[0]);
                    }
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13378, strEncode, Long.valueOf(this.N), 4, 1, 1);
                }
            } else if (d2Var2 != null && d2Var2.field_type == 20) {
                um2 um2Var = d2Var2.field_favProto.M;
                linkedList2.add(new Pair(um2Var.getString(0), um2Var.getString(8)));
            }
        }
        if (linkedList2.size() > 0) {
            ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).Ra(linkedList2, false);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11125, Integer.valueOf(linkedList.size()), 1);
    }

    public final void h7() {
        this.P.f(false, null);
        this.f94732i.setOnItemLongClickListener(this.V);
        showOptionMenu(11, true);
        this.Q.c();
        R6();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:235:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0324  */
    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r20, int r21, android.content.Intent r22) throws java.lang.ClassNotFoundException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 922
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fav.ui.FavoriteIndexUI.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        qo4.l1.d(this, getContentView());
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f94745y = this;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteIndexUI", "onCreate favoriteindex", null);
        super.onCreate(bundle);
        if (((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().Y0() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavoriteIndexUI", "onCreate favoriteindex, but favorite db is null ,return", null);
            finish();
            return;
        }
        ((q02.l) d05.z.f207384a.a(this).a(q02.l.class)).f332051d = this.C;
        setMMTitle(R.string.cb1);
        setBackBtn(new ua(this));
        this.f94732i.setOnItemLongClickListener(this.V);
        this.f94732i.setOnTouchListener(new bb(this));
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        com.tencent.mm.modelbase.u0 u0Var = this.U;
        s1VarD.a(438, u0Var);
        rg0.j1.d().a(401, u0Var);
        LayoutInflater.from(this);
        new com.tencent.mm.ui.widget.dialog.i1((Context) this, 1, false);
        new tw4.g4(this);
        new tw4.g4(this);
        addIconOptionMenu(11, R.string.c98, R.raw.icons_outlined_add2, new ka(this));
        a12.j jVar = new a12.j();
        this.Q = jVar;
        jVar.a(findViewById(R.id.dtg));
        this.Q.f468i = new oa(this);
        rg0.j1.e().j(new ab(this));
        vz1.w1.b().a(null);
        rj.j jVar2 = o1.f95621a;
        vz1.j2.f387353a = new Vector();
        qo4.l1.d(this, getContentView());
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FavoriteIndexUI)).sd(this, qq1.a.Fav);
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(43, 34, 188, getIntent());
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        if (!this.E) {
            MenuItem menuItemAdd = menu.add(0, 10, 0, R.string.jzr);
            menuItemAdd.setIcon(gk.e(getContext(), R.raw.actionbar_icon_dark_search, getResources().getColor(R.color.FG_0)));
            menuItemAdd.setShowAsAction(2);
        }
        return super.onCreateOptionsMenu(menu);
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x00f1, code lost:
    
        r6[r9] = r0;
     */
    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDestroy() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fav.ui.FavoriteIndexUI.onDestroy():void");
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = this.P;
        if (cVar != null) {
            cVar.onItemClick(adapterView, view, i16, j16);
            w02.g gVar = (w02.g) view.getTag();
            if (gVar == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavoriteIndexUI", "on item click, holder is null..", null);
                return;
            }
            vz1.d2 d2Var = gVar.f388165a;
            if (d2Var == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavoriteIndexUI", "on item click, info is null..", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteIndexUI", "click type is %d", Integer.valueOf(d2Var.field_type));
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12746, Integer.valueOf(gVar.f388165a.field_type), 0, Integer.valueOf(i16 - 1));
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (4 != i16 || !this.P.f94919q) {
            return super.onKeyUp(i16, keyEvent);
        }
        h7();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (this.E || menuItem.getItemId() != 10) {
            return super.onOptionsItemSelected(menuItem);
        }
        Intent intent = new Intent();
        intent.putExtra("key_enter_fav_search_from", 0);
        ob.e(getContext(), this.P.f94919q, intent);
        return true;
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        vz1.j2.c(getClass().getSimpleName(), "");
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) throws ClassNotFoundException {
        if (iArr == null || iArr.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteIndexUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteIndexUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 64) {
            if (i16 != 80) {
                return;
            }
            if (iArr[0] != 0) {
                tw4.e1.B(this, getString(R.string.hhn), "", getString(R.string.g6z), getString(R.string.sg), false, new wa(this), new xa(this));
                return;
            } else {
                vz1.o1.D0(this, ".ui.FavPostVoiceUI", new Intent(), 4102, null);
                overridePendingTransition(0, 0);
                return;
            }
        }
        if (iArr[0] != 0) {
            tw4.e1.B(this, getString(R.string.hhm), "", getString(R.string.g6z), getString(R.string.sg), false, new ya(this), new za(this));
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("MMActivity.OverrideExitAnimation", R.anim.dd);
        intent.putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, R.anim.bc);
        intent.putExtra("map_view_type", 3);
        oq4.l.n(this, oa.b.LOCATION, ".ui.RedirectUI", intent, 4097);
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        System.currentTimeMillis();
        super.onResume();
        this.f94735o.post(new ja(this));
        System.currentTimeMillis();
        vz1.j2.a(getClass().getSimpleName());
    }

    @Override // com.tencent.mm.plugin.fav.ui.FavBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(q02.l.class);
    }
}
