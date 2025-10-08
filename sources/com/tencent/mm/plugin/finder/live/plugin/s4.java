package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class s4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t4 f108215d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(t4 t4Var) {
        super(0);
        this.f108215d = t4Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        t4 t4Var = this.f108215d;
        t4Var.w1();
        ViewGroup viewGroup = t4Var.f3734d;
        Context context = viewGroup.getContext();
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        xc2.e eVar = xc2.e.f422337a;
        AppCompatActivity appCompatActivity2 = appCompatActivity;
        xc2.e.l(eVar, appCompatActivity2, t4Var.B1(), t4Var.N, t4Var.M, null, 16, null);
        xc2.e.l(eVar, appCompatActivity2, t4Var.C1(), t4Var.f108375z, t4Var.A, null, 16, null);
        xc2.e.l(eVar, appCompatActivity2, t4Var.E1(), t4Var.f108364t, t4Var.f108366u, null, 16, null);
        xc2.e.l(eVar, appCompatActivity2, t4Var.D1(), t4Var.W, t4Var.X, null, 16, null);
        t4.t1(t4Var, true);
        if (((zd2.v0) t4Var.P0(zd2.v0.class)).Y3()) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(viewGroup.getContext(), 1, true);
            String string = viewGroup.getContext().getResources().getString(R.string.cnf);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = viewGroup.getContext().getResources().getString(R.string.cne);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            i1Var.q(string, 17, 0);
            i1Var.H1.setTextColor(viewGroup.getContext().getResources().getColor(R.color.FG_2));
            i1Var.f198461i = new o4(t4Var, string2);
            i1Var.f198469q = new p4(t4Var);
            i1Var.u();
        } else {
            long jH0 = md2.k4.f304092a.H0(t4Var.S0());
            boolean z16 = ah0.v.z(jH0, 256L);
            boolean z17 = ah0.v.z(jH0, 512L);
            int size = h62.g.F3((h62.g) t4Var.P0(h62.g.class), false, 1, null).size();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveAnchorCameraOptPanelPlugin", "checkStickerEntranceVisible liveFunSwitchFlags:" + jH0 + ",enableTextSticker:" + z16 + ",enablePictureSticker:" + z17 + ",textBubbleSize:" + size + '!', null);
            RelativeLayout relativeLayout = t4Var.f108368v;
            if ((!z16 || size <= 0) && !z17) {
                relativeLayout.setVisibility(8);
            } else {
                relativeLayout.setVisibility(0);
            }
            t4Var.f108367u1 = 1;
            viewGroup.setVisibility(0);
            viewGroup.animate().translationY(0.0f).setDuration(200L).setListener(null).start();
            ViewGroup viewGroup2 = t4Var.G;
            kotlin.jvm.internal.o.f(viewGroup2, "access$getMenuBeauty$p(...)");
            t4Var.I1(viewGroup2, yc2.r1.V, t4Var.H1() ? "anchorlive.bottom.videosetting.beauty" : "startlive.bottom.videosetting.beauty");
            ViewGroup viewGroup3 = t4Var.B;
            kotlin.jvm.internal.o.f(viewGroup3, "access$getMenuFilter$p(...)");
            t4Var.I1(viewGroup3, yc2.r1.W, t4Var.H1() ? "anchorlive.bottom.videosetting.filter" : "startlive.bottom.videosetting.filter");
            ViewGroup viewGroup4 = t4Var.f108370w;
            kotlin.jvm.internal.o.f(viewGroup4, "access$getMenuMirror$p(...)");
            t4Var.I1(viewGroup4, yc2.r1.X, t4Var.C1());
            ViewGroup viewGroup5 = t4Var.f108362s;
            kotlin.jvm.internal.o.f(viewGroup5, "access$getMenuSwitchCamera$p(...)");
            t4Var.I1(viewGroup5, yc2.r1.Y, t4Var.E1());
            View view = t4Var.R;
            kotlin.jvm.internal.o.f(view, "access$getChangeModeView$p(...)");
            t4Var.I1(view, yc2.r1.f434471x0, null);
            eVar.j(t4Var.H1() ? "anchorlive.bottom.videosetting.makeup" : "startlive.bottom.videosetting.makeup", false);
            com.tencent.mm.plugin.finder.live.widget.id.b(t4Var.f108357p1, 1, null, null, 0L, 14, null);
            com.tencent.mm.plugin.finder.live.widget.qv.b(t4Var.f108359q1, 1, null, null, 0L, 14, null);
            y62.k0 k0Var = (y62.k0) t4Var.T0(y62.k0.class);
            if (k0Var != null) {
                k0Var.O3(1, -1);
            }
            if (relativeLayout.getVisibility() == 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", 1);
                String string3 = jSONObject.toString();
                kotlin.jvm.internal.o.f(string3, "toString(...)");
                if (((zd2.v0) t4Var.P0(zd2.v0.class)).P) {
                    bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    pp2.qa.L6((pp2.qa) mVarC, yc2.i4.A1, string3, null, 4, null);
                } else {
                    bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    pp2.qa qaVar = (pp2.qa) mVarC2;
                    yc2.a1 a1Var = yc2.a1.f433727e;
                    pp2.qa.wf(qaVar, 39L, string3, null, 4, null);
                }
            }
            if (t4Var.V.getVisibility() == 0) {
                eVar.j(t4Var.D1(), false);
            }
            if (t4Var.L.isShown()) {
                eVar.j(t4Var.B1(), false);
            }
            t4Var.w1();
        }
        return oh5.f0.f319900a;
    }
}
