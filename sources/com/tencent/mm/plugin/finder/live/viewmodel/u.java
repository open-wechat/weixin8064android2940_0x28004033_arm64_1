package com.tencent.mm.plugin.finder.live.viewmodel;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.plugin.mk0;
import com.tencent.mm.plugin.finder.live.plugin.ri;
import com.tencent.mm.plugin.finder.live.plugin.rk;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.component.UIComponent;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import qb2.nc;
import wq4.cs1;
import wq4.du0;
import wq4.ez5;
import wq4.hk1;
import wq4.ny2;
import wq4.sf1;
import wq4.zy2;

/* loaded from: classes3.dex */
public final class u extends UIComponent {

    /* renamed from: d */
    public final String f110965d;

    /* renamed from: e */
    public final tb2.e f110966e;

    /* renamed from: f */
    public final LiveRoomControllerStore f110967f;

    /* renamed from: g */
    public final qb2.e4 f110968g;

    /* renamed from: h */
    public final oh5.g f110969h;

    /* renamed from: i */
    public rk f110970i;

    /* renamed from: m */
    public com.tencent.mm.plugin.finder.live.plugin.o8 f110971m;

    /* renamed from: n */
    public com.tencent.mm.plugin.finder.live.plugin.v5 f110972n;

    /* renamed from: o */
    public final oh5.g f110973o;

    /* renamed from: p */
    public ViewGroup f110974p;

    /* renamed from: q */
    public mk0 f110975q;

    /* renamed from: r */
    public final aj0.c f110976r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f110965d = "FinderGameLivePostContextUIC";
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        eVar = eVar == null ? new tb2.e("TAG") : eVar;
        this.f110966e = eVar;
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        this.f110967f = liveRoomControllerStore == null ? new LiveRoomControllerStore(eVar) : liveRoomControllerStore;
        this.f110968g = new qb2.e4(new WeakReference(activity), eVar, null);
        this.f110969h = oh5.h.a(new q(activity));
        this.f110973o = oh5.h.a(new p(activity, this));
        this.f110976r = new s(this, activity);
    }

    public final View B3(int i16, View root) {
        kotlin.jvm.internal.o.g(root, "root");
        View viewInflate = ((ViewStub) root.findViewById(i16)).inflate();
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public final com.tencent.mm.plugin.finder.live.view.t1 C3() {
        return (com.tencent.mm.plugin.finder.live.view.t1) ((oh5.n) this.f110973o).getValue();
    }

    public final uk2.h1 D3() {
        return (uk2.h1) ((oh5.n) this.f110969h).getValue();
    }

    public final ViewGroup E3() {
        ViewGroup viewGroup = this.f110974p;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("rootLayoutView");
        throw null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        View viewFindViewById = getActivity().findViewById(R.id.go4);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f110974p = (ViewGroup) viewFindViewById;
        tb2.e eVar = this.f110966e;
        androidx.lifecycle.b0 b0Var = eVar.f363004h;
        kotlin.jvm.internal.o.e(b0Var, "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry");
        b0Var.i(androidx.lifecycle.n.RESUMED);
        if (getActivity().getIntent() != null) {
            ny2 ny2Var = new ny2();
            byte[] byteArrayExtra = getIntent().getByteArrayExtra("GameUserInfo");
            if (byteArrayExtra != null) {
                try {
                    ny2Var.parseFrom(byteArrayExtra);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            zy2 zy2Var = (zy2) ny2Var.getCustom(5);
            if (zy2Var != null) {
                ((zd2.g2) eVar.a(zd2.g2.class)).f443788g = zy2Var.getInteger(2);
                zd2.g2 g2Var = (zd2.g2) eVar.a(zd2.g2.class);
                cs1 cs1Var = new cs1();
                cs1Var.set(0, Integer.valueOf(zy2Var.getInteger(3)));
                cs1Var.set(1, Integer.valueOf(zy2Var.getInteger(4)));
                g2Var.f443789h = cs1Var;
                ((zd2.g2) eVar.a(zd2.g2.class)).f443790i = zy2Var.getInteger(5);
                qb2.p pVar = ((zd2.g2) eVar.a(zd2.g2.class)).f443791m;
                sf1 sf1Var = (sf1) zy2Var.getCustom(6);
                pVar.l(sf1Var != null ? sf1Var.getList(1) : null);
                ((zd2.g2) eVar.a(zd2.g2.class)).B3(zy2Var.getInteger(8) != 1);
                String str = "[saveFuncSwitchFlag] flags = " + zy2Var.getLong(9);
                String str2 = this.f110965d;
                com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
                ((zd2.v0) eVar.a(zd2.v0.class)).H1 = zy2Var.getLong(9);
                zd2.g2 g2Var2 = (zd2.g2) eVar.a(zd2.g2.class);
                ez5 ez5Var = (ez5) zy2Var.getCustom(12);
                g2Var2.f443795q = ez5Var != null ? ez5Var.getBoolean(2) : false;
                com.tencent.mm.sdk.platformtools.m2.j(str2, "[saveGameLiveGlobalFlag] flags = " + zy2Var.getInteger(15), null);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_GAME_LIVE_GLOBAL_FLAG_INT_SYNC, Integer.valueOf(zy2Var.getInteger(15)));
                zd2.g2 g2Var3 = (zd2.g2) eVar.a(zd2.g2.class);
                du0 du0Var = (du0) zy2Var.getCustom(10);
                g2Var3.f443793o = ah0.v.y(du0Var != null ? du0Var.getInteger(1) : 0, 16);
                ((zd2.v0) eVar.a(zd2.v0.class)).B4 = b32.h.f11556a.b(np2.c.e(getContext()));
                ((aa0.x) bv4.n0.c(aa0.x.class)).getClass();
                if (this.f110972n == null) {
                    View viewFindViewById2 = E3().findViewById(R.id.ejs);
                    kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
                    com.tencent.mm.plugin.finder.live.plugin.v5 v5Var = new com.tencent.mm.plugin.finder.live.plugin.v5((ViewGroup) viewFindViewById2, C3());
                    this.f110972n = v5Var;
                    v5Var.K0(8);
                    com.tencent.mm.plugin.finder.live.plugin.v5 v5Var2 = this.f110972n;
                    if (v5Var2 != null) {
                        v5Var2.y0();
                    }
                }
                ((zd2.v0) eVar.a(zd2.v0.class)).R5.setValue(Boolean.valueOf(zy2Var.getBoolean(13)));
                ((zd2.v0) eVar.a(zd2.v0.class)).S5 = (hk1) zy2Var.getCustom(14);
                ((zd2.g2) eVar.a(zd2.g2.class)).f443794p = (FinderJumpInfo) zy2Var.getCustom(19);
                StringBuilder sb6 = new StringBuilder("gamelive creatorCenterEntrance:");
                FinderJumpInfo finderJumpInfo = (FinderJumpInfo) zy2Var.getCustom(16);
                sb6.append(finderJumpInfo != null ? Integer.valueOf(finderJumpInfo.hashCode()) : null);
                com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
                ((zd2.v0) eVar.a(zd2.v0.class)).M2 = (FinderJumpInfo) zy2Var.getCustom(18);
                ((zd2.v0) eVar.a(zd2.v0.class)).N2 = zy2Var.getBoolean(17);
                StringBuilder sb7 = new StringBuilder("canShow3d: ");
                sb7.append(((zd2.v0) eVar.a(zd2.v0.class)).N2);
                sb7.append(", data: ");
                zd2.v0 v0Var = (zd2.v0) nc.f334681a.i(zd2.v0.class);
                sb7.append((v0Var != null ? v0Var.M2 : null) != null);
                com.tencent.mm.sdk.platformtools.m2.j(str2, sb7.toString(), null);
            }
        }
        ((zd2.v0) eVar.a(zd2.v0.class)).P4 = true;
        findViewById(R.id.go4);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        tb2.e eVar2 = ((u) zVar.a(activity).a(u.class)).f110966e;
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        ((u) zVar.a(activity2).a(u.class)).C3();
        ((zd2.v0) eVar.a(zd2.v0.class)).l6(1);
        zd2.v0 v0Var2 = (zd2.v0) eVar.a(zd2.v0.class);
        String strE = np2.c.e(getContext());
        kotlin.jvm.internal.o.g(strE, "<set-?>");
        v0Var2.f444185n = strE;
        mk0 mk0Var = new mk0(E3(), C3());
        this.f110975q = mk0Var;
        mk0Var.y0();
        if (this.f110970i == null) {
            t tVar = new t(B3(R.id.f1i, E3()), C3(), ri.f108112e);
            this.f110970i = tVar;
            tVar.K0(8);
            rk rkVar = this.f110970i;
            if (rkVar != null) {
                rkVar.y0();
            }
        }
        if (this.f110971m == null) {
            View viewFindViewById3 = E3().findViewById(R.id.fdg);
            kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
            com.tencent.mm.plugin.finder.live.plugin.o8 o8Var = new com.tencent.mm.plugin.finder.live.plugin.o8((ViewGroup) viewFindViewById3, C3());
            this.f110971m = o8Var;
            o8Var.K0(8);
            com.tencent.mm.plugin.finder.live.plugin.o8 o8Var2 = this.f110971m;
            if (o8Var2 != null) {
                o8Var2.y0();
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        tb2.e eVar2 = this.f110966e;
        if (!kotlin.jvm.internal.o.b(eVar2, eVar)) {
            eVar2.b();
        }
        mk0 mk0Var = this.f110975q;
        if (mk0Var != null) {
            mk0Var.O0();
        }
        rk rkVar = this.f110970i;
        if (rkVar != null) {
            rkVar.O0();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() throws JSONException {
        com.tencent.mm.plugin.finder.live.plugin.v5 v5Var = this.f110972n;
        if (v5Var != null) {
            v5Var.onResume();
        }
    }
}
