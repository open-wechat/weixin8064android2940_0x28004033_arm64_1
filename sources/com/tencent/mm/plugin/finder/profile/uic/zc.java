package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.HashMap;
import wq4.al2;
import wq4.kr2;
import x52.nl;

/* loaded from: classes2.dex */
public final class zc extends a6 {

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f117556e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f117557f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f117558g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f117559h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f117560i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f117561m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f117562n;

    /* renamed from: o, reason: collision with root package name */
    public View f117563o;

    /* renamed from: p, reason: collision with root package name */
    public View f117564p;

    /* renamed from: q, reason: collision with root package name */
    public final androidx.lifecycle.k0 f117565q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f117556e = oh5.h.a(new pc(this));
        this.f117557f = new HashMap();
        this.f117558g = oh5.h.a(new qc(this));
        nl nlVar = nl.f420402a;
        this.f117559h = ((Number) nl.I4.p()).intValue() != 1 && com.tencent.mm.ui.oj.A();
        this.f117565q = new rc(this);
    }

    public static final void B3(zc zcVar, String str, Context context) {
        zcVar.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[7];
        int i16 = 0;
        lVarArr[0] = new oh5.l("view_id", "profile_post_acionsheet_camera");
        lVarArr[1] = new oh5.l("behaviour_session_id", al2VarJ3 != null ? al2VarJ3.getString(0) : null);
        lVarArr[2] = new oh5.l("finder_context_id", al2VarJ3 != null ? al2VarJ3.getString(1) : null);
        lVarArr[3] = new oh5.l("finder_tab_context_id", al2VarJ3 != null ? al2VarJ3.getString(2) : null);
        lVarArr[4] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
        lVarArr[5] = new oh5.l("parententerscene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(8)) : null);
        kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("ProfileActionSheetPublish");
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("ProfileActionSheetPublish");
        if (kr2VarG0 != null && raVarI0 != null && ((f12.o2) ((jb0.v) bv4.n0.c(jb0.v.class))).ma(true)) {
            i16 = 1;
        }
        lVarArr[6] = new oh5.l("is_red_dot", Integer.valueOf(i16));
        ((kq1.a) vVar).lc(str, ph5.c1.j(lVarArr), 25496);
    }

    public final void C3() {
        if (xp2.d.f425846a.a("post")) {
            return;
        }
        AppCompatActivity context = getActivity();
        String str = rg0.j1.b().j() + '_' + System.currentTimeMillis();
        int iE3 = E3();
        fk2.k2 k2Var = fk2.k2.f230402a;
        boolean z16 = false;
        k2Var.V(k2Var.i(context, iE3, false));
        k2Var.Q(str);
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        int integer = jzVar != null ? jzVar.J3().getInteger(8) : 0;
        FinderFeedReportObject finderFeedReportObject = fk2.k2.f230403b;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setParentEnterScene(integer);
        }
        k2Var.C(context, false, iE3);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        if (((vi2.p4) d05.z.f207384a.a(activity).a(vi2.p4.class)).D3(new lc(this), new mc(this))) {
            k2Var.S(str, null);
            if (((js0.m0) ((zj0.h0) bv4.n0.c(zj0.h0.class))).Ba()) {
                jb0.v vVar = (jb0.v) bv4.n0.c(jb0.v.class);
                int iE32 = E3();
                ((f12.o2) vVar).getClass();
                vj2.u.n(iE32, false);
                ((js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class))).ya("FinderPersonalProfilePagePostingButton", iE3, 0, str, true);
                Intent intent = new Intent();
                intent.putExtra("key_finder_post_router", 2);
                intent.putExtra("key_finder_post_from", 1);
                intent.putExtra("key_finder_post_id", str);
                intent.putExtra("KEY_FINDER_USERNAME_SELF", getUsername());
                ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Me(getContext(), intent, 132, 10);
                intent.putExtra("KEY_FINDER_MJ_PUBLISHER_SHOW_MOVIE_COMPOSING_ENTRANCE", true);
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).ae(getActivity(), intent);
                return;
            }
            com.tencent.mm.ui.widget.dialog.i1 i1VarIa = ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).Ia(context, getUsername(), E3());
            kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("ProfilePublish");
            com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("ProfilePublish");
            if (kr2VarG0 != null && raVarI0 != null && ((f12.o2) ((jb0.v) bv4.n0.c(jb0.v.class))).ma(true)) {
                z16 = true;
            }
            if (z16) {
                kr2 kr2VarG02 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("ProfilePublish");
                com.tencent.mm.plugin.finder.extension.reddot.ra raVarI02 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("ProfilePublish");
                if (kr2VarG02 != null && raVarI02 != null) {
                    fk2.q2.f230565a.e("3", raVarI02, kr2VarG02, 2, (192 & 16) != 0 ? "" : null, (192 & 32) != 0 ? 0 : 0, (192 & 64) != 0 ? 0 : 0, (192 & 128) != 0 ? 0 : 0);
                }
            }
            i1VarIa.f198461i = new sc(this, context, z16);
            i1VarIa.f198469q = new tc(this, context, str);
            i1VarIa.f198453d = uc.f117384d;
            i1VarIa.u();
        }
    }

    public final void D3() {
        boolean z16;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        vi2.p4 p4Var = (vi2.p4) d05.z.f207384a.a(activity).a(vi2.p4.class);
        nc ncVar = new nc(this);
        p4Var.getClass();
        p4Var.f382356h = ncVar;
        if (p4Var.f382352d != null) {
            z16 = true;
        } else {
            p4Var.C3();
            z16 = false;
        }
        if (z16) {
            pp2.n7 n7Var = (pp2.n7) ((oh5.n) this.f117558g).getValue();
            Intent intent = new Intent();
            intent.putExtra("POST_BTN_CLICK_SCENE_KEY", 2);
            ((wd2.p4) n7Var).C3(intent, ((Number) nl.J4.p()).intValue() == 1);
        }
    }

    public final int E3() {
        return w12.c.f388324a.a(null, 5) ? 9 : 2;
    }

    public final void F3(Context context, View view, String str, boolean z16, tq1.a aVar) {
        kq1.a aVar2 = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar2.pe(view, str);
        aVar2.ae(view, 40, 25496);
        aVar2.le(view, 300L);
        if (z16) {
            aVar2.xd(view, 40, 1, false);
        }
        long longExtra = getIntent().getLongExtra("key_ref_feed_id", 0L);
        int intExtra = getIntent().getIntExtra("key_ref_comment_scene", 0);
        String strMd = ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(longExtra, intExtra);
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        aVar2.da(view, new oc(jzVar != null ? jzVar.J3() : null, longExtra, intExtra, strMd));
        if (aVar != null) {
            aVar2.da(view, aVar);
        }
    }

    public final void G3(int i16) {
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        oh5.g gVar = this.f117558g;
        pp2.qa.te(qaVar, i16, ((wd2.p4) ((pp2.n7) ((oh5.n) gVar).getValue())).f391033r.f288469b, ((wd2.p4) ((pp2.n7) ((oh5.n) gVar).getValue())).f391033r.f288470c, null, 8, null);
    }

    public final String getUsername() {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return ((n2) zVar.a((AppCompatActivity) context).a(n2.class)).getUsername();
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        a20 a20Var = a20.f118939a;
        boolean z16 = false;
        boolean z17 = ((Number) ((o32.g) ((oh5.n) a20.f119119m0).getValue()).p()).intValue() == 1;
        if ((!wk5.n0.K(getUsername())) && k12.b.f285577e.H1(getUsername())) {
            z16 = true;
        }
        if (k12.b.f285577e.h(getUsername()) && z17 && z16) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderProfilePostUIC", "MaasCamTemplatePreload - preloadCameraTemplateListAndDownloadFirst", null);
            int iE3 = E3();
            ((f12.o2) ((jb0.v) bv4.n0.c(jb0.v.class))).getClass();
            ((js0.m0) ((zj0.h0) bv4.n0.c(zj0.h0.class))).Pa();
            vj2.u.n(iE3, com.tencent.mm.sdk.platformtools.w4.z(com.tencent.mm.sdk.platformtools.a3.f181960a));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f117556e = oh5.h.a(new pc(this));
        this.f117557f = new HashMap();
        this.f117558g = oh5.h.a(new qc(this));
        nl nlVar = nl.f420402a;
        this.f117559h = ((Number) nl.I4.p()).intValue() != 1 && com.tencent.mm.ui.oj.A();
        this.f117565q = new rc(this);
    }
}
