package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import wq4.az2;
import wq4.gk1;
import wq4.hk1;
import wq4.ny2;
import wq4.t96;
import wq4.zw2;

/* loaded from: classes3.dex */
public final class d4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f111531d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f111532e;

    public d4(r4 r4Var, Context context) {
        this.f111531d = r4Var;
        this.f111532e = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FinderJumpInfo finderJumpInfo;
        t96 t96Var;
        t96 t96Var2;
        t96 t96Var3;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorGameTogetherWidget$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r4 r4Var = this.f111531d;
        hk1 hk1Var = r4Var.f112997j;
        String string = (hk1Var == null || (t96Var3 = (t96) hk1Var.getCustom(1)) == null) ? null : t96Var3.getString(0);
        if (string == null || string.length() == 0) {
            j11.w0 w0Var = new j11.w0();
            h21.e3 e3Var = h21.e3.POPUP;
            w0Var.R = e3Var;
            w0Var.S = e3Var;
            bv4.m mVarC = bv4.n0.c(dz0.pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            dz0.pa paVar = (dz0.pa) mVarC;
            Context context = this.f111532e;
            hk1 hk1Var2 = r4Var.f112997j;
            if (hk1Var2 == null || (t96Var = (t96) hk1Var2.getCustom(1)) == null || (finderJumpInfo = (FinderJumpInfo) t96Var.getCustom(2)) == null) {
                finderJumpInfo = new FinderJumpInfo();
            }
            dz0.pa.Y6(paVar, context, finderJumpInfo, w0Var, 0, null, 24, null);
        } else {
            Intent intent = new Intent();
            hk1 hk1Var3 = r4Var.f112997j;
            intent.putExtra("rawUrl", (hk1Var3 == null || (t96Var2 = (t96) hk1Var3.getCustom(1)) == null) ? null : t96Var2.getString(0));
            oq4.l.j(this.f111532e, "webview", ".ui.tools.WebViewUI", intent, null);
        }
        if (r4Var.g()) {
            gk1 gk1Var = ((zd2.v0) r4Var.f112990c.S0().a(zd2.v0.class)).f444216s2;
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC2;
            yc2.i4 i4Var = yc2.i4.f434023u1;
            lf0.g gVar = new lf0.g();
            gVar.o("result", 3);
            gVar.h("appid", gk1Var != null ? gk1Var.getString(2) : null);
            md2.k4 k4Var = md2.k4.f304092a;
            az2 az2Var = ((zd2.v0) r4Var.f112990c.P0(zd2.v0.class)).V5;
            gVar.o("game_type", k4Var.i3(az2Var != null ? az2Var.getInteger(2) : 0));
            pp2.qa.L6(qaVar, i4Var, gVar.toString(), null, 4, null);
        } else {
            ny2 ny2Var = (ny2) ((kotlinx.coroutines.flow.g3) ((zd2.z0) r4Var.f112990c.P0(zd2.z0.class)).f444365i).getValue();
            zw2 zw2Var = ny2Var != null ? (zw2) ny2Var.getCustom(1) : null;
            com.tencent.mm.plugin.finder.assist.x2 x2Var = com.tencent.mm.plugin.finder.assist.x2.f97169a;
            lf0.g gVar2 = new lf0.g();
            gVar2.o("result", 3);
            gVar2.h("appid", zw2Var != null ? zw2Var.getString(0) : null);
            gVar2.o("game_type", 2 - (zw2Var != null ? zw2Var.getInteger(13) : 0));
            x2Var.d(22, gVar2);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorGameTogetherWidget$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
