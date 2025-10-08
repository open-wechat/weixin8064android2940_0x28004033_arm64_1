package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.viewmodel.data.business.LiveAnchorSlice;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.thumbplayer.core.common.TPGeneralError;
import dz0.na;
import java.util.HashMap;
import nt0.kc;
import pp2.qa;
import qb2.nc;
import wq4.fv0;
import wq4.gv0;
import wq4.hv0;
import wq4.iv0;

/* loaded from: classes9.dex */
public final class b6 extends UIComponent {

    /* renamed from: d */
    public final String f110507d;

    /* renamed from: e */
    public di5.l f110508e;

    /* renamed from: f */
    public final int f110509f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f110507d = "FinderLivePostSecurityUIC";
        this.f110509f = TPGeneralError.NOT_INIT;
    }

    public final boolean B3(fv0 resp, di5.l afterShowErrPageListener) {
        kotlin.jvm.internal.o.g(resp, "resp");
        kotlin.jvm.internal.o.g(afterShowErrPageListener, "afterShowErrPageListener");
        String str = "[checkSecurityResp] type = " + resp.getInteger(0);
        String str2 = this.f110507d;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        int integer = resp.getInteger(0);
        if (integer == 0) {
            return true;
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (integer == 1) {
            com.tencent.mm.protobuf.g byteString = resp.getByteString(1);
            if (byteString != null) {
                try {
                    iv0 iv0Var = new iv0();
                    iv0Var.parseFrom(byteString.g());
                    D3(iv0Var, afterShowErrPageListener);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.j(str2, "parseFrom Exception = " + e16.getMessage(), null);
                }
            } else {
                f0Var = null;
            }
            if (f0Var != null) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j(str2, "page_wording_buff is empty", null);
            return false;
        }
        if (integer == 2 || integer == 3 || integer == 4) {
            com.tencent.mm.protobuf.g byteString2 = resp.getByteString(1);
            if (byteString2 != null) {
                try {
                    gv0 gv0Var = new gv0();
                    gv0Var.parseFrom(byteString2.g());
                    this.f110508e = afterShowErrPageListener;
                    ((com.tencent.mm.plugin.finder.assist.j0) ((na) bv4.n0.c(na.class))).Mc(getActivity(), null, this.f110509f, gv0Var, Integer.valueOf(resp.getInteger(0)));
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.j(str2, "parseFrom Exception = " + e17.getMessage(), null);
                }
            } else {
                f0Var = null;
            }
            if (f0Var != null) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j(str2, "page_wording_buff is empty", null);
            return false;
        }
        if (integer != 5) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "unknown type", null);
            return true;
        }
        com.tencent.mm.protobuf.g byteString3 = resp.getByteString(1);
        if (byteString3 != null) {
            try {
                hv0 hv0Var = new hv0();
                hv0Var.parseFrom(byteString3.g());
                C3(hv0Var, afterShowErrPageListener);
            } catch (Exception e18) {
                com.tencent.mm.sdk.platformtools.m2.j(str2, "parseFrom Exception = " + e18.getMessage(), null);
            }
        } else {
            f0Var = null;
        }
        if (f0Var != null) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str2, "page_wording_buff is empty", null);
        return false;
    }

    public final void C3(hv0 hv0Var, di5.l lVar) {
        com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(getContext());
        v1Var.i(true);
        v1Var.l(Boolean.TRUE);
        View viewInflate = View.inflate(getContext(), R.layout.axa, null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.ui.widget.RoundedCornerFrameLayout");
        RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) viewInflate;
        TextView textView = (TextView) roundedCornerFrameLayout.findViewById(R.id.icv);
        TextView textView2 = (TextView) roundedCornerFrameLayout.findViewById(R.id.icw);
        TextView textView3 = (TextView) roundedCornerFrameLayout.findViewById(R.id.icu);
        TextView textView4 = (TextView) roundedCornerFrameLayout.findViewById(R.id.ict);
        String string = hv0Var.getString(1);
        textView.setText(string != null ? wk5.i0.r(string, "\\n", "\n", false) : null);
        textView4.setText(hv0Var.getString(3));
        textView3.setText(hv0Var.getString(2));
        textView2.setText(hv0Var.getString(0));
        sj.a(textView2);
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        textView4.setOnClickListener(new u5(v1Var));
        textView3.setOnClickListener(new v5(c0Var, v1Var));
        v1Var.f198628s = new w5(lVar, c0Var);
        v1Var.k(roundedCornerFrameLayout);
        v1Var.q();
    }

    public final void D3(iv0 iv0Var, di5.l lVar) {
        com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(getContext());
        v1Var.i(true);
        v1Var.l(Boolean.TRUE);
        View viewInflate = View.inflate(getContext(), R.layout.axc, null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.ui.widget.RoundedCornerFrameLayout");
        RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) viewInflate;
        TextView textView = (TextView) roundedCornerFrameLayout.findViewById(R.id.icv);
        TextView textView2 = (TextView) roundedCornerFrameLayout.findViewById(R.id.icu);
        TextView textView3 = (TextView) roundedCornerFrameLayout.findViewById(R.id.ict);
        View viewFindViewById = roundedCornerFrameLayout.findViewById(R.id.ics);
        textView.setText(iv0Var.getString(0));
        textView3.setText(iv0Var.getString(2));
        textView2.setText(iv0Var.getString(1));
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        long jC = kc.c();
        viewFindViewById.setOnClickListener(new x5(v1Var));
        textView2.setOnClickListener(new y5(this, v1Var));
        textView3.setOnClickListener(new z5(this, c0Var, v1Var));
        v1Var.f198628s = new a6(this, jC, lVar, c0Var);
        v1Var.k(roundedCornerFrameLayout);
        v1Var.q();
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).mf("168", E3(Boolean.FALSE, 0L));
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.w4((qa) mVarC, yc2.r1.N1, F3("168"), null, "168", null, null, false, 116, null);
        bv4.m mVarC2 = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        qa.w4((qa) mVarC2, yc2.r1.O1, F3("168"), null, "168", null, null, false, 116, null);
    }

    public final String E3(Boolean bool, Long l16) {
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        int i16 = eVar != null ? ((LiveAnchorSlice) eVar.a(LiveAnchorSlice.class)).f110594h : 0;
        tb2.e eVar2 = nc.E;
        long j16 = eVar2 != null ? ((LiveAnchorSlice) eVar2.a(LiveAnchorSlice.class)).f110595i : 0L;
        try {
            lf0.g gVar = new lf0.g();
            gVar.h("finder_username", np2.c.e(getContext()));
            gVar.o("entrance_type", i16);
            gVar.p("entrance_id", j16);
            if (kotlin.jvm.internal.o.b(bool, Boolean.TRUE)) {
                gVar.h("staytime", l16);
            }
            String string = gVar.toString();
            kotlin.jvm.internal.o.d(string);
            return string;
        } catch (Exception unused) {
            return "{}";
        }
    }

    public final HashMap F3(String str) {
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        int i16 = eVar != null ? ((LiveAnchorSlice) eVar.a(LiveAnchorSlice.class)).f110594h : 0;
        tb2.e eVar2 = nc.E;
        long j16 = eVar2 != null ? ((LiveAnchorSlice) eVar2.a(LiveAnchorSlice.class)).f110595i : 0L;
        HashMap map = new HashMap();
        map.put("page_id", str);
        map.put("fidner_username", np2.c.e(getContext()));
        map.put("entrance_type", String.valueOf(i16));
        map.put("entrance_id", String.valueOf(j16));
        return map;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f110507d, "requestCode:" + i16 + ", resultCode:" + i17, null);
        if (i16 == this.f110509f) {
            if (i17 == -1) {
                di5.l lVar = this.f110508e;
                if (lVar != null) {
                    lVar.invoke(Boolean.TRUE);
                    return;
                }
                return;
            }
            di5.l lVar2 = this.f110508e;
            if (lVar2 != null) {
                lVar2.invoke(Boolean.FALSE);
            }
        }
    }
}
