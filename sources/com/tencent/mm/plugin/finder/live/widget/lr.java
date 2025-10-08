package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.LinkedList;
import wq4.gu1;
import wq4.hu1;
import wq4.k47;

/* loaded from: classes3.dex */
public final class lr extends d0 {
    public final String H;
    public WxRecyclerView I;

    /* renamed from: J */
    public k47 f112436J;
    public final oh5.g K;
    public final oh5.g L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lr(Context context) {
        super(context, false, null, 0.0f, 12, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.H = "FinderLivePostSubModePanel";
        this.f112436J = k47.FinderLiveMode_Unknown;
        this.K = oh5.h.a(fr.f111829d);
        this.L = oh5.h.a(new kr(context, this));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        WxRecyclerView wxRecyclerView = (WxRecyclerView) rootView.findViewById(R.id.qs6);
        this.I = wxRecyclerView;
        if (wxRecyclerView != null) {
            wxRecyclerView.setAdapter((jr) ((oh5.n) this.L).getValue());
        }
        WxRecyclerView wxRecyclerView2 = this.I;
        Context context = this.f111497e;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.setLayoutManager(new LinearLayoutManager(context));
        }
        M(context.getDrawable(R.drawable.clh));
        P();
    }

    public final LinkedList Q() {
        return (LinkedList) ((oh5.n) this.K).getValue();
    }

    public final void R(gu1 modeInfo) throws Resources.NotFoundException {
        kotlinx.coroutines.flow.i2 i2Var;
        hu1 hu1Var;
        kotlinx.coroutines.flow.i2 i2Var2;
        hu1 hu1Var2;
        kotlin.jvm.internal.o.g(modeInfo, "modeInfo");
        Q().clear();
        k47 k47VarA = k47.a(modeInfo.getInteger(0));
        if (k47VarA == null) {
            k47VarA = k47.FinderLiveMode_Unknown;
        }
        this.f112436J = k47VarA;
        qb2.nc ncVar = qb2.nc.f334681a;
        zd2.z0 z0Var = (zd2.z0) ncVar.i(zd2.z0.class);
        Integer numValueOf = (z0Var == null || (i2Var2 = z0Var.f444362f) == null || (hu1Var2 = (hu1) ((kotlinx.coroutines.flow.g3) i2Var2).getValue()) == null) ? null : Integer.valueOf(hu1Var2.getInteger(1));
        zd2.z0 z0Var2 = (zd2.z0) ncVar.i(zd2.z0.class);
        Integer numValueOf2 = (z0Var2 == null || (i2Var = z0Var2.f444362f) == null || (hu1Var = (hu1) ((kotlinx.coroutines.flow.g3) i2Var).getValue()) == null) ? null : Integer.valueOf(hu1Var.getInteger(0));
        com.tencent.mm.sdk.platformtools.m2.j(this.H, "[openPanel] curLiveMode:" + numValueOf2 + ", curSubMode:" + numValueOf + ", clickLiveMode:" + this.f112436J + ",click_sub_mode:" + modeInfo.getInteger(3), null);
        boolean z16 = numValueOf2 != null && numValueOf2.intValue() == this.f112436J.f402894d;
        O(y());
        int iOrdinal = this.f112436J.ordinal();
        Context context = this.f111497e;
        if (iOrdinal == 1) {
            lf0.g gVar = new lf0.g();
            gVar.o("type", 6);
            gVar.h("game_id", null);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.a1 a1Var = yc2.a1.f433727e;
            pp2.qa.wf(qaVar, 47L, gVar.toString(), null, 4, null);
            if (ah0.v.y(modeInfo.getInteger(3), 8)) {
                LinkedList linkedListQ = Q();
                String string = context.getString(R.string.epw);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                String string2 = context.getString(R.string.eq_);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                linkedListQ.add(new er(8, string, string2, z16 && numValueOf != null && numValueOf.intValue() == 8, false, "startlive.mode.audio.ktv", 16, null));
            }
            if (ah0.v.y(modeInfo.getInteger(3), 1)) {
                LinkedList linkedListQ2 = Q();
                String string3 = context.getString(R.string.m05);
                kotlin.jvm.internal.o.f(string3, "getString(...)");
                String string4 = context.getString(R.string.m06);
                kotlin.jvm.internal.o.f(string4, "getString(...)");
                linkedListQ2.add(new er(1, string3, string4, z16 && numValueOf != null && numValueOf.intValue() == 1, false, null, 48, null));
            }
            if (ah0.v.y(modeInfo.getInteger(3), 2)) {
                LinkedList linkedListQ3 = Q();
                String string5 = context.getString(R.string.m03);
                kotlin.jvm.internal.o.f(string5, "getString(...)");
                String string6 = context.getString(R.string.m04);
                kotlin.jvm.internal.o.f(string6, "getString(...)");
                linkedListQ3.add(new er(2, string5, string6, z16 && numValueOf != null && numValueOf.intValue() == 2, false, null, 48, null));
            }
        } else {
            if (iOrdinal != 3) {
                return;
            }
            lf0.g gVar2 = new lf0.g();
            gVar2.o("type", 2);
            gVar2.h("game_id", null);
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            pp2.qa qaVar2 = (pp2.qa) mVarC2;
            yc2.a1 a1Var2 = yc2.a1.f433727e;
            pp2.qa.wf(qaVar2, 47L, gVar2.toString(), null, 4, null);
            if (ah0.v.y(modeInfo.getInteger(3), 1)) {
                LinkedList linkedListQ4 = Q();
                String string7 = context.getString(R.string.m0c);
                kotlin.jvm.internal.o.f(string7, "getString(...)");
                String string8 = context.getString(R.string.m0d);
                kotlin.jvm.internal.o.f(string8, "getString(...)");
                linkedListQ4.add(new er(1, string7, string8, z16 && numValueOf != null && numValueOf.intValue() == 1, false, null, 48, null));
            }
            if (ah0.v.y(modeInfo.getInteger(3), 2)) {
                x52.nl nlVar = x52.nl.f420402a;
                if (((Number) ((o32.g) ((oh5.n) x52.nl.f420493l2).getValue()).p()).intValue() == 1 && !com.tencent.mm.ui.qk.e()) {
                    LinkedList linkedListQ5 = Q();
                    String string9 = context.getString(R.string.m0a);
                    kotlin.jvm.internal.o.f(string9, "getString(...)");
                    String string10 = context.getString(R.string.m0b);
                    kotlin.jvm.internal.o.f(string10, "getString(...)");
                    boolean z17 = z16 && numValueOf != null && numValueOf.intValue() == 2;
                    zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
                    linkedListQ5.add(new er(2, string9, string10, z17, v0Var != null && v0Var.f444256y4 == 0, null, 32, null));
                }
            }
        }
        ((jr) ((oh5.n) this.L).getValue()).notifyDataSetChanged();
        d0.J(this, null, false, 0, 7, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.dla;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public View r(md2.n4 uiMode) {
        kotlin.jvm.internal.o.g(uiMode, "uiMode");
        return LayoutInflater.from(this.f111497e).inflate(R.layout.dla, (ViewGroup) m(), false);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int w() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public String y() {
        int iOrdinal = this.f112436J.ordinal();
        Context context = this.f111497e;
        if (iOrdinal == 1) {
            String string = context.getString(R.string.m0e);
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        if (iOrdinal != 3) {
            return "";
        }
        String string2 = context.getString(R.string.m0_);
        kotlin.jvm.internal.o.d(string2);
        return string2;
    }
}
