package com.tencent.mm.ui.contact.address;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.v2;
import bu0.x2;
import c75.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.FrostedContentView;
import com.tencent.mm.ui.HomeUI;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.base.AlphabetScrollBar;
import com.tencent.mm.ui.contact.BizContactEntranceView;
import com.tencent.mm.ui.contact.ContactCountView;
import com.tencent.mm.ui.contact.f0;
import com.tencent.mm.ui.contact.f8;
import com.tencent.mm.ui.contact.g0;
import com.tencent.mm.ui.contact.p3;
import com.tencent.mm.ui.contact.z3;
import com.tencent.mm.ui.k7;
import com.tencent.mm.ui.kd;
import com.tencent.mm.ui.t3;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import gl.b2;
import h05.a0;
import h05.b;
import h05.b0;
import h05.c0;
import h05.d;
import h05.d0;
import h05.i;
import h05.l;
import h05.m;
import h05.n;
import h05.o;
import h05.p;
import h05.s;
import h05.t;
import h05.u;
import h05.v;
import h05.w;
import h05.x;
import h05.y;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.UUID;
import je0.c;
import kotlin.Metadata;
import kt4.e;
import nt0.kc;
import nt0.n8;
import o55.r;
import oh5.g;
import oh5.h;
import p55.j;
import ql3.f;
import rd5.t0;
import rg0.j1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/ui/contact/address/MvvmAddressUIFragment;", "Lcom/tencent/mm/ui/contact/address/BaseAddressUIFragment;", "<init>", "()V", "h05/i", "h05/j", "h05/k", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class MvvmAddressUIFragment extends BaseAddressUIFragment {
    public static final /* synthetic */ int S = 0;
    public p3 A;
    public AlphabetScrollBar B;
    public r C;
    public int D;
    public int E;

    /* renamed from: J, reason: collision with root package name */
    public final v2 f193665J;
    public WxLinearLayoutManager K;
    public final g L;
    public final g M;
    public Animation N;
    public Animation P;
    public final g Q;
    public final Runnable R;

    /* renamed from: p, reason: collision with root package name */
    public WxRecyclerView f193667p;

    /* renamed from: q, reason: collision with root package name */
    public View f193668q;

    /* renamed from: r, reason: collision with root package name */
    public z3 f193669r;

    /* renamed from: s, reason: collision with root package name */
    public BizContactEntranceView f193670s;

    /* renamed from: t, reason: collision with root package name */
    public BizContactEntranceView f193671t;

    /* renamed from: u, reason: collision with root package name */
    public g0 f193672u;

    /* renamed from: v, reason: collision with root package name */
    public g0 f193673v;

    /* renamed from: w, reason: collision with root package name */
    public g0 f193674w;

    /* renamed from: x, reason: collision with root package name */
    public g0 f193675x;

    /* renamed from: y, reason: collision with root package name */
    public ContactCountView f193676y;

    /* renamed from: z, reason: collision with root package name */
    public f8 f193677z;

    /* renamed from: o, reason: collision with root package name */
    public final g f193666o = h.a(c0.f257280d);
    public final g F = h.a(m.f257316d);
    public final g G = h.a(n.f257317d);
    public final g H = h.a(new o(this));
    public final g I = h.a(new v(this));

    public MvvmAddressUIFragment() {
        v2 v2Var = new v2();
        v2Var.e(2, 30);
        v2Var.e(1, 10);
        this.f193665J = v2Var;
        this.L = h.a(new l(this));
        this.M = h.a(new b0(this));
        this.Q = h.a(new x(this));
        this.R = new p(this);
    }

    @Override // com.tencent.mm.ui.contact.address.BaseAddressUIFragment, com.tencent.mm.ui.p7
    public void K() {
        BizContactEntranceView bizContactEntranceView = this.f193670s;
        if (bizContactEntranceView != null) {
            bizContactEntranceView.destroyDrawingCache();
        }
        BizContactEntranceView bizContactEntranceView2 = this.f193671t;
        if (bizContactEntranceView2 != null) {
            bizContactEntranceView2.destroyDrawingCache();
        }
        g0 g0Var = this.f193672u;
        if (g0Var != null) {
            g0Var.destroyDrawingCache();
        }
        g0 g0Var2 = this.f193674w;
        if (g0Var2 != null) {
            g0Var2.destroyDrawingCache();
        }
        g0 g0Var3 = this.f193675x;
        if (g0Var3 != null) {
            g0Var3.destroyDrawingCache();
        }
        ContactCountView contactCountView = this.f193676y;
        if (contactCountView != null) {
            contactCountView.destroyDrawingCache();
        }
        z3 z3Var = this.f193669r;
        if (z3Var != null) {
            z3Var.destroyDrawingCache();
        }
    }

    @Override // com.tencent.mm.ui.contact.address.BaseAddressUIFragment, com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment
    public void O(Bundle bundle) {
        p3 p3Var;
        m2.j("MicroMsg.Mvvm.MvvmAddressUIFragment", "onTabCreate", null);
        d0 d0Var = (d0) ((oh5.n) this.f193666o).getValue();
        d0Var.getClass();
        d0Var.f257284a = kc.c();
        d0Var.f257285b = "MvvmAddressUI";
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        d0Var.f257286c = string;
        c0();
        View view = getView();
        WxRecyclerView wxRecyclerView = view != null ? (WxRecyclerView) view.findViewById(R.id.f39477mg) : null;
        this.f193667p = wxRecyclerView;
        if (wxRecyclerView != null) {
            wxRecyclerView.setHasFixedSize(true);
        }
        WxRecyclerView wxRecyclerView2 = this.f193667p;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.setItemViewCacheSize(30);
        }
        WxRecyclerView wxRecyclerView3 = this.f193667p;
        if (wxRecyclerView3 != null) {
            wxRecyclerView3.setRecycledViewPool(this.f193665J);
        }
        WxRecyclerView wxRecyclerView4 = this.f193667p;
        if (wxRecyclerView4 != null) {
            wxRecyclerView4.setAdapter(d0());
        }
        Activity context = getContext();
        if (context != null) {
            WxLinearLayoutManager wxLinearLayoutManager = new WxLinearLayoutManager(context);
            this.K = wxLinearLayoutManager;
            wxLinearLayoutManager.f7557u = 20;
            WxRecyclerView wxRecyclerView5 = this.f193667p;
            if (wxRecyclerView5 != null) {
                wxRecyclerView5.setLayoutManager(wxLinearLayoutManager);
            }
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setImportantForAccessibility(2);
        linearLayout.setOrientation(1);
        k7 k7Var = k7.f195861a;
        if (k7Var.a()) {
            Context contextRequireContext = requireContext();
            kotlin.jvm.internal.o.f(contextRequireContext, "requireContext(...)");
            View viewB = k7Var.b(contextRequireContext, LauncherUI.getInstance().V6());
            this.f193668q = viewB;
            linearLayout.addView(viewB);
        }
        g0 g0Var = new g0(getContext(), f0.ContactIpCall);
        this.f193673v = g0Var;
        linearLayout.addView(g0Var);
        g0 g0Var2 = this.f193673v;
        if (g0Var2 != null) {
            g0Var2.setVisible(false);
        }
        z3 z3Var = new z3(getContext());
        this.f193669r = z3Var;
        linearLayout.addView(z3Var);
        g0 g0Var3 = new g0(getContext(), f0.OnlyChat);
        this.f193675x = g0Var3;
        linearLayout.addView(g0Var3);
        boolean zO = j1.u().d().o(y2.USERINFO_CHATONLY_ENTRANCE_BOOLEAN, false);
        if (!zO) {
            ((t0) t0.f344539d).p(new h05.r(this));
        }
        g0 g0Var4 = this.f193675x;
        if (g0Var4 != null) {
            g0Var4.setVisible(zO);
        }
        g0 g0Var5 = new g0(getContext(), f0.Chatromm);
        this.f193672u = g0Var5;
        linearLayout.addView(g0Var5);
        g0 g0Var6 = this.f193672u;
        if (g0Var6 != null) {
            g0Var6.setVisible(true);
        }
        g0 g0Var7 = new g0(getContext(), f0.ContactLabel);
        this.f193674w = g0Var7;
        linearLayout.addView(g0Var7);
        g0 g0Var8 = this.f193674w;
        if (g0Var8 != null) {
            g0Var8.setVisible(true);
        }
        oq4.l.g("brandservice");
        BizContactEntranceView bizContactEntranceView = new BizContactEntranceView(getContext(), 0);
        this.f193670s = bizContactEntranceView;
        linearLayout.addView(bizContactEntranceView);
        BizContactEntranceView bizContactEntranceView2 = this.f193670s;
        if (bizContactEntranceView2 != null) {
            bizContactEntranceView2.setVisible(true);
        }
        BizContactEntranceView bizContactEntranceView3 = new BizContactEntranceView(getContext(), 1);
        this.f193671t = bizContactEntranceView3;
        linearLayout.addView(bizContactEntranceView3);
        BizContactEntranceView bizContactEntranceView4 = this.f193671t;
        if (bizContactEntranceView4 != null) {
            bizContactEntranceView4.setVisible(true);
        }
        u uVar = new u(this);
        f8 f8Var = new f8(getContext(), new s(this));
        this.f193677z = f8Var;
        f8Var.setOnVisibilityChangeListener(uVar);
        f8 f8Var2 = this.f193677z;
        if ((f8Var2 != null ? f8Var2.getOpenIMCount() : 0) <= 0) {
            uVar.a(false);
            f8 f8Var3 = this.f193677z;
            if (f8Var3 != null) {
                f8Var3.setVisibility(8);
            }
        } else {
            uVar.a(true);
        }
        linearLayout.addView(this.f193677z);
        p3 p3Var2 = new p3(getContext(), new t(this));
        this.A = p3Var2;
        if (p3Var2.getEnterpriseFriendCount() <= 0 && (p3Var = this.A) != null) {
            p3Var.setVisibility(8);
        }
        x2.Ka().f17969d.a(this.A, null);
        linearLayout.addView(this.A);
        n0.Q(d0(), linearLayout, linearLayout.hashCode(), false, 4, null);
        d0().A = (w) ((oh5.n) this.Q).getValue();
        View view2 = getView();
        AlphabetScrollBar alphabetScrollBar = view2 != null ? (AlphabetScrollBar) view2.findViewById(R.id.f39489mx) : null;
        this.B = alphabetScrollBar;
        if (alphabetScrollBar != null) {
            alphabetScrollBar.setOnScrollBarTouchListener(new y(this));
        }
        this.C = new r(getContext());
        ((b) ((oh5.n) this.F).getValue()).f257277f = e0();
        ((d) ((oh5.n) this.G).getValue()).f257283f = e0();
        b bVar = (b) ((oh5.n) this.F).getValue();
        e eVar = b2.f248392w2;
        eVar.observe(this, bVar);
        eVar.observe(this, (d) ((oh5.n) this.G).getValue());
        e0().f143245u.observe(this, new a0(this));
        j bounceView = getBounceView();
        if (bounceView != null) {
            bounceView.setEnd2StartBgColor(getResources().getColor(R.color.f35332c));
        }
        f.INSTANCE.idkeyStat(1728L, 0L, 1L, false);
    }

    @Override // com.tencent.mm.ui.contact.address.BaseAddressUIFragment, com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment
    public void P() {
        p3 p3Var = this.A;
        if (p3Var != null) {
            ht4.t0 t0Var = x2.Ka().f17969d;
            if (t0Var != null) {
                t0Var.j(p3Var);
            }
            this.A = null;
        }
        z3 z3Var = this.f193669r;
        if (z3Var != null) {
            if (j1.a()) {
                yv0.w.aa().remove(z3Var.f194325i);
            }
            this.f193669r = null;
        }
        if (this.f193670s != null) {
            this.f193670s = null;
        }
        if (this.f193671t != null) {
            this.f193671t = null;
        }
        if (this.f193672u != null) {
            this.f193672u = null;
        }
        if (this.f193675x != null) {
            this.f193675x = null;
        }
        if (this.f193674w != null) {
            this.f193674w = null;
        }
        if (this.A != null) {
            this.A = null;
        }
        if (this.f193668q != null) {
            this.f193668q = null;
        }
        AlphabetScrollBar alphabetScrollBar = this.B;
        if (alphabetScrollBar != null) {
            alphabetScrollBar.f186118q = null;
        }
    }

    @Override // com.tencent.mm.ui.contact.address.BaseAddressUIFragment, com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment
    public void S() {
        HomeUI homeUI;
        Activity context = getContext();
        LauncherUI launcherUI = context instanceof LauncherUI ? (LauncherUI) context : null;
        if (launcherUI != null && (homeUI = launcherUI.getHomeUI()) != null) {
            homeUI.S.remove(this.R);
        }
        n8.b().q().w(340226, Long.valueOf(System.currentTimeMillis()));
        r rVar = this.C;
        if (rVar != null) {
            rVar.a();
        }
        z3 z3Var = this.f193669r;
        if (z3Var != null) {
            z3Var.setFrontGround(false);
        }
        com.tencent.mm.plugin.messenger.foundation.l lVar = (com.tencent.mm.plugin.messenger.foundation.l) bv4.n0.c(com.tencent.mm.plugin.messenger.foundation.l.class);
        i assembler = (i) ((oh5.n) this.M).getValue();
        lVar.getClass();
        kotlin.jvm.internal.o.g(assembler, "assembler");
        m2.j("MicroMsg.ContactRelationUpdateService", "removeContactRelationUpdateAssembler: ".concat(i.class.getSimpleName()), null);
        com.tencent.mm.plugin.messenger.foundation.h hVar = com.tencent.mm.plugin.messenger.foundation.h.f139878f;
        hVar.getClass();
        z55.b bVar = new z55.b(assembler, hVar);
        synchronized (hVar) {
            hVar.f442006d.remove(bVar);
        }
    }

    @Override // com.tencent.mm.ui.contact.address.BaseAddressUIFragment, com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment
    public void T() {
        boolean zContains;
        HomeUI homeUI;
        Activity context = getContext();
        LauncherUI launcherUI = context instanceof LauncherUI ? (LauncherUI) context : null;
        if (launcherUI != null && (homeUI = launcherUI.getHomeUI()) != null) {
            Runnable runnable = this.R;
            LinkedList linkedList = homeUI.S;
            if (!linkedList.contains(runnable)) {
                linkedList.add(runnable);
            }
        }
        if (System.currentTimeMillis() - n8.b().q().s(340226, 0L) >= 180000) {
            Z();
        }
        z3 z3Var = this.f193669r;
        if (z3Var != null) {
            z3Var.setFrontGround(true);
        }
        z3 z3Var2 = this.f193669r;
        if (z3Var2 != null) {
            z3Var2.b();
        }
        p3 p3Var = this.A;
        if (p3Var != null) {
            if (p3Var.getEnterpriseFriendCount() <= 0) {
                p3Var.setVisibility(8);
            } else {
                p3Var.setVisibility(0);
            }
        }
        BizContactEntranceView bizContactEntranceView = this.f193670s;
        if (bizContactEntranceView != null) {
            bizContactEntranceView.b(true);
        }
        BizContactEntranceView bizContactEntranceView2 = this.f193671t;
        if (bizContactEntranceView2 != null) {
            bizContactEntranceView2.b(true);
        }
        ContactCountView contactCountView = this.f193676y;
        if (contactCountView != null) {
            contactCountView.a();
        }
        t3 t3Var = t3.f196665a;
        FragmentActivity fragmentActivityThisActivity = thisActivity();
        kotlin.jvm.internal.o.f(fragmentActivityThisActivity, "thisActivity(...)");
        if (t3Var.a(fragmentActivityThisActivity)) {
            View viewFindViewById = findViewById(R.id.jlt);
            if (viewFindViewById instanceof FrostedContentView) {
                int i16 = FrostedContentView.f185132u;
                ((FrostedContentView) viewFindViewById).a(true, 0);
            }
        }
        p3 p3Var2 = this.A;
        if (p3Var2 != null) {
            p3Var2.b();
        }
        com.tencent.mm.plugin.messenger.foundation.l lVar = (com.tencent.mm.plugin.messenger.foundation.l) bv4.n0.c(com.tencent.mm.plugin.messenger.foundation.l.class);
        i assembler = (i) ((oh5.n) this.M).getValue();
        lVar.getClass();
        kotlin.jvm.internal.o.g(assembler, "assembler");
        com.tencent.mm.plugin.messenger.foundation.h hVar = com.tencent.mm.plugin.messenger.foundation.h.f139878f;
        synchronized (hVar) {
            zContains = hVar.f442006d.contains(new z55.b(assembler, hVar));
        }
        if (zContains) {
            m2.s("MicroMsg.ContactRelationUpdateService", "addContactRelationUpdateAssembler: assembler already exists", null);
        } else {
            hVar.x(assembler);
            m2.j("MicroMsg.ContactRelationUpdateService", "addContactRelationUpdateAssembler: ".concat(i.class.getSimpleName()), null);
        }
    }

    @Override // com.tencent.mm.ui.contact.address.BaseAddressUIFragment, com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment
    public void W() {
        Z();
    }

    @Override // com.tencent.mm.ui.contact.address.BaseAddressUIFragment
    public String X() {
        return "MicroMsg.Mvvm.MvvmAddressUIFragment";
    }

    @Override // com.tencent.mm.ui.contact.address.BaseAddressUIFragment
    public void Z() {
        WxLinearLayoutManager wxLinearLayoutManager = this.K;
        if (wxLinearLayoutManager != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(wxLinearLayoutManager, arrayList.toArray(), "com/tencent/mm/ui/contact/address/MvvmAddressUIFragment", "moveToTop", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            wxLinearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            a.f(wxLinearLayoutManager, "com/tencent/mm/ui/contact/address/MvvmAddressUIFragment", "moveToTop", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
    }

    @Override // com.tencent.mm.ui.contact.address.BaseAddressUIFragment
    public void b0(boolean z16) throws Resources.NotFoundException {
        if (this.B != null) {
            if (this.N == null) {
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.f34625b7);
                this.N = animationLoadAnimation;
                if (animationLoadAnimation != null) {
                    animationLoadAnimation.setDuration(200L);
                }
            }
            if (this.P == null) {
                Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(getContext(), R.anim.f34625b7);
                this.P = animationLoadAnimation2;
                if (animationLoadAnimation2 != null) {
                    animationLoadAnimation2.setDuration(200L);
                }
            }
            if (z16) {
                AlphabetScrollBar alphabetScrollBar = this.B;
                if (alphabetScrollBar != null && alphabetScrollBar.getVisibility() == 0) {
                    return;
                }
                AlphabetScrollBar alphabetScrollBar2 = this.B;
                if (alphabetScrollBar2 != null) {
                    alphabetScrollBar2.setVisibility(0);
                }
                AlphabetScrollBar alphabetScrollBar3 = this.B;
                if (alphabetScrollBar3 != null) {
                    alphabetScrollBar3.startAnimation(this.N);
                    return;
                }
                return;
            }
            AlphabetScrollBar alphabetScrollBar4 = this.B;
            if (alphabetScrollBar4 != null && 4 == alphabetScrollBar4.getVisibility()) {
                return;
            }
            AlphabetScrollBar alphabetScrollBar5 = this.B;
            if (alphabetScrollBar5 != null) {
                alphabetScrollBar5.setVisibility(8);
            }
            AlphabetScrollBar alphabetScrollBar6 = this.B;
            if (alphabetScrollBar6 != null) {
                alphabetScrollBar6.startAnimation(this.P);
            }
        }
    }

    public final pb3.t0 d0() {
        return (pb3.t0) ((oh5.n) this.L).getValue();
    }

    public final AddressLiveList e0() {
        return (AddressLiveList) ((oh5.n) this.I).getValue();
    }

    public final void f0(int i16) {
        int i17 = 0;
        for (Object obj : e0().f143239o) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            h05.g gVar = (h05.g) obj;
            if (gVar.f257298f == i16 && gVar.f257299g) {
                WxRecyclerView wxRecyclerView = this.f193667p;
                if (wxRecyclerView != null) {
                    wxRecyclerView.e1();
                }
                WxLinearLayoutManager wxLinearLayoutManager = this.K;
                if (wxLinearLayoutManager != null) {
                    int iX = i17 + d0().X();
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = c.f279565a;
                    arrayList.add(0);
                    arrayList.add(Integer.valueOf(iX));
                    Collections.reverse(arrayList);
                    a.d(wxLinearLayoutManager, arrayList.toArray(), "com/tencent/mm/ui/contact/address/MvvmAddressUIFragment", "scrollToShowHead", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                    wxLinearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
                    a.f(wxLinearLayoutManager, "com/tencent/mm/ui/contact/address/MvvmAddressUIFragment", "scrollToShowHead", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                    return;
                }
                return;
            }
            i17 = i18;
        }
    }

    @Override // com.tencent.mm.ui.AbstractTabChildActivity.AbStractTabFragment, com.tencent.mm.ui.MMFragment
    public int getLayoutId() {
        return 0;
    }

    @Override // com.tencent.mm.ui.MMFragment
    public View getLayoutView() {
        kd kdVarA = kd.f195872c.a("LayoutsForLauncherUI");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        kotlin.jvm.internal.o.f(layoutInflaterFrom, "from(...)");
        return kdVarA.a(layoutInflaterFrom, R.layout.f44086df, null, false);
    }

    @Override // com.tencent.mm.ui.contact.address.BaseAddressUIFragment, com.tencent.mm.ui.p7
    public void m() {
        z3 z3Var = this.f193669r;
        if (z3Var != null) {
            z3Var.b();
        }
    }
}
