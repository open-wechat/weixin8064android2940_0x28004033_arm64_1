package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.search.FTSEditTextView;
import com.tencent.mm.ui.search.FTSSearchView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes9.dex */
public final class ib0 extends UIComponent implements q35.v, q35.m {

    /* renamed from: d, reason: collision with root package name */
    public final String f126636d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f126637e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f126638f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f126639g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f126640h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f126641i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.search.t5 f126642m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.search.l5 f126643n;

    /* renamed from: o, reason: collision with root package name */
    public WxRecyclerAdapter f126644o;

    /* renamed from: p, reason: collision with root package name */
    public final WxLinearLayoutManager f126645p;

    /* renamed from: q, reason: collision with root package name */
    public final jm3.a0 f126646q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f126647r;

    /* renamed from: s, reason: collision with root package name */
    public int f126648s;

    /* renamed from: t, reason: collision with root package name */
    public final int f126649t;

    /* renamed from: u, reason: collision with root package name */
    public final fb0 f126650u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126636d = "MicroMsg.RingtoneSearchMainUIC";
        this.f126637e = oh5.h.a(new db0(this));
        this.f126638f = oh5.h.a(new hb0(this));
        this.f126639g = oh5.h.a(new ya0(this));
        this.f126640h = oh5.h.a(new xa0(this));
        this.f126641i = oh5.h.a(new gb0(activity));
        this.f126645p = new WxLinearLayoutManager(activity, 1, false);
        this.f126646q = new jm3.a0(0);
        this.f126648s = -1;
        this.f126649t = is4.a.h(activity, R.dimen.f36550dv);
        this.f126650u = new fb0(this, activity);
    }

    public final View B3() {
        Object value = ((oh5.n) this.f126640h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final View C3() {
        Object value = ((oh5.n) this.f126639g).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final WxRefreshLayout D3() {
        Object value = ((oh5.n) this.f126637e).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (WxRefreshLayout) value;
    }

    public final FTSSearchView E3() {
        return (FTSSearchView) ((oh5.n) this.f126641i).getValue();
    }

    public final WxRecyclerView F3() {
        Object value = ((oh5.n) this.f126638f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (WxRecyclerView) value;
    }

    @Override // q35.m
    public boolean G0() {
        String string;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity).hideVKB();
        String totalQuery = E3().getFtsEditText().getTotalQuery();
        if (totalQuery == null || (string = wk5.n0.q0(totalQuery).toString()) == null) {
            string = "";
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            return true;
        }
        q80.z0.a0(((p80.m0) ((q80.a1) bv4.n0.c(q80.a1.class))).fa(getActivity()), 1L, 0, 2, null);
        G3(string);
        com.tencent.mm.plugin.finder.search.l5 l5Var = this.f126643n;
        if (l5Var == null) {
            kotlin.jvm.internal.o.o("historyLogic");
            throw null;
        }
        l5Var.a(string);
        com.tencent.mm.plugin.finder.search.t5 t5Var = this.f126642m;
        if (t5Var == null) {
            kotlin.jvm.internal.o.o("searchSuggestionManager");
            throw null;
        }
        t5Var.b();
        ql3.f.INSTANCE.idkeyStat(1265L, 6L, 1L, false);
        return false;
    }

    public final void G3(String key) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f126636d, "search biz, key word : %s", key);
        if (key == null || key.length() == 0) {
            return;
        }
        if (key == null || wk5.n0.K(key)) {
            return;
        }
        ((p80.m0) ((q80.a1) bv4.n0.c(q80.a1.class))).fa(getActivity());
        kotlin.jvm.internal.o.g(key, "key");
        com.tencent.mm.plugin.ringtone.uic.d2 d2Var = (com.tencent.mm.plugin.ringtone.uic.d2) ((p80.m0) ((q80.a1) bv4.n0.c(q80.a1.class))).da(getActivity());
        kotlinx.coroutines.q2 q2Var = d2Var.f149053d;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        AppCompatActivity activity = d2Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        vl3.l lVar = ((com.tencent.mm.plugin.ringtone.uic.g) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.ringtone.uic.g.class)).f149074d;
        lVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtoneDataViewModel", "clearDataSource", null);
        ((kotlinx.coroutines.flow.p2) lVar.f384340d).e(new q80.s0(null, 1));
        d2Var.C3().e(key);
        d2Var.D3(true);
    }

    @Override // q35.m
    public void R1(boolean z16) {
        if (z16) {
            String str = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya() + ",1";
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSearchReportLogic", "report19184 " + str, null);
            ql3.f.INSTANCE.kvStat(19184, str);
        }
    }

    @Override // q35.m
    public void X4(int i16, q35.w wVar) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i17 == 6) {
            getActivity().setResult(6, getIntent());
            getActivity().finish();
        }
    }

    @Override // q35.v
    public void onClickBackBtn(View view) {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity).hideVKB();
        getActivity().finish();
    }

    @Override // q35.m
    public void onClickClearTextBtn(View view) {
        List data;
        com.tencent.mm.sdk.platformtools.m2.j(this.f126636d, "onClickClearText", null);
        ((com.tencent.mm.plugin.ringtone.uic.d2) ((p80.m0) ((q80.a1) bv4.n0.c(q80.a1.class))).da(getActivity())).B3();
        q80.a1 a1Var = (q80.a1) bv4.n0.c(q80.a1.class);
        AppCompatActivity activity = getActivity();
        ((p80.m0) a1Var).getClass();
        kotlin.jvm.internal.o.g(activity, "activity");
        Object objA = d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.ringtone.uic.z1.class);
        kotlin.jvm.internal.o.f(objA, "get(...)");
        ((com.tencent.mm.plugin.ringtone.uic.z1) ((q80.x0) objA)).B3();
        WxRecyclerAdapter wxRecyclerAdapter = this.f126644o;
        if (wxRecyclerAdapter != null && (data = wxRecyclerAdapter.getData()) != null) {
            data.clear();
        }
        WxRecyclerAdapter wxRecyclerAdapter2 = this.f126644o;
        if (wxRecyclerAdapter2 != null) {
            wxRecyclerAdapter2.notifyDataSetChanged();
        }
        E3().getFtsEditText().m();
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity2).showVKB();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ((com.tencent.mm.plugin.ringtone.uic.b3) ((p80.m0) ((q80.a1) bv4.n0.c(q80.a1.class))).fa(getActivity())).f149037f = 2;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        this.f126643n = new com.tencent.mm.plugin.finder.search.l5((MMActivity) activity, false, new ra0(this), new sa0(this), new ta0(this), 2, null);
        E3().setSearchViewListener(this);
        E3().getFtsEditText().setHint(getString(R.string.f46521y8));
        E3().getFtsEditText().setFtsEditTextListener(this);
        E3().getFtsEditText().setCanDeleteTag(false);
        E3().getFtsEditText().g();
        WeImageView weImageView = (WeImageView) E3().findViewById(R.id.aa8);
        if (weImageView != null) {
            weImageView.setVisibility(0);
            weImageView.setOnClickListener(new ua0(this));
        }
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        FTSEditTextView ftsEditText = E3().getFtsEditText();
        kotlin.jvm.internal.o.f(ftsEditText, "getFtsEditText(...)");
        com.tencent.mm.plugin.finder.search.t5 t5Var = new com.tencent.mm.plugin.finder.search.t5((MMActivity) activity2, ftsEditText, new va0(this));
        this.f126642m = t5Var;
        t5Var.f118451o = new wa0(this);
        D3().setOnSimpleAction(new za0(this));
        F3().f(new ab0(this));
        WxLinearLayoutManager wxLinearLayoutManager = this.f126645p;
        wxLinearLayoutManager.f7553q = true;
        F3().setLayoutManager(wxLinearLayoutManager);
        F3().setItemViewCacheSize(0);
        WxRecyclerAdapter wxRecyclerAdapterT2 = q80.r0.T2(((p80.m0) ((q80.a1) bv4.n0.c(q80.a1.class))).aa(getActivity()), false, 1, null);
        this.f126644o = wxRecyclerAdapterT2;
        wxRecyclerAdapterT2.E = this.f126650u;
        F3().setAdapter(this.f126644o);
        if (((com.tencent.mm.plugin.ringtone.uic.v) ((p80.m0) ((q80.a1) bv4.n0.c(q80.a1.class))).aa(getActivity())).D3()) {
            bb0 bb0Var = new bb0(this);
            jm3.a0 a0Var = this.f126646q;
            a0Var.f281248h = bb0Var;
            a0Var.b(F3());
            F3().f(new cb0(this));
        } else {
            F3().N(new jm3.t(getActivity()));
        }
        kotlinx.coroutines.l.d(getMainScope(), null, null, new qa0(this, null), 3, null);
        E3().getFtsEditText().requestFocus();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        com.tencent.mm.plugin.finder.search.k4 k4Var = com.tencent.mm.plugin.finder.search.k4.f118307a;
        com.tencent.mm.plugin.finder.search.k4.f118310d.clear();
        com.tencent.mm.plugin.finder.search.l5 l5Var = this.f126643n;
        if (l5Var == null) {
            kotlin.jvm.internal.o.o("historyLogic");
            throw null;
        }
        com.tencent.mm.plugin.finder.search.j5.f118300c.remove(Integer.valueOf(l5Var.hashCode()));
        cl2.o.f24718a.c();
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity).hideVKB();
        F3().setAdapter(null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        com.tencent.mm.plugin.finder.search.t5 t5Var = this.f126642m;
        if (t5Var != null) {
            rg0.j1.d().s(8968, t5Var);
        } else {
            kotlin.jvm.internal.o.o("searchSuggestionManager");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        com.tencent.mm.plugin.finder.search.t5 t5Var = this.f126642m;
        if (t5Var != null) {
            rg0.j1.d().a(8968, t5Var);
        } else {
            kotlin.jvm.internal.o.o("searchSuggestionManager");
            throw null;
        }
    }

    @Override // q35.l
    public void p2(String str, String str2, List list, q35.n nVar) {
        String string;
        List data;
        if (str == null || (string = wk5.n0.q0(str).toString()) == null) {
            string = "";
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            View viewB3 = B3();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewB3, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/RingtoneSearchMainUIC", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewB3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewB3, "com/tencent/mm/plugin/finder/viewmodel/component/RingtoneSearchMainUIC", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewC3 = C3();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewC3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/RingtoneSearchMainUIC", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewC3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewC3, "com/tencent/mm/plugin/finder/viewmodel/component/RingtoneSearchMainUIC", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ((com.tencent.mm.plugin.ringtone.uic.d2) ((p80.m0) ((q80.a1) bv4.n0.c(q80.a1.class))).da(getActivity())).B3();
        q80.a1 a1Var = (q80.a1) bv4.n0.c(q80.a1.class);
        AppCompatActivity activity = getActivity();
        ((p80.m0) a1Var).getClass();
        kotlin.jvm.internal.o.g(activity, "activity");
        Object objA = d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.ringtone.uic.z1.class);
        kotlin.jvm.internal.o.f(objA, "get(...)");
        ((com.tencent.mm.plugin.ringtone.uic.z1) ((q80.x0) objA)).B3();
        WxRecyclerAdapter wxRecyclerAdapter = this.f126644o;
        if (wxRecyclerAdapter != null && (data = wxRecyclerAdapter.getData()) != null) {
            data.clear();
        }
        WxRecyclerAdapter wxRecyclerAdapter2 = this.f126644o;
        if (wxRecyclerAdapter2 != null) {
            wxRecyclerAdapter2.notifyDataSetChanged();
        }
        com.tencent.mm.plugin.finder.search.l5 l5Var = this.f126643n;
        if (l5Var == null) {
            kotlin.jvm.internal.o.o("historyLogic");
            throw null;
        }
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(string);
        ListView listView = l5Var.f118331e;
        if (zK0) {
            listView.setVisibility(0);
        } else {
            listView.setVisibility(8);
        }
    }
}
