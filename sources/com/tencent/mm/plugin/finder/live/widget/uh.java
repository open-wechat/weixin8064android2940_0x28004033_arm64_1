package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveNewFansClubAnnouncementView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.ba1;
import wq4.e70;
import wq4.ij1;
import wq4.oj1;

/* loaded from: classes.dex */
public final class uh extends z7 {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f113307t = 0;

    /* renamed from: h, reason: collision with root package name */
    public di5.a f113308h;

    /* renamed from: i, reason: collision with root package name */
    public View f113309i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f113310m;

    /* renamed from: n, reason: collision with root package name */
    public final ge2.a f113311n;

    /* renamed from: o, reason: collision with root package name */
    public hh f113312o;

    /* renamed from: p, reason: collision with root package name */
    public ah f113313p;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.v1 f113314q;

    /* renamed from: r, reason: collision with root package name */
    public final FinderLiveNewFansClubAnnouncementView f113315r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f113316s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uh(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.aqj, (ViewGroup) this, true);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f113309i = viewInflate;
        this.f113310m = (TextView) viewInflate.findViewById(R.id.dqw);
        WxRecyclerView wxRecyclerView = (WxRecyclerView) this.f113309i.findViewById(R.id.dqu);
        ge2.a aVar = new ge2.a(new ArrayList());
        this.f113311n = aVar;
        View viewFindViewById = this.f113309i.findViewById(R.id.dqg);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        FinderLiveNewFansClubAnnouncementView finderLiveNewFansClubAnnouncementView = (FinderLiveNewFansClubAnnouncementView) viewFindViewById;
        this.f113315r = finderLiveNewFansClubAnnouncementView;
        View viewFindViewById2 = this.f113309i.findViewById(R.id.fcy);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f113316s = oh5.h.a(new qh(this));
        View viewFindViewById3 = this.f113309i.findViewById(R.id.dsa);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        com.tencent.mm.ui.sj.a((TextView) viewFindViewById3);
        this.f113309i.findViewById(R.id.dqv).setOnClickListener(new ih(this));
        this.f113309i.findViewById(R.id.ds7).setOnClickListener(new jh(this));
        this.f113309i.findViewById(R.id.ds9).setOnClickListener(new kh(this));
        wxRecyclerView.setAdapter(aVar);
        wxRecyclerView.setLayoutManager(new LinearLayoutManager(context));
        wxRecyclerView.N(new lh(context));
        finderLiveNewFansClubAnnouncementView.setShowEditPanel(new mh(this));
        View viewFindViewById4 = this.f113309i.findViewById(R.id.ds8);
        ViewGroup.LayoutParams layoutParams = viewFindViewById4.getLayoutParams();
        layoutParams.height = getNO_KEY_BROAD_HEIGHT();
        viewFindViewById4.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final nh getModifyBottomPage() {
        return (nh) ((oh5.n) this.f113316s).getValue();
    }

    private final int getNO_KEY_BROAD_HEIGHT() {
        return this.f113309i.getContext().getResources().getConfiguration().orientation == 2 ? com.tencent.mm.ui.nk.b(this.f113309i.getContext()).y - com.tencent.mm.ui.nk.h(this.f113309i.getContext()) : com.tencent.mm.ui.lk.a(getContext(), 502);
    }

    public final void c(com.tencent.mm.ui.widget.dialog.v1 v1Var) {
        oj1 oj1Var;
        oj1 oj1Var2;
        this.f113314q = v1Var;
        md2.k4.f304092a.Q2(this);
        if (v1Var != null) {
            v1Var.h(getModifyBottomPage());
        }
        e();
        d();
        qb2.nc ncVar = qb2.nc.f334681a;
        tb2.e eVar = qb2.nc.E;
        Object objP = ((o32.g) ((oh5.n) x52.nl.f420607z4).getValue()).p();
        boolean zB = false;
        wq4.um umVar = null;
        if (!(((Number) objP).intValue() != -1)) {
            objP = null;
        }
        Integer num = (Integer) objP;
        if (num != null) {
            int iIntValue = num.intValue();
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "[isFansAnnouncementOpen] config = " + iIntValue, null);
            if (iIntValue == 1) {
                zB = true;
            }
        } else {
            Boolean boolValueOf = (eVar == null || (oj1Var = ((zd2.f2) eVar.a(zd2.f2.class)).f443767g) == null) ? null : Boolean.valueOf(oj1Var.getBoolean(8));
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "[isFansAnnouncementOpen] svr = " + boolValueOf, null);
            zB = kotlin.jvm.internal.o.b(boolValueOf, Boolean.TRUE);
        }
        FinderLiveNewFansClubAnnouncementView finderLiveNewFansClubAnnouncementView = this.f113315r;
        if (!zB) {
            finderLiveNewFansClubAnnouncementView.setVisibility(8);
            return;
        }
        zd2.f2 f2Var = (zd2.f2) ncVar.i(zd2.f2.class);
        if (f2Var != null && (oj1Var2 = f2Var.f443767g) != null) {
            umVar = (wq4.um) oj1Var2.getCustom(7);
        }
        finderLiveNewFansClubAnnouncementView.b(umVar);
    }

    public final void d() {
        List<ij1> list;
        e70 e70Var;
        Object next;
        ba1 ba1Var;
        ge2.a aVar = this.f113311n;
        List data = aVar.getData();
        data.clear();
        qb2.nc ncVar = qb2.nc.f334681a;
        zd2.f2 f2Var = (zd2.f2) ncVar.i(zd2.f2.class);
        LinkedList list2 = (f2Var == null || (ba1Var = f2Var.f443772o) == null) ? null : ba1Var.getList(0);
        zd2.f2 f2Var2 = (zd2.f2) ncVar.i(zd2.f2.class);
        if (f2Var2 != null && (list = f2Var2.f443771n) != null) {
            for (ij1 ij1Var : list) {
                if (list2 != null) {
                    Iterator it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (kotlin.jvm.internal.o.b(((e70) next).getString(0), ij1Var.getString(0))) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    e70Var = (e70) next;
                } else {
                    e70Var = null;
                }
                data.add(new ge2.d(ij1Var, e70Var));
            }
        }
        aVar.notifyDataSetChanged();
        aVar.f20416o = new th(this);
    }

    public final void e() {
        String string;
        oj1 oj1Var;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = getContext();
        zd2.f2 f2Var = (zd2.f2) qb2.nc.f334681a.i(zd2.f2.class);
        if (f2Var == null || (oj1Var = f2Var.f443767g) == null || (string = oj1Var.getString(0)) == null) {
            string = "";
        }
        ((w90.e) xVar).getClass();
        this.f113310m.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string));
    }

    public final ge2.a getAdapter() {
        return this.f113311n;
    }

    public final di5.a getBackClickListener() {
        return this.f113308h;
    }

    public final View getRoot() {
        return this.f113309i;
    }

    public final void setBackClickListener(di5.a aVar) {
        this.f113308h = aVar;
    }

    public final void setRoot(View view) {
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.f113309i = view;
    }
}
