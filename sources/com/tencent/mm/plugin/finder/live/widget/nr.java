package com.tencent.mm.plugin.finder.live.widget;

import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import wq4.oz5;

/* loaded from: classes9.dex */
public final class nr extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ or f112625d;

    /* renamed from: e */
    public final /* synthetic */ int f112626e;

    /* renamed from: f */
    public final /* synthetic */ oz5 f112627f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nr(or orVar, int i16, oz5 oz5Var) {
        super(0);
        this.f112625d = orVar;
        this.f112626e = i16;
        this.f112627f = oz5Var;
    }

    @Override // di5.a
    public Object invoke() {
        or orVar = this.f112625d;
        int i16 = this.f112626e;
        orVar.f112736f = i16;
        oz5 oz5Var = this.f112627f;
        String string = oz5Var.getString(0);
        if (string == null) {
            string = "";
        }
        orVar.f112737g = string;
        String string2 = oz5Var.getString(1);
        orVar.f112738h = string2 != null ? string2 : "";
        ViewGroup viewGroup = orVar.f112734d;
        TextView textView = (TextView) viewGroup.findViewById(R.id.obc);
        com.tencent.mm.ui.oj.o0(textView != null ? textView.getPaint() : null, 0.8f);
        Button button = (Button) viewGroup.findViewById(R.id.l2d);
        orVar.f112741n = button;
        if (button != null) {
            button.setOnClickListener(orVar);
        }
        WeImageView weImageView = (WeImageView) viewGroup.findViewById(R.id.ofa);
        if (weImageView != null) {
            weImageView.setOnClickListener(orVar);
        }
        TextView textView2 = (TextView) viewGroup.findViewById(R.id.l2m);
        orVar.f112742o = textView2;
        if (textView2 != null) {
            textView2.setOnClickListener(orVar);
        }
        TextView textView3 = orVar.f112742o;
        if (textView3 != null) {
            textView3.post(new mr(textView3));
        }
        TextView textView4 = orVar.f112742o;
        com.tencent.mm.ui.oj.o0(textView4 != null ? textView4.getPaint() : null, 0.8f);
        WeImageView weImageView2 = (WeImageView) viewGroup.findViewById(R.id.l2k);
        orVar.f112743p = weImageView2;
        if (weImageView2 != null) {
            weImageView2.setOnClickListener(orVar);
        }
        TextView textView5 = (TextView) viewGroup.findViewById(R.id.l2b);
        orVar.f112744q = textView5;
        if (textView5 != null) {
            textView5.setOnClickListener(orVar);
        }
        TextView textView6 = orVar.f112744q;
        if (textView6 != null) {
            textView6.post(new mr(textView6));
        }
        TextView textView7 = orVar.f112744q;
        com.tencent.mm.ui.oj.o0(textView7 != null ? textView7.getPaint() : null, 0.8f);
        WeImageView weImageView3 = (WeImageView) viewGroup.findViewById(R.id.l2_);
        orVar.f112745r = weImageView3;
        if (weImageView3 != null) {
            weImageView3.setOnClickListener(orVar);
        }
        orVar.f112746s = viewGroup.findViewById(R.id.l2e);
        orVar.f112747t = (TextView) viewGroup.findViewById(R.id.l2i);
        TextView textView8 = (TextView) viewGroup.findViewById(R.id.l2h);
        orVar.f112748u = textView8;
        if (textView8 != null) {
            textView8.setOnClickListener(orVar);
        }
        TextView textView9 = orVar.f112748u;
        if (textView9 != null) {
            textView9.post(new mr(textView9));
        }
        TextView textView10 = orVar.f112748u;
        com.tencent.mm.ui.oj.o0(textView10 != null ? textView10.getPaint() : null, 0.8f);
        WeImageView weImageView4 = (WeImageView) viewGroup.findViewById(R.id.l2f);
        orVar.f112749v = weImageView4;
        if (weImageView4 != null) {
            weImageView4.setOnClickListener(orVar);
        }
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_PRECHECK_BOOLEAN_SYNC, Boolean.FALSE);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
        orVar.f112750w = ((Boolean) objM).booleanValue();
        orVar.b();
        orVar.f();
        orVar.c();
        orVar.e(orVar.f112738h);
        orVar.d();
        viewGroup.setVisibility(0);
        if (orVar.B != 0 && orVar.C != 0) {
            ((yc2.h0) ((pp2.qa) bv4.n0.c(pp2.qa.class))).Pa(6, orVar.B, orVar.C, ph5.c1.j(new oh5.l("name_certification", Integer.valueOf(!orVar.f112751x ? 1 : 0)), new oh5.l("age_certification", Integer.valueOf(!orVar.f112753z ? 1 : 0)), new oh5.l("other_certification", Integer.valueOf(1 ^ (orVar.A ? 1 : 0)))));
        }
        com.tencent.mm.sdk.platformtools.m2.j(orVar.f112735e, "showPrecheckPage userFlag:" + i16 + ", spamRisk:" + ah0.b0.g(oz5Var) + ", hasShowLicense:" + orVar.f112750w + ", realnameCheckFail:" + orVar.f112751x + ", finderRealNameCheckFail:" + orVar.f112752y + ", ageCheckFail:" + orVar.f112753z + ", othersCheckFail:" + orVar.A, null);
        return oh5.f0.f319900a;
    }
}
