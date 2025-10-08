package cz4;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.service.z2;
import com.tencent.mm.plugin.finder.ui.conv.FinderConvSearchFeedFragment;
import com.tencent.mm.ui.chatting.search.multi.fragment.FTSMultiAllResultFragment;
import com.tencent.mm.ui.chatting.search.multi.fragment.FTSMultiImageResultFragment;
import com.tencent.mm.ui.chatting.search.multi.fragment.FTSMultiNormalResultFragment;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class v2 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f207255d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f207256e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f207257f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f207258g;

    /* renamed from: h, reason: collision with root package name */
    public View f207259h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f207260i;

    /* renamed from: m, reason: collision with root package name */
    public ProgressBar f207261m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f207262n;

    /* renamed from: o, reason: collision with root package name */
    public WeImageView f207263o;

    /* renamed from: p, reason: collision with root package name */
    public int f207264p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f207265q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f207266r;

    /* renamed from: s, reason: collision with root package name */
    public kotlinx.coroutines.q2 f207267s;

    /* renamed from: t, reason: collision with root package name */
    public int f207268t;

    /* renamed from: u, reason: collision with root package name */
    public kotlinx.coroutines.q2 f207269u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f207270v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f207271w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f207255d = oh5.h.a(new n2(this));
        this.f207256e = oh5.h.a(new m2(this));
        this.f207257f = oh5.h.a(new u2(this));
        this.f207258g = new ArrayList();
        z65.o0 o0Var = z65.o0.f442204d;
        this.f207265q = true;
        this.f207266r = true;
        yo.c cVar = yo.c.f437945d;
    }

    public final TabLayout B3() {
        Object value = ((oh5.n) this.f207256e).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TabLayout) value;
    }

    public final ViewPager C3() {
        Object value = ((oh5.n) this.f207257f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ViewPager) value;
    }

    public final void D3() {
        if (this.f207270v) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiTabViewUIC", "initTabView is init", null);
            return;
        }
        this.f207270v = true;
        View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.bcu, (ViewGroup) null);
        this.f207259h = viewInflate;
        this.f207260i = viewInflate != null ? (TextView) viewInflate.findViewById(R.id.ggd) : null;
        View view = this.f207259h;
        this.f207262n = view != null ? (TextView) view.findViewById(R.id.ggc) : null;
        View view2 = this.f207259h;
        this.f207261m = view2 != null ? (ProgressBar) view2.findViewById(R.id.ggb) : null;
        View view3 = this.f207259h;
        this.f207263o = view3 != null ? (WeImageView) view3.findViewById(R.id.gga) : null;
        E3();
    }

    public final void E3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((z) d05.z.f207384a.a(activity).a(z.class)).f207296m.observe(getActivity(), new t2(this));
    }

    public final void F3() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiTabViewUIC", "setImageTabToShowProgress", null);
        if (!this.f207270v) {
            D3();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiTabViewUIC", "setImageTabToShowProgress >> is no init", null);
        }
        ProgressBar progressBar = this.f207261m;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        E3();
    }

    public final void G3(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiTabViewUIC", "setTabViewVisible >> " + i16, null);
        Object value = ((oh5.n) this.f207255d).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view = (View) value;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/search/multi/uic/FTSMultiTabViewUIC", "setTabViewVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/search/multi/uic/FTSMultiTabViewUIC", "setTabViewVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        this.f207265q = ((z) zVar.a(activity).a(z.class)).F3();
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        this.f207266r = ((z) zVar.a(activity2).a(z.class)).G3();
        TabLayout tabLayoutB3 = B3();
        ea.i iVarL = B3().l();
        View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.bcv, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.ggd)).setText(getString(R.string.fgy));
        iVarL.f219940f = viewInflate;
        iVarL.g();
        tabLayoutB3.b(iVarL);
        if (this.f207265q) {
            D3();
            TabLayout tabLayoutB32 = B3();
            ea.i iVarL2 = B3().l();
            iVarL2.f219940f = this.f207259h;
            iVarL2.g();
            tabLayoutB32.b(iVarL2);
        }
        TabLayout tabLayoutB33 = B3();
        ea.i iVarL3 = B3().l();
        View viewInflate2 = LayoutInflater.from(getActivity()).inflate(R.layout.bcv, (ViewGroup) null);
        ((TextView) viewInflate2.findViewById(R.id.ggd)).setText(getString(R.string.ice));
        iVarL3.f219940f = viewInflate2;
        iVarL3.g();
        tabLayoutB33.b(iVarL3);
        TabLayout tabLayoutB34 = B3();
        ea.i iVarL4 = B3().l();
        View viewInflate3 = LayoutInflater.from(getActivity()).inflate(R.layout.bcv, (ViewGroup) null);
        ((TextView) viewInflate3.findViewById(R.id.ggd)).setText(getString(R.string.ick));
        iVarL4.f219940f = viewInflate3;
        iVarL4.g();
        tabLayoutB34.b(iVarL4);
        TabLayout tabLayoutB35 = B3();
        ea.i iVarL5 = B3().l();
        View viewInflate4 = LayoutInflater.from(getActivity()).inflate(R.layout.bcv, (ViewGroup) null);
        ((TextView) viewInflate4.findViewById(R.id.ggd)).setText(getString(R.string.ici));
        iVarL5.f219940f = viewInflate4;
        iVarL5.g();
        tabLayoutB35.b(iVarL5);
        TabLayout tabLayoutB36 = B3();
        ea.i iVarL6 = B3().l();
        View viewInflate5 = LayoutInflater.from(getActivity()).inflate(R.layout.bcv, (ViewGroup) null);
        ((TextView) viewInflate5.findViewById(R.id.ggd)).setText(getString(R.string.icj));
        iVarL6.f219940f = viewInflate5;
        iVarL6.g();
        tabLayoutB36.b(iVarL6);
        TabLayout tabLayoutB37 = B3();
        ea.i iVarL7 = B3().l();
        View viewInflate6 = LayoutInflater.from(getActivity()).inflate(R.layout.bcv, (ViewGroup) null);
        ((TextView) viewInflate6.findViewById(R.id.ggd)).setText(getString(R.string.icc));
        iVarL7.f219940f = viewInflate6;
        iVarL7.g();
        tabLayoutB37.b(iVarL7);
        TabLayout tabLayoutB38 = B3();
        ea.i iVarL8 = B3().l();
        View viewInflate7 = LayoutInflater.from(getActivity()).inflate(R.layout.bcv, (ViewGroup) null);
        ((TextView) viewInflate7.findViewById(R.id.ggd)).setText(getString(R.string.icf));
        iVarL8.f219940f = viewInflate7;
        iVarL8.g();
        tabLayoutB38.b(iVarL8);
        TabLayout tabLayoutB39 = B3();
        ea.i iVarL9 = B3().l();
        View viewInflate8 = LayoutInflater.from(getActivity()).inflate(R.layout.bcv, (ViewGroup) null);
        ((TextView) viewInflate8.findViewById(R.id.ggd)).setText(getString(R.string.o6_));
        iVarL9.f219940f = viewInflate8;
        iVarL9.g();
        tabLayoutB39.b(iVarL9);
        TabLayout tabLayoutB310 = B3();
        ea.i iVarL10 = B3().l();
        View viewInflate9 = LayoutInflater.from(getActivity()).inflate(R.layout.bcv, (ViewGroup) null);
        ((TextView) viewInflate9.findViewById(R.id.ggd)).setText(getString(R.string.o69));
        iVarL10.f219940f = viewInflate9;
        iVarL10.g();
        tabLayoutB310.b(iVarL10);
        ArrayList arrayList = this.f207258g;
        arrayList.add(new FTSMultiAllResultFragment());
        if (this.f207265q) {
            arrayList.add(new FTSMultiImageResultFragment());
        }
        arrayList.add(new FTSMultiNormalResultFragment(1));
        arrayList.add(new FTSMultiNormalResultFragment(2));
        arrayList.add(new FTSMultiNormalResultFragment(3));
        arrayList.add(new FTSMultiNormalResultFragment(4));
        arrayList.add(new FTSMultiNormalResultFragment(5));
        String stringExtra = getIntent().getStringExtra("detail_username");
        if (stringExtra == null) {
            stringExtra = "";
        }
        ((z2) ((q00.f) bv4.n0.c(q00.f.class))).getClass();
        FinderConvSearchFeedFragment finderConvSearchFeedFragment = new FinderConvSearchFeedFragment(stringExtra);
        AppCompatActivity activity3 = getActivity();
        kotlin.jvm.internal.o.g(activity3, "activity");
        v0 v0Var = (v0) zVar.a(activity3).a(v0.class);
        v0Var.getClass();
        v0Var.f207252r = finderConvSearchFeedFragment;
        arrayList.add(finderConvSearchFeedFragment);
        arrayList.add(new FTSMultiNormalResultFragment(6));
        arrayList.add(new FTSMultiNormalResultFragment(7));
        ViewPager viewPagerC3 = C3();
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        kotlin.jvm.internal.o.f(supportFragmentManager, "getSupportFragmentManager(...)");
        viewPagerC3.setAdapter(new xy4.o(supportFragmentManager, arrayList));
        C3().addOnPageChangeListener(new ea.j(B3()));
        C3().setCurrentItem(this.f207264p);
        B3().setOnTabSelectedListener(new o2(this));
    }
}
