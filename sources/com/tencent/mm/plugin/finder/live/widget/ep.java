package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import wq4.go1;

/* loaded from: classes3.dex */
public final class ep extends d0 {
    public final String H;
    public ViewPager I;

    /* renamed from: J */
    public ap f111710J;
    public View K;
    public final oh5.g L;
    public final String M;
    public go1 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ep(Context context) {
        super(context, false, null, 0.75f, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.H = "FinderLivePostGameChoosePanel";
        this.L = oh5.h.a(new cp(context));
        this.M = "https://channels-aladin.wxqcloud.qq.com/aladin/html/df473215-ad02-4fc8-af49-98fcaa3e8593.html?immersiveUIStyle=0&hexBackgroundColor=FFFFFF#/?rd=wechat_redirect";
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(R.id.qs0);
        this.K = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new dp(this));
        }
        M(this.f111497e.getDrawable(R.drawable.clh));
        this.I = (ViewPager) rootView.findViewById(R.id.p1t);
        ap apVar = new ap(this);
        this.f111710J = apVar;
        ViewPager viewPager = this.I;
        if (viewPager != null) {
            viewPager.setAdapter(apVar);
        }
        TabLayout tabLayout = (TabLayout) rootView.findViewById(R.id.nv8);
        if (tabLayout != null) {
            tabLayout.setupWithViewPager(this.I);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void H() throws Resources.NotFoundException {
        ip ipVar = (ip) ((oh5.n) this.L).getValue();
        com.tencent.mm.plugin.finder.live.viewmodel.s1 s1Var = (com.tencent.mm.plugin.finder.live.viewmodel.s1) ((oh5.n) ipVar.I).getValue();
        if (s1Var != null) {
            s1Var.f110928n = new g32.c5("", "", 1, null, 8, null);
            rg0.j1.d().g(s1Var.f110928n);
            rg0.j1.d().a(4140, s1Var);
        }
        d0.J(ipVar, this, false, 0, 6, null);
    }

    public final void Q(go1 resp) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(resp, "resp");
        this.N = resp;
        md2.n nVar = md2.n.f304125a;
        nVar.a(10, null);
        nVar.a(11, null);
        P();
        ap apVar = this.f111710J;
        if (apVar != null) {
            apVar.notifyDataSetChanged();
        }
        d0.J(this, null, false, 0, 7, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public View j() {
        WeImageView weImageView = new WeImageView(this.f111497e);
        weImageView.setIconColor(weImageView.getContext().getResources().getColor(R.color.BW_0_Alpha_0_9));
        weImageView.setLayoutParams(new ViewGroup.LayoutParams(is4.a.b(weImageView.getContext(), 24), is4.a.b(weImageView.getContext(), 24)));
        weImageView.setImageResource(R.raw.icons_outlined_search);
        return weImageView;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.dl7;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public String y() {
        String string = this.f111497e.getString(R.string.kei);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
