package com.tencent.mm.plugin.finder.live.viewmodel;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;
import pp2.qa;
import wq4.oj1;
import y62.zn;

/* loaded from: classes.dex */
public final class o4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w4 f110840d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(w4 w4Var) {
        super(1);
        this.f110840d = w4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException, Resources.NotFoundException {
        oj1 oj1Var;
        cc2.l8 l8Var;
        e6 it = (e6) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("onOptionClick ");
        int i16 = it.f110625a;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", sb6.toString(), null);
        w4 w4Var = this.f110840d;
        boolean z16 = false;
        switch (i16) {
            case 0:
                w4Var.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", "clickBeauty", null);
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                qa.j5((qa) mVarC, yc2.q1.U, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434239e), null, null, null, null, false, 124, null);
                MMActivity mMActivityA3 = w4Var.A3();
                if (mMActivityA3 != null) {
                    d05.z zVar = d05.z.f207384a;
                    ((w7) zVar.a(mMActivityA3).a(w7.class)).B = ((w7) zVar.a(mMActivityA3).a(w7.class)).f111024d;
                }
                zd2.v0 v0Var = (zd2.v0) w4Var.business(zd2.v0.class);
                if (v0Var != null && !v0Var.W4() && !v0Var.Q4()) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("PARAM_FINDER_LIVE_CAMERA_OPT_SCENE", 0);
                    w4Var.L3(aj0.b.Y2, bundle);
                }
                if (!((zd2.v0) w4Var.business(zd2.v0.class)).Y3()) {
                    xc2.e.b(xc2.e.f422337a, "startlive.bottom.videosetting", false, false, 6, null);
                    break;
                } else {
                    xc2.e.b(xc2.e.f422337a, "startlive.bottom.audiosetting", false, false, 6, null);
                    break;
                }
                break;
            case 1:
                w4Var.Q3();
                break;
            case 2:
                w4Var.getClass();
                d72.b.M3(w4Var, aj0.b.f3810s2, null, 2, null);
                break;
            case 3:
                w4Var.getClass();
                xc2.e.b(xc2.e.f422337a, "startlive.bottom.shopping", false, false, 6, null);
                aj0.b bVar = aj0.b.Z1;
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("PARAM_FINDER_LIVE_SHOPPING_SOURCE_CLICK", true);
                w4Var.L3(bVar, bundle2);
                break;
            case 4:
                zn znVar = (zn) w4Var.controller(zn.class);
                if (znVar != null) {
                    znVar.P3();
                    break;
                }
                break;
            case 5:
                ld2.u.p(w4Var, null, null, new n4(w4Var, null), 3, null);
                break;
            case 6:
                w4Var.R3();
                break;
            case 7:
                com.tencent.mm.sdk.platformtools.m2.j(w4Var.f111015m, "clickPromotion", null);
                d72.b.M3(w4Var, aj0.b.B2, null, 2, null);
                w62.c.b(w62.c.f389175a, w4Var.getStore().getLiveRoomData(), 2, 0, null, 0, 28, null);
                xc2.e.b(xc2.e.f422337a, "startlive.bottom.link", false, false, 6, null);
                break;
            case 8:
                Context contextB3 = w4Var.B3();
                d05.z zVar2 = d05.z.f207384a;
                if (!(contextB3 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                t5 t5Var = (t5) zVar2.a((AppCompatActivity) contextB3).a(t5.class);
                cc2.p8 p8Var = t5Var.f110961e;
                com.tencent.mm.plugin.finder.live.widget.w3 w3Var = (p8Var == null || (l8Var = p8Var.f22527g) == null) ? null : l8Var.f22422b;
                if (w3Var == null) {
                    Activity context = t5Var.getContext();
                    View viewFindViewById = t5Var.getContext().findViewById(R.id.content);
                    kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
                    w3Var = new com.tencent.mm.plugin.finder.live.widget.w3(context, (ViewGroup) viewFindViewById, null, 4, null);
                    kotlinx.coroutines.x0 scope = t5Var.getMainScope();
                    kotlin.jvm.internal.o.g(scope, "scope");
                    w3Var.f113501b.setScope(scope);
                    cc2.p8 p8Var2 = t5Var.f110961e;
                    cc2.l8 l8Var2 = p8Var2 != null ? p8Var2.f22527g : null;
                    if (l8Var2 != null) {
                        l8Var2.f22422b = w3Var;
                    }
                }
                tb2.e eVar = t5Var.f110960d;
                if (eVar != null && (oj1Var = ((zd2.f2) eVar.a(zd2.f2.class)).f443767g) != null && oj1Var.getBoolean(1)) {
                    z16 = true;
                }
                if (!z16) {
                    w3Var.f113502c.R();
                    break;
                } else {
                    w3Var.c(true);
                    break;
                }
            case 9:
                if (!md2.k4.f304092a.U1(w4Var.getStore().getLiveRoomData())) {
                    tw4.u7.h(w4Var.B3(), w4Var.B3().getResources().getString(com.tencent.mm.R.string.dk8));
                    break;
                } else {
                    ((zd2.v6) w4Var.business(zd2.v6.class)).f444274g.postValue(new zd2.s6(true, xb5.t.f422309e));
                    break;
                }
            case 10:
                lf0.g gVar = new lf0.g();
                gVar.o("type", 2);
                bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                qa qaVar = (qa) mVarC2;
                yc2.a1 a1Var = yc2.a1.f433727e;
                qa.wf(qaVar, 49L, gVar.toString(), null, 4, null);
                w4Var.S3();
                break;
            case 11:
                Context contextB32 = w4Var.B3();
                d05.z zVar3 = d05.z.f207384a;
                if (!(contextB32 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((t5) zVar3.a((AppCompatActivity) contextB32).a(t5.class)).B3();
                break;
        }
        return oh5.f0.f319900a;
    }
}
