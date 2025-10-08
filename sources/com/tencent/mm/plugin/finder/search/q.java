package com.tencent.mm.plugin.finder.search;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.List;
import wq4.wl2;

/* loaded from: classes2.dex */
public final class q extends androidx.recyclerview.widget.c2 implements pp2.q4 {

    /* renamed from: d */
    public final boolean f118378d;

    /* renamed from: e */
    public final /* synthetic */ FinderContactSearchUI f118379e;

    public q(FinderContactSearchUI finderContactSearchUI, boolean z16) {
        this.f118379e = finderContactSearchUI;
        this.f118378d = z16;
    }

    public static void v(q qVar, androidx.recyclerview.widget.h3 h3Var, int i16, boolean z16, int i17, Object obj) {
        FinderContactSearchUI finderContactSearchUI = qVar.f118379e;
        Object obj2 = finderContactSearchUI.f118080w.get(i16);
        kotlin.jvm.internal.o.f(obj2, "get(...)");
        wl2 wl2Var = (wl2) obj2;
        FinderContactSearchUI finderContactSearchUI2 = qVar.f118379e;
        FinderContact finderContact = (FinderContact) wl2Var.getCustom(0);
        FinderContactSearchUI.T6(finderContactSearchUI2, finderContact != null ? finderContact.getUsername() : null, i16, 0, 4, null);
        kotlin.jvm.internal.o.e(h3Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.search.FinderMixSearchContactItemHolder");
        ((u2) h3Var).j(wl2Var, new n(finderContactSearchUI, i16), new o(finderContactSearchUI), i16 != 0);
        View view = h3Var.itemView;
        View viewFindViewById = view.findViewById(R.id.ffc);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        FinderLiveOnliveWidget finderLiveOnliveWidget = (FinderLiveOnliveWidget) viewFindViewById;
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(finderLiveOnliveWidget, "living_label");
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        Object tag = view.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderSearchInfo");
        wl2 wl2Var2 = (wl2) tag;
        h0Var.f292782d = wl2Var2;
        FinderContact finderContact2 = (FinderContact) wl2Var2.getCustom(0);
        if (finderContact2 != null && finderContact2.getLiveStatus() == 1) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(finderLiveOnliveWidget, 40, 26236);
            yc2.m1 m1Var = yc2.m1.f434097d;
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            oh5.l[] lVarArr = new oh5.l[5];
            lVarArr[0] = new oh5.l("feed_id", "0");
            lVarArr[1] = new oh5.l("live_id", "");
            lVarArr[2] = new oh5.l("comment_scene", "temp_3");
            FinderContact finderContact3 = (FinderContact) ((wl2) h0Var.f292782d).getCustom(0);
            lVarArr[3] = new oh5.l("finder_username", finderContact3 != null ? finderContact3.getUsername() : null);
            lVarArr[4] = new oh5.l("session_buffer", " ");
            ((kq1.a) vVar).Xd(finderLiveOnliveWidget, ph5.c1.j(lVarArr));
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(finderLiveOnliveWidget, new p(h0Var));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f118379e.f118080w.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 holder, int i16, List payloads) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        v(this, holder, i16, false, 4, null);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        AppCompatActivity context = this.f118379e.getContext();
        kotlin.jvm.internal.o.d(context);
        LayoutInflater layoutInflater = context.getLayoutInflater();
        boolean z16 = this.f118378d;
        View viewInflate = layoutInflater.inflate(z16 ? R.layout.afj : R.layout.afi, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new u2(viewInflate, true, !z16, false, 8, null);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        v(this, holder, i16, false, 4, null);
    }
}
