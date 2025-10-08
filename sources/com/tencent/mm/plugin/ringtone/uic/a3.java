package com.tencent.mm.plugin.ringtone.uic;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import r53.i3;

/* loaded from: classes9.dex */
public final class a3 extends UIComponent {

    /* renamed from: d */
    public final oh5.g f149008d;

    /* renamed from: e */
    public final oh5.g f149009e;

    /* renamed from: f */
    public final oh5.g f149010f;

    /* renamed from: g */
    public final oh5.g f149011g;

    /* renamed from: h */
    public final vl3.u f149012h;

    /* renamed from: i */
    public final vl3.n f149013i;

    /* renamed from: m */
    public WxRecyclerAdapter f149014m;

    /* renamed from: n */
    public final WxLinearLayoutManager f149015n;

    /* renamed from: o */
    public jm3.a0 f149016o;

    /* renamed from: p */
    public cm3.i f149017p;

    /* renamed from: q */
    public boolean f149018q;

    /* renamed from: r */
    public boolean f149019r;

    /* renamed from: s */
    public int f149020s;

    /* renamed from: t */
    public final int f149021t;

    /* renamed from: u */
    public final int f149022u;

    /* renamed from: v */
    public final y2 f149023v;

    /* renamed from: w */
    public boolean f149024w;

    /* renamed from: x */
    public final s53.f0 f149025x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f149008d = oh5.h.a(new n2(this));
        this.f149009e = oh5.h.a(new m2(this));
        this.f149010f = oh5.h.a(new o2(this));
        this.f149011g = oh5.h.a(new z2(this));
        oh5.h.a(new v2(this));
        oh5.h.a(new w2(this));
        oh5.h.a(new l2(this));
        this.f149012h = new vl3.u();
        this.f149013i = new vl3.n();
        this.f149015n = new WxLinearLayoutManager(activity, 1, false);
        this.f149020s = -1;
        this.f149021t = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("ReportRingBackRequestInfoMaxCount", 10);
        this.f149022u = is4.a.h(activity, R.dimen.dv);
        this.f149023v = new y2(this, activity);
        this.f149025x = new u2(this);
    }

    public final void B3(boolean z16, boolean z17) {
        this.f149018q = true;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((g2) d05.z.f207384a.a(activity).a(g2.class)).C3(true, this.f149017p, z17);
        if (z16) {
            return;
        }
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        Object objA = d05.z.f207384a.a(activity2).a(b3.class);
        kotlin.jvm.internal.o.f(objA, "get(...)");
        q80.z0.M0((q80.z0) objA, 8L, 0, null, 0L, 14, null);
    }

    public final WxRefreshLayout C3() {
        Object value = ((oh5.n) this.f149008d).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (WxRefreshLayout) value;
    }

    public final WxRecyclerView D3() {
        Object value = ((oh5.n) this.f149010f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (WxRecyclerView) value;
    }

    public final boolean E3() {
        return ((v) ((p80.m0) ((q80.a1) bv4.n0.c(q80.a1.class))).aa(getActivity())).D3();
    }

    public final void F3() {
        List data;
        WxRecyclerAdapter wxRecyclerAdapter = this.f149014m;
        if (wxRecyclerAdapter != null) {
            if (wxRecyclerAdapter != null && (data = wxRecyclerAdapter.getData()) != null) {
                data.clear();
            }
            WxRecyclerAdapter wxRecyclerAdapter2 = this.f149014m;
            if (wxRecyclerAdapter2 != null) {
                wxRecyclerAdapter2.notifyDataSetChanged();
                return;
            }
            return;
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        Object objA = d05.z.f207384a.a(activity).a(v.class);
        kotlin.jvm.internal.o.f(objA, "get(...)");
        WxRecyclerAdapter wxRecyclerAdapterT2 = q80.r0.T2((q80.r0) objA, false, 1, null);
        wxRecyclerAdapterT2.E = this.f149023v;
        if (E3()) {
            c75.n0.O(wxRecyclerAdapterT2, this.f149012h, false, 2, null);
        }
        D3().setAdapter(wxRecyclerAdapterT2);
        this.f149014m = wxRecyclerAdapterT2;
    }

    public final void G3() {
        D3().setVisibility(0);
        Object value = ((oh5.n) this.f149011g).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view = (View) value;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ringtone/uic/RingtoneSelectMainUIC", "showSearchResultView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/ringtone/uic/RingtoneSelectMainUIC", "showSearchResultView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        List data;
        super.onActivityResult(i16, i17, intent);
        if (i17 == 6) {
            getActivity().setResult(6, getIntent());
            getActivity().finish();
        }
        if (i16 == 11111 && i17 == -1) {
            WxRecyclerAdapter wxRecyclerAdapter = this.f149014m;
            if ((wxRecyclerAdapter == null || (data = wxRecyclerAdapter.getData()) == null || data.isEmpty()) ? false : true) {
                return;
            }
            B3(true, false);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((b3) d05.z.f207384a.a(activity).a(b3.class)).f149037f = 1;
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ma()).b(23, this.f149025x);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        String stringExtra = getIntent().getStringExtra("ringtone_select_ringtone");
        if (stringExtra != null) {
            this.f149017p = cm3.l.E.f(stringExtra);
        }
        C3().setOnSimpleAction(new p2(this));
        if (E3()) {
            C3().getCommonConfig().f236602d = false;
        }
        C3().getCommonConfig().f236614p = true;
        C3().getCommonConfig().f236615q = false;
        WxLinearLayoutManager wxLinearLayoutManager = this.f149015n;
        wxLinearLayoutManager.f7553q = true;
        D3().setLayoutManager(wxLinearLayoutManager);
        D3().setItemViewCacheSize(0);
        if (E3()) {
            jm3.a0 a0Var = new jm3.a0(is4.a.h(getActivity(), R.dimen.dj));
            this.f149016o = a0Var;
            a0Var.f281248h = new q2(this);
            a0Var.b(D3());
            D3().f(new r2(this));
        } else {
            D3().N(new jm3.t(getActivity()));
        }
        findViewById(R.id.m5s).setOnClickListener(new s2(this));
        F3();
        if (E3()) {
            B3(true, false);
        } else {
            C3().setRefreshingState(true);
        }
        kotlinx.coroutines.l.d(getMainScope(), null, null, new i2(this, null), 3, null);
        C3().postDelayed(new t2(this), 100L);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        D3().setAdapter(null);
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ma()).o(23, this.f149025x);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
    }
}
