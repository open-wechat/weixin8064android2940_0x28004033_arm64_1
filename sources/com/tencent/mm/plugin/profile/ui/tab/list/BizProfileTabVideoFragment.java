package com.tencent.mm.plugin.profile.ui.tab.list;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.v2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.tab.data.BizProfileDataFetcher;
import com.tencent.mm.plugin.profile.ui.tab.view.BizProfileRecyclerView;
import ie0.a;
import ig3.a0;
import ig3.b0;
import ig3.c0;
import ig3.d0;
import ig3.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wq4.sj;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabVideoFragment;", "Lcom/tencent/mm/plugin/profile/ui/tab/list/BaseBizProfileFragment;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class BizProfileTabVideoFragment extends BaseBizProfileFragment {

    /* renamed from: i */
    public a0 f145281i;

    /* renamed from: m */
    public final List f145282m = new ArrayList();

    /* renamed from: n */
    public BizProfileRecyclerView f145283n;

    @Override // com.tencent.mm.plugin.profile.ui.tab.list.BaseBizProfileFragment, pp2.l4
    public void D() {
        BizProfileRecyclerView bizProfileRecyclerViewS = S();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(bizProfileRecyclerViewS, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabVideoFragment", "onAppBarLayoutExpand", "()V", "Undefined", "scrollToPosition", "(I)V");
        bizProfileRecyclerViewS.Z0(((Integer) arrayList.get(0)).intValue());
        a.f(bizProfileRecyclerViewS, "com/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabVideoFragment", "onAppBarLayoutExpand", "()V", "Undefined", "scrollToPosition", "(I)V");
    }

    public BizProfileRecyclerView S() {
        BizProfileRecyclerView bizProfileRecyclerView = this.f145283n;
        if (bizProfileRecyclerView != null) {
            return bizProfileRecyclerView;
        }
        o.o("mRecyclerView");
        throw null;
    }

    public void T(BizProfileDataFetcher dataFetcher) {
        o.g(dataFetcher, "dataFetcher");
        this.f145265d = dataFetcher;
        P().f145194i.observe(this, new d0(this));
        P().f145196n.observe(this, new e0(this));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        o.g(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.a1e, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(R.id.lqa);
        o.f(viewFindViewById, "findViewById(...)");
        this.f145283n = (BizProfileRecyclerView) viewFindViewById;
        S().setLayoutManager(new LinearLayoutManager(getActivity()));
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("contact") : null;
        o.d(string);
        this.f145281i = new a0(this.f145282m, string);
        v2 recycledViewPool = S().getRecycledViewPool();
        o.f(recycledViewPool, "getRecycledViewPool(...)");
        recycledViewPool.e(0, 20);
        S().setRecycledViewPool(recycledViewPool);
        BizProfileRecyclerView bizProfileRecyclerViewS = S();
        a0 a0Var = this.f145281i;
        if (a0Var == null) {
            o.o("mVideoAdapter");
            throw null;
        }
        bizProfileRecyclerViewS.setAdapter(a0Var);
        S().setOnScrollToTopListener(new b0(this));
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        LinkedList linkedList;
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        List list = this.f145282m;
        if (((ArrayList) list).isEmpty()) {
            sj sjVar = O().f400834h;
            boolean z16 = false;
            if (sjVar != null && (linkedList = sjVar.f409895d) != null && (!linkedList.isEmpty())) {
                z16 = true;
            }
            if (z16) {
                LinkedList Msg = O().f400834h.f409895d;
                o.f(Msg, "Msg");
                ((ArrayList) list).addAll(Msg);
                a0 a0Var = this.f145281i;
                if (a0Var == null) {
                    o.o("mVideoAdapter");
                    throw null;
                }
                a0Var.notifyDataSetChanged();
            }
        }
        a0 a0Var2 = this.f145281i;
        if (a0Var2 != null) {
            a0Var2.f269917i = new c0(this);
        } else {
            o.o("mVideoAdapter");
            throw null;
        }
    }
}
