package com.tencent.mm.ui.chatting.search.multi.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.g0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponentFragment;
import cz4.a1;
import cz4.a2;
import cz4.f1;
import cz4.i1;
import cz4.k2;
import cz4.n0;
import cz4.p1;
import cz4.s0;
import cz4.u1;
import cz4.v2;
import d05.u;
import d05.z;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.r0;
import xy4.n;
import yy4.k;
import zy4.d;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/ui/chatting/search/multi/fragment/FTSMultiNormalResultFragment;", "Lcom/tencent/mm/ui/component/UIComponentFragment;", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class FTSMultiNormalResultFragment extends UIComponentFragment {

    /* renamed from: n */
    public final int f190161n;

    /* renamed from: o */
    public View f190162o;

    /* renamed from: p */
    public RecyclerView f190163p;

    /* renamed from: q */
    public TextView f190164q;

    /* renamed from: r */
    public n f190165r;

    /* renamed from: s */
    public int f190166s;

    public FTSMultiNormalResultFragment(int i16) {
        this.f190161n = i16;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        return r0.f327433d;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public void T() {
        g0 g0Var;
        a.a("com/tencent/mm/ui/chatting/search/multi/fragment/FTSMultiNormalResultFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleFocused", "()V", this);
        super.T();
        a2 a2VarX = X();
        boolean z16 = ((a2VarX == null || (g0Var = a2VarX.f207063i) == null) ? null : (k) g0Var.getValue()) == k.f440621f;
        m2.j("MicroMsg.FTSMultiNormalResultFragment", "onUserVisibleFocused >> " + this.f190161n + ", " + z16 + ", " + this.f190166s, null);
        if (z16) {
            bz4.a aVar = bz4.a.f18829a;
            int i16 = this.f190166s;
            FragmentActivity activity = getActivity();
            o.d(activity);
            z zVar = z.f207384a;
            if (!(activity instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            int iE3 = ((cz4.z) zVar.a((AppCompatActivity) activity).a(cz4.z.class)).E3();
            FragmentActivity activity2 = getActivity();
            o.d(activity2);
            z zVar2 = z.f207384a;
            if (!(activity2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            aVar.f(i16, iE3, ((cz4.z) zVar2.a((AppCompatActivity) activity2).a(cz4.z.class)).C3());
        }
        a.h(this, "com/tencent/mm/ui/chatting/search/multi/fragment/FTSMultiNormalResultFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleFocused", "()V");
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public void U() {
        a.a("com/tencent/mm/ui/chatting/search/multi/fragment/FTSMultiNormalResultFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleUnFocused", "()V", this);
        super.U();
        a.h(this, "com/tencent/mm/ui/chatting/search/multi/fragment/FTSMultiNormalResultFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleUnFocused", "()V");
    }

    public final void W(ArrayList arrayList) {
        StringBuilder sb6 = new StringBuilder("dealResult >> ");
        int i16 = this.f190161n;
        sb6.append(i16);
        sb6.append(", ");
        boolean z16 = true;
        sb6.append(arrayList == null || arrayList.isEmpty());
        m2.j("MicroMsg.FTSMultiNormalResultFragment", sb6.toString(), null);
        this.f190166s = arrayList != null ? arrayList.size() : 0;
        u uVar = u.f207372a;
        FragmentActivity activity = getActivity();
        o.d(activity);
        if (((cz4.z) uVar.b(activity).a(cz4.z.class)).f207298o) {
            i16++;
        }
        FragmentActivity activity2 = getActivity();
        o.d(activity2);
        if (i16 == ((v2) uVar.b(activity2).a(v2.class)).f207264p) {
            bz4.a aVar = bz4.a.f18829a;
            int i17 = this.f190166s;
            FragmentActivity activity3 = getActivity();
            o.d(activity3);
            int iE3 = ((cz4.z) uVar.b(activity3).a(cz4.z.class)).E3();
            FragmentActivity activity4 = getActivity();
            o.d(activity4);
            aVar.f(i17, iE3, ((cz4.z) uVar.b(activity4).a(cz4.z.class)).C3());
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            z16 = false;
        }
        if (z16) {
            TextView textView = this.f190164q;
            if (textView != null) {
                a2 a2VarX = X();
                textView.setText(a2VarX != null ? a2VarX.B3() : null);
            }
            TextView textView2 = this.f190164q;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            RecyclerView recyclerView = this.f190163p;
            if (recyclerView == null) {
                return;
            }
            recyclerView.setVisibility(8);
            return;
        }
        RecyclerView recyclerView2 = this.f190163p;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(0);
        }
        TextView textView3 = this.f190164q;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        n nVar = this.f190165r;
        if (nVar == null) {
            RecyclerView recyclerView3 = this.f190163p;
            if (recyclerView3 != null) {
                recyclerView3.setLayoutManager(new LinearLayoutManager(getActivity()));
            }
            a2 a2VarX2 = X();
            n nVarC3 = a2VarX2 != null ? a2VarX2.C3() : null;
            this.f190165r = nVarC3;
            if (nVarC3 != null) {
                FragmentActivity activity5 = getActivity();
                o.d(activity5);
                String query = ((k2) uVar.b(activity5).a(k2.class)).f207172f;
                o.g(query, "query");
                m2.j("MicroMsg.FTSMultiNormalResultAdapter", "updateCurrentQuery >> ".concat(query), null);
                nVarC3.f428438g = query;
            }
            RecyclerView recyclerView4 = this.f190163p;
            if (recyclerView4 == null) {
                return;
            }
            recyclerView4.setAdapter(this.f190165r);
            return;
        }
        FragmentActivity activity6 = getActivity();
        o.d(activity6);
        String query2 = ((k2) uVar.b(activity6).a(k2.class)).f207172f;
        o.g(query2, "query");
        m2.j("MicroMsg.FTSMultiNormalResultAdapter", "updateCurrentQuery >> ".concat(query2), null);
        nVar.f428438g = query2;
        RecyclerView recyclerView5 = this.f190163p;
        if (recyclerView5 != null) {
            recyclerView5.setAdapter(null);
        }
        RecyclerView recyclerView6 = this.f190163p;
        if (recyclerView6 != null) {
            recyclerView6.setAdapter(this.f190165r);
        }
        RecyclerView recyclerView7 = this.f190163p;
        if (recyclerView7 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            a.d(recyclerView7, arrayList2.toArray(), "com/tencent/mm/ui/chatting/search/multi/fragment/FTSMultiNormalResultFragment", "dealResult", "(Ljava/util/ArrayList;)V", "Undefined", "scrollToPosition", "(I)V");
            recyclerView7.Z0(((Integer) arrayList2.get(0)).intValue());
            a.f(recyclerView7, "com/tencent/mm/ui/chatting/search/multi/fragment/FTSMultiNormalResultFragment", "dealResult", "(Ljava/util/ArrayList;)V", "Undefined", "scrollToPosition", "(I)V");
        }
    }

    public final a2 X() {
        switch (this.f190161n) {
            case 1:
                FragmentActivity activity = getActivity();
                o.d(activity);
                z zVar = z.f207384a;
                if (activity instanceof AppCompatActivity) {
                    return (a2) zVar.a((AppCompatActivity) activity).a(s0.class);
                }
                throw new IllegalStateException("Check failed.".toString());
            case 2:
                FragmentActivity activity2 = getActivity();
                o.d(activity2);
                z zVar2 = z.f207384a;
                if (activity2 instanceof AppCompatActivity) {
                    return (a2) zVar2.a((AppCompatActivity) activity2).a(u1.class);
                }
                throw new IllegalStateException("Check failed.".toString());
            case 3:
                FragmentActivity activity3 = getActivity();
                o.d(activity3);
                z zVar3 = z.f207384a;
                if (activity3 instanceof AppCompatActivity) {
                    return (a2) zVar3.a((AppCompatActivity) activity3).a(f1.class);
                }
                throw new IllegalStateException("Check failed.".toString());
            case 4:
                FragmentActivity activity4 = getActivity();
                o.d(activity4);
                z zVar4 = z.f207384a;
                if (activity4 instanceof AppCompatActivity) {
                    return (a2) zVar4.a((AppCompatActivity) activity4).a(i1.class);
                }
                throw new IllegalStateException("Check failed.".toString());
            case 5:
                FragmentActivity activity5 = getActivity();
                o.d(activity5);
                z zVar5 = z.f207384a;
                if (activity5 instanceof AppCompatActivity) {
                    return (a2) zVar5.a((AppCompatActivity) activity5).a(n0.class);
                }
                throw new IllegalStateException("Check failed.".toString());
            case 6:
                FragmentActivity activity6 = getActivity();
                o.d(activity6);
                z zVar6 = z.f207384a;
                if (activity6 instanceof AppCompatActivity) {
                    return (a2) zVar6.a((AppCompatActivity) activity6).a(p1.class);
                }
                throw new IllegalStateException("Check failed.".toString());
            case 7:
                FragmentActivity activity7 = getActivity();
                o.d(activity7);
                z zVar7 = z.f207384a;
                if (activity7 instanceof AppCompatActivity) {
                    return (a2) zVar7.a((AppCompatActivity) activity7).a(a1.class);
                }
                throw new IllegalStateException("Check failed.".toString());
            default:
                return null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public int getLayoutId() {
        return R.layout.bcq;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        g0 g0Var;
        o.g(inflater, "inflater");
        StringBuilder sb6 = new StringBuilder("onCreateView >> resultType: ");
        int i16 = this.f190161n;
        sb6.append(i16);
        m2.j("MicroMsg.FTSMultiNormalResultFragment", sb6.toString(), null);
        if (this.f190162o == null) {
            m2.j("MicroMsg.FTSMultiNormalResultFragment", "onCreateView >> inflate view resultType: " + i16, null);
            View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
            this.f190162o = viewOnCreateView;
            RecyclerView recyclerView = viewOnCreateView != null ? (RecyclerView) viewOnCreateView.findViewById(R.id.gg6) : null;
            this.f190163p = recyclerView;
            if (recyclerView != null) {
                recyclerView.setOnTouchListener(new d(this));
            }
            View view = this.f190162o;
            this.f190164q = view != null ? (TextView) view.findViewById(R.id.kcl) : null;
            a2 a2VarX = X();
            if (((a2VarX == null || (g0Var = a2VarX.f207063i) == null) ? null : (k) g0Var.getValue()) == k.f440621f) {
                a2 a2VarX2 = X();
                W(a2VarX2 != null ? a2VarX2.f207064m : null);
            }
            a2 a2VarX3 = X();
            g0 g0Var2 = a2VarX3 != null ? a2VarX3.f207063i : null;
            if (g0Var2 != null) {
                g0Var2.observe(this, new zy4.c(this));
            }
        }
        return this.f190162o;
    }
}
