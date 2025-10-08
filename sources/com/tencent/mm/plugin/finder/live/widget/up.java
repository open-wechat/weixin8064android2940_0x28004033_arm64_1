package com.tencent.mm.plugin.finder.live.widget;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveLocationView;
import com.tencent.mm.ui.MMActivity;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.a72;
import wq4.o60;

/* loaded from: classes2.dex */
public final class up implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dq f113338d;

    public up(dq dqVar) {
        this.f113338d = dqVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) throws JSONException {
        Intent intent;
        b32.j1 j1Var;
        Intent intent2;
        Intent intent3;
        Intent intent4;
        Intent intent5;
        a72 a72Var = (a72) obj;
        dq dqVar = this.f113338d;
        b32.j1 j1Var2 = dqVar.f111613m;
        if (j1Var2 == null) {
            MMActivity mMActivityA3 = dqVar.A3();
            if (mMActivityA3 != null && (intent5 = mMActivityA3.getIntent()) != null) {
                intent5.putExtra("saveLocation", false);
            }
            MMActivity mMActivityA32 = dqVar.A3();
            if (mMActivityA32 != null && (intent4 = mMActivityA32.getIntent()) != null) {
                intent4.putExtra("show_city", false);
            }
            MMActivity mMActivityA33 = dqVar.A3();
            if (mMActivityA33 != null && (intent3 = mMActivityA33.getIntent()) != null) {
                intent3.putExtra("poi_show_none", true);
            }
            MMActivity mMActivityA34 = dqVar.A3();
            if (mMActivityA34 != null && (intent2 = mMActivityA34.getIntent()) != null) {
                intent2.putExtra("can_show_create_poi_tips", false);
            }
            MMActivity mMActivityA35 = dqVar.A3();
            View viewF3 = dqVar.F3(R.id.l0q);
            if (mMActivityA35 != null && viewF3 != null) {
                b32.j1 j1Var3 = (b32.j1) d05.u.f207372a.a(b32.j1.class);
                um2.b bVar = (um2.b) j1Var3;
                bVar.f374328d = mMActivityA35;
                bVar.f374329e = (FinderLiveLocationView) viewF3;
                bVar.f374330f = 20000;
                dqVar.f111613m = j1Var3;
            }
            b32.j1 j1Var4 = dqVar.f111613m;
            if (j1Var4 != null) {
                ((um2.b) j1Var4).a().setIconColor(dqVar.B3().getResources().getColor(R.color.f35393an));
            }
            b32.j1 j1Var5 = dqVar.f111613m;
            if (j1Var5 != null) {
                ((um2.b) j1Var5).a().setTextColor(dqVar.B3().getResources().getColor(R.color.f35393an));
            }
            b32.j1 j1Var6 = dqVar.f111613m;
            if (j1Var6 != null) {
                ((um2.b) j1Var6).a().setDefaultStateIconColor(dqVar.B3().getResources().getColor(R.color.BW_100_Alpha_0_8));
            }
            b32.j1 j1Var7 = dqVar.f111613m;
            if (j1Var7 != null) {
                ((um2.b) j1Var7).a().setDefaultStateTextColor(dqVar.B3().getResources().getColor(R.color.f35393an));
            }
            b32.j1 j1Var8 = dqVar.f111613m;
            if (j1Var8 != null) {
                ((um2.b) j1Var8).a().setDefaultLoadingPBarColor(dqVar.B3().getResources().getColor(R.color.f35393an));
            }
            b32.j1 j1Var9 = dqVar.f111613m;
            if (j1Var9 != null) {
                ((um2.b) j1Var9).a().setDefaultLoadingTipColor(dqVar.B3().getResources().getColor(R.color.f35393an));
            }
            MMActivity mMActivityA36 = dqVar.A3();
            if (mMActivityA36 != null && (intent = mMActivityA36.getIntent()) != null && (j1Var = dqVar.f111613m) != null) {
                ((um2.b) j1Var).c(intent, new Bundle());
            }
            b32.j1 j1Var10 = dqVar.f111613m;
            if (j1Var10 != null) {
                ((um2.b) j1Var10).a().b(R.raw.finder_live_icon_location_loading);
            }
            ah0.v.J(null, new tp(a72Var, dqVar));
        } else {
            um2.b bVar2 = (um2.b) j1Var2;
            bVar2.f374331g = a72Var;
            bVar2.d(true);
        }
        Object objO3 = dq.O3(dqVar, ((kotlinx.coroutines.flow.g3) ((zd2.x0) dqVar.business(zd2.x0.class)).D).getValue() == o60.CREATELIVEPAGEMODE_SIMPLE_MODE, a72Var, continuation);
        return objO3 == uh5.a.f373049d ? objO3 : oh5.f0.f319900a;
    }
}
