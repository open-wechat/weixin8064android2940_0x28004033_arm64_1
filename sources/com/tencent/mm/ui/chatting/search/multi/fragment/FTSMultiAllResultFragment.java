package com.tencent.mm.ui.chatting.search.multi.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponentFragment;
import cz4.c0;
import cz4.g0;
import cz4.h0;
import cz4.k2;
import d05.e;
import d05.u;
import d05.z;
import es2.q;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.r0;
import xy4.g;
import yy4.k;
import zy4.b;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/ui/chatting/search/multi/fragment/FTSMultiAllResultFragment;", "Lcom/tencent/mm/ui/component/UIComponentFragment;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class FTSMultiAllResultFragment extends UIComponentFragment {

    /* renamed from: n */
    public View f190155n;

    /* renamed from: o */
    public RecyclerView f190156o;

    /* renamed from: p */
    public TextView f190157p;

    /* renamed from: q */
    public g f190158q;

    /* renamed from: r */
    public boolean f190159r = true;

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        return r0.f327433d;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public void T() {
        a.a("com/tencent/mm/ui/chatting/search/multi/fragment/FTSMultiAllResultFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleFocused", "()V", this);
        super.T();
        u uVar = u.f207372a;
        FragmentActivity activity = getActivity();
        o.d(activity);
        k kVar = (k) ((h0) uVar.b(activity).a(h0.class)).f207121h.getValue();
        m2.j("MicroMsg.FTSMultiAllResultFragment", "onUserVisibleFocused >> " + kVar, null);
        if (kVar == k.f440620e) {
            m2.j("MicroMsg.FTSMultiAllResultFragment", "onUserVisibleFocused >> isRunning", null);
            FragmentActivity activity2 = getActivity();
            o.d(activity2);
            h0 h0Var = (h0) uVar.b(activity2).a(h0.class);
            m2.j("MicroMsg.FTSMultiItemAllResultUIC", "showDialog " + h0Var.f207119f, null);
            h0Var.F = e.launch$default(h0Var, null, null, new g0(h0Var, null), 3, null);
        }
        if (kVar == k.f440621f) {
            FragmentActivity activity3 = getActivity();
            o.d(activity3);
            h0 h0Var2 = (h0) uVar.b(activity3).a(h0.class);
            h0Var2.getClass();
            m2.j("MicroMsg.FTSMultiItemAllResultUIC", "reportExpose", null);
            bz4.a aVar = bz4.a.f18829a;
            int size = h0Var2.f207124n.size();
            AppCompatActivity activity4 = h0Var2.getActivity();
            o.g(activity4, "activity");
            z zVar = z.f207384a;
            int iE3 = ((cz4.z) zVar.a(activity4).a(cz4.z.class)).E3();
            AppCompatActivity activity5 = h0Var2.getActivity();
            o.g(activity5, "activity");
            aVar.f(size, iE3, ((cz4.z) zVar.a(activity5).a(cz4.z.class)).C3());
        }
        X();
        a.h(this, "com/tencent/mm/ui/chatting/search/multi/fragment/FTSMultiAllResultFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleFocused", "()V");
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public void U() {
        a.a("com/tencent/mm/ui/chatting/search/multi/fragment/FTSMultiAllResultFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleUnFocused", "()V", this);
        super.U();
        m2.j("MicroMsg.FTSMultiAllResultFragment", "onUserVisibleUnFocused", null);
        this.f190159r = true;
        a.h(this, "com/tencent/mm/ui/chatting/search/multi/fragment/FTSMultiAllResultFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleUnFocused", "()V");
    }

    public final void W(ArrayList arrayList) {
        u uVar = u.f207372a;
        FragmentActivity activity = getActivity();
        o.d(activity);
        ((h0) uVar.b(activity).a(h0.class)).C3();
        if (arrayList.isEmpty()) {
            m2.j("MicroMsg.FTSMultiAllResultFragment", "dealResult to show no data no first", null);
            TextView textView = this.f190157p;
            if (textView != null) {
                FragmentActivity activity2 = getActivity();
                o.d(activity2);
                h0 h0Var = (h0) uVar.b(activity2).a(h0.class);
                AppCompatActivity activity3 = h0Var.getActivity();
                o.g(activity3, "activity");
                String str = ((k2) z.f207384a.a(activity3).a(k2.class)).f207172f;
                m2.j("MicroMsg.FTSMultiItemAllResultUIC", "getEmptyResultString >> " + str, null);
                textView.setText(q.m(h0Var.getString(R.string.fgw), h0Var.getString(R.string.fgr), str));
            }
            TextView textView2 = this.f190157p;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            RecyclerView recyclerView = this.f190156o;
            if (recyclerView == null) {
                return;
            }
            recyclerView.setVisibility(8);
            return;
        }
        RecyclerView recyclerView2 = this.f190156o;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(0);
        }
        TextView textView3 = this.f190157p;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        if (this.f190158q != null) {
            m2.j("MicroMsg.FTSMultiAllResultFragment", "dealResult to show data no first", null);
            RecyclerView recyclerView3 = this.f190156o;
            if (recyclerView3 != null) {
                recyclerView3.setAdapter(null);
            }
            g gVar = this.f190158q;
            if (gVar != null) {
                gVar.f428419f = arrayList;
            }
            RecyclerView recyclerView4 = this.f190156o;
            if (recyclerView4 != null) {
                recyclerView4.setAdapter(gVar);
            }
            RecyclerView recyclerView5 = this.f190156o;
            if (recyclerView5 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                a.d(recyclerView5, arrayList2.toArray(), "com/tencent/mm/ui/chatting/search/multi/fragment/FTSMultiAllResultFragment", "dealResult", "(Ljava/util/ArrayList;)V", "Undefined", "scrollToPosition", "(I)V");
                recyclerView5.Z0(((Integer) arrayList2.get(0)).intValue());
                a.f(recyclerView5, "com/tencent/mm/ui/chatting/search/multi/fragment/FTSMultiAllResultFragment", "dealResult", "(Ljava/util/ArrayList;)V", "Undefined", "scrollToPosition", "(I)V");
                return;
            }
            return;
        }
        m2.j("MicroMsg.FTSMultiAllResultFragment", "dealResult to show data first", null);
        RecyclerView recyclerView6 = this.f190156o;
        if (recyclerView6 != null) {
            recyclerView6.setLayoutManager(new LinearLayoutManager(getActivity()));
        }
        FragmentActivity activity4 = getActivity();
        o.d(activity4);
        h0 h0Var2 = (h0) uVar.b(activity4).a(h0.class);
        if (h0Var2.f207127q == null) {
            g gVar2 = new g(h0Var2.getContext(), h0Var2.f207126p);
            h0Var2.f207127q = gVar2;
            gVar2.f428421h = h0Var2.f207125o;
            gVar2.f428420g = new c0(h0Var2);
        }
        g gVar3 = h0Var2.f207127q;
        o.d(gVar3);
        this.f190158q = gVar3;
        gVar3.f428419f = arrayList;
        RecyclerView recyclerView7 = this.f190156o;
        if (recyclerView7 == null) {
            return;
        }
        recyclerView7.setAdapter(gVar3);
    }

    public final void X() {
        m2.j("MicroMsg.FTSMultiAllResultFragment", "initFirstTimeData >> " + this.f190159r, null);
        if (this.f190159r) {
            u uVar = u.f207372a;
            FragmentActivity activity = getActivity();
            o.d(activity);
            k kVar = (k) ((h0) uVar.b(activity).a(h0.class)).f207121h.getValue();
            FragmentActivity activity2 = getActivity();
            o.d(activity2);
            h0 h0Var = (h0) uVar.b(activity2).a(h0.class);
            boolean z16 = h0Var.f207130t && !h0Var.B;
            m2.j("MicroMsg.FTSMultiAllResultFragment", "initFirstTimeData >> state: " + kVar + ", currentAllDone: " + z16, null);
            if (kVar != k.f440621f || z16) {
                return;
            }
            m2.j("MicroMsg.FTSMultiAllResultFragment", "initFirstTimeData to update data", null);
            FragmentActivity activity3 = getActivity();
            o.d(activity3);
            W(((h0) uVar.b(activity3).a(h0.class)).D3());
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public int getLayoutId() {
        return R.layout.bcq;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        o.g(inflater, "inflater");
        m2.j("MicroMsg.FTSMultiAllResultFragment", "onCreateView", null);
        View view = this.f190155n;
        if (view != null) {
            return view;
        }
        m2.j("MicroMsg.FTSMultiAllResultFragment", "onCreateView >> inflate view", null);
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        this.f190155n = viewOnCreateView;
        this.f190156o = viewOnCreateView != null ? (RecyclerView) viewOnCreateView.findViewById(R.id.gg6) : null;
        View view2 = this.f190155n;
        this.f190157p = view2 != null ? (TextView) view2.findViewById(R.id.kcl) : null;
        RecyclerView recyclerView = this.f190156o;
        if (recyclerView != null) {
            recyclerView.setOnTouchListener(new b(this));
        }
        X();
        FragmentActivity activity = getActivity();
        o.d(activity);
        z zVar = z.f207384a;
        if (!(activity instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((h0) zVar.a((AppCompatActivity) activity).a(h0.class)).f207121h.observe(this, new zy4.a(this));
        return this.f190155n;
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }
}
