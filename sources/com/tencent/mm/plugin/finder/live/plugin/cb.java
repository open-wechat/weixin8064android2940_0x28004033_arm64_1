package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;

/* loaded from: classes3.dex */
public final class cb extends i {

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f106210p;

    /* renamed from: q, reason: collision with root package name */
    public final String f106211q;

    /* renamed from: r, reason: collision with root package name */
    public final LiveBottomSheetPanel f106212r;

    /* renamed from: s, reason: collision with root package name */
    public final Button f106213s;

    /* renamed from: t, reason: collision with root package name */
    public final Button f106214t;

    /* renamed from: u, reason: collision with root package name */
    public final TextView f106215u;

    /* renamed from: v, reason: collision with root package name */
    public final TextView f106216v;

    /* renamed from: w, reason: collision with root package name */
    public final View f106217w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f106210p = statusMonitor;
        this.f106211q = "FinderLiveBottomTipPlugin";
        View viewFindViewById = root.findViewById(R.id.eqq);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f106217w = viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.eqr);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        LiveBottomSheetPanel liveBottomSheetPanel = (LiveBottomSheetPanel) viewFindViewById2;
        this.f106212r = liveBottomSheetPanel;
        View viewFindViewById3 = root.findViewById(R.id.eqn);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        View viewFindViewById4 = root.findViewById(R.id.eqo);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f106213s = (Button) viewFindViewById4;
        View viewFindViewById5 = root.findViewById(R.id.eqp);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f106214t = (Button) viewFindViewById5;
        View viewFindViewById6 = root.findViewById(R.id.eqt);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f106215u = (TextView) viewFindViewById6;
        View viewFindViewById7 = root.findViewById(R.id.eqs);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f106216v = (TextView) viewFindViewById7;
        liveBottomSheetPanel.setTranslationY(com.tencent.mm.ui.nk.b(root.getContext()).y);
        ViewGroup.LayoutParams layoutParams = ((RelativeLayout) viewFindViewById3).getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        ((RelativeLayout.LayoutParams) layoutParams).bottomMargin += com.tencent.mm.ui.nk.c(root.getContext());
        liveBottomSheetPanel.setOnVisibilityListener(new za(this));
        viewFindViewById.setOnClickListener(new ab(this));
    }

    @Override // aj0.a
    public boolean B0() {
        if (u0() != 0) {
            return false;
        }
        LiveBottomSheetPanel.b(this.f106212r, null, 1, null);
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        if (!((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            super.K0(i16);
        } else {
            this.f3734d.setVisibility(8);
            com.tencent.mm.sdk.platformtools.m2.s(this.f106211q, "setVisible return for isTeenMode", null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void s1(Button button) {
        button.setBackground(button.getContext().getResources().getDrawable(R.drawable.f37860jk));
        button.setTextColor(button.getContext().getResources().getColor(R.color.f35675io));
    }

    public final void t1(Button button) {
        button.setBackground(button.getContext().getResources().getDrawable(R.drawable.f37871jy));
        button.setTextColor(button.getContext().getResources().getColor(R.color.aax));
    }

    public final void u1(int i16, View.OnClickListener onClickListener, View.OnClickListener onClickListener2) throws Resources.NotFoundException {
        K0(0);
        ViewGroup viewGroup = this.f3734d;
        String string = viewGroup.getContext().getResources().getString(R.string.f47688ea0);
        TextView textView = this.f106215u;
        textView.setText(string);
        String string2 = viewGroup.getContext().getResources().getString(R.string.e_z);
        TextView textView2 = this.f106216v;
        textView2.setText(string2);
        String string3 = viewGroup.getContext().getResources().getString(R.string.e_y);
        Button button = this.f106213s;
        button.setText(string3);
        String string4 = viewGroup.getContext().getResources().getString(R.string.f47689ea1);
        Button button2 = this.f106214t;
        button2.setText(string4);
        button.setBackground(viewGroup.getContext().getResources().getDrawable(R.drawable.f38497a10));
        button2.setBackground(viewGroup.getContext().getResources().getDrawable(R.drawable.a0r));
        if (i16 == 0) {
            textView.setText(viewGroup.getContext().getResources().getString(R.string.dnk));
            textView2.setText(viewGroup.getContext().getResources().getString(R.string.dnj));
            button.setText(viewGroup.getContext().getResources().getString(R.string.dnr));
            button2.setText(viewGroup.getContext().getResources().getString(R.string.dna));
            s1(button);
            t1(button2);
        } else if (i16 == 1) {
            textView.setText(viewGroup.getContext().getResources().getString(R.string.f47688ea0));
            textView2.setText(viewGroup.getContext().getResources().getString(R.string.e_z));
            button.setText(viewGroup.getContext().getResources().getString(R.string.e_y));
            button2.setText(viewGroup.getContext().getResources().getString(R.string.f47689ea1));
            t1(button);
            s1(button2);
        } else if (i16 == 2) {
            textView.setText(viewGroup.getContext().getResources().getString(R.string.e_x));
            textView2.setText(viewGroup.getContext().getResources().getString(R.string.e_w));
            button.setText(viewGroup.getContext().getResources().getString(R.string.e_y));
            button2.setText(viewGroup.getContext().getResources().getString(R.string.f47689ea1));
            t1(button);
            s1(button2);
        }
        if (this.f106210p.getLiveRole() == 0) {
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            yc2.j4[] j4VarArr = yc2.j4.f434053d;
            oh5.l lVar = new oh5.l("red_packet_err_type", 3);
            yc2.k4 k4Var = yc2.k4.f434067e;
            ((kq1.a) vVar).hc("finder_live_red_packet_hold_up", viewGroup, ph5.c1.j(lVar, new oh5.l("cur_red_packet_source", -1)), 25561);
        }
        button.setOnClickListener(onClickListener);
        button2.setOnClickListener(onClickListener2);
        this.f106212r.post(new bb(this));
    }
}
