package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class lz extends h42.d {

    /* renamed from: g */
    public final /* synthetic */ nz f127056g;

    public lz(nz nzVar) {
        this.f127056g = nzVar;
    }

    @Override // h42.d
    public boolean l0() {
        return false;
    }

    @Override // h42.d
    public boolean m0(h42.c dispatcher, h42.a event) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(event, "event");
        return (event instanceof h42.s) && ((h42.s) event).f258965d == 6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    @Override // h42.d
    public void n0(h42.a ev5) {
        View viewFindViewById;
        BaseFinderFeed next;
        kotlin.jvm.internal.o.g(ev5, "ev");
        if (ev5 instanceof h42.s) {
            h42.s sVar = (h42.s) ev5;
            if (sVar.f258965d == 6) {
                nz nzVar = this.f127056g;
                if (nzVar.getActivity() instanceof FinderHomeUI) {
                    AppCompatActivity activity = nzVar.getActivity();
                    kotlin.jvm.internal.o.g(activity, "activity");
                    View view = ((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).getActiveFragment().getView();
                    viewFindViewById = view != null ? view.findViewById(R.id.m6e) : null;
                } else {
                    viewFindViewById = nzVar.findViewById(R.id.m6e);
                }
                RefreshLoadMoreLayout refreshLoadMoreLayout = viewFindViewById instanceof RefreshLoadMoreLayout ? (RefreshLoadMoreLayout) viewFindViewById : null;
                RecyclerView recyclerView = refreshLoadMoreLayout != null ? refreshLoadMoreLayout.getRecyclerView() : null;
                androidx.recyclerview.widget.c2 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
                WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
                if (wxRecyclerAdapter != null) {
                    Iterator it = wxRecyclerAdapter.getData().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = 0;
                            break;
                        } else {
                            next = it.next();
                            if (((c75.c) next).getItemId() == sVar.f258972k) {
                                break;
                            }
                        }
                    }
                    BaseFinderFeed baseFinderFeed = next instanceof BaseFinderFeed ? next : null;
                    if (baseFinderFeed != null) {
                        nzVar.f127235g = baseFinderFeed;
                    }
                }
            }
        }
    }
}
