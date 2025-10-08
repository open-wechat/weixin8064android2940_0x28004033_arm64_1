package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.Set;
import wq4.li2;
import wq4.zd2;
import wq4.zi2;

/* loaded from: classes2.dex */
public final class gw extends h42.d {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ mw f126497g;

    public gw(mw mwVar) {
        this.f126497g = mwVar;
    }

    @Override // h42.d
    public boolean l0() {
        return false;
    }

    @Override // h42.d
    public boolean m0(h42.c dispatcher, h42.a event) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(event, "event");
        return event instanceof g42.f;
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        c75.s0 s0Var;
        BaseFinderFeed baseFinderFeed;
        boolean zContainsKey;
        li2 li2Var;
        zi2 zi2Var;
        li2 li2Var2;
        zi2 zi2Var2;
        li2 li2Var3;
        zi2 zi2Var3;
        BaseFinderFeed baseFinderFeed2;
        kotlin.jvm.internal.o.g(ev5, "ev");
        mw mwVar = this.f126497g;
        RecyclerView recyclerView = (RecyclerView) ((oh5.n) mwVar.f127129d).getValue();
        androidx.recyclerview.widget.c2 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        if (wxRecyclerAdapter != null && (ev5 instanceof g42.f)) {
            g42.f fVar = (g42.f) ev5;
            int i16 = fVar.f236016d;
            if (i16 == 2) {
                c75.s0 s0Var2 = (c75.s0) c75.n0.V(wxRecyclerAdapter, fVar.f236022j, false, 2, null);
                if (s0Var2 == null || (baseFinderFeed2 = (BaseFinderFeed) s0Var2.f20435i) == null) {
                    return;
                }
                mwVar.D3(baseFinderFeed2);
                return;
            }
            if (i16 != 3 || (s0Var = (c75.s0) c75.n0.V(wxRecyclerAdapter, fVar.f236022j, false, 2, null)) == null || (baseFinderFeed = (BaseFinderFeed) s0Var.f20435i) == null) {
                return;
            }
            zd2 object_extend = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
            boolean z16 = false;
            if (object_extend != null && (li2Var3 = (li2) object_extend.getCustom(3)) != null && (zi2Var3 = (zi2) li2Var3.getCustom(4)) != null) {
                z16 = zi2Var3.getBoolean(0);
            }
            zd2 object_extend2 = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
            int integer = (object_extend2 == null || (li2Var2 = (li2) object_extend2.getCustom(3)) == null || (zi2Var2 = (zi2) li2Var2.getCustom(4)) == null) ? -1 : zi2Var2.getInteger(1);
            zd2 object_extend3 = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
            com.tencent.mm.protobuf.g byteString = (object_extend3 == null || (li2Var = (li2) object_extend3.getCustom(3)) == null || (zi2Var = (zi2) li2Var.getCustom(4)) == null) ? null : zi2Var.getByteString(2);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfilePreloadUIC", "[handlePreloadOnProgress] isPreload:" + z16 + ", preloadWaitTime:" + integer + ", offset:" + fVar.f236020h, null);
            if (z16) {
                String userName = baseFinderFeed.getFeedObject().getUserName();
                wq4.mj bizInfo = baseFinderFeed.getFeedObject().getBizInfo();
                if (integer <= 0 || fVar.f236020h < integer || baseFinderFeed.getIsDeepEnjoy()) {
                    return;
                }
                Set set = mwVar.f127130e;
                if (set.contains(userName) || bizInfo != null) {
                    return;
                }
                cl2.g0 g0Var = cl2.g0.f24678a;
                kotlin.jvm.internal.o.g(userName, "userName");
                synchronized (g0Var) {
                    zContainsKey = cl2.g0.f24679b.containsKey(userName);
                }
                if (zContainsKey) {
                    return;
                }
                set.add(userName);
                mwVar.E3(userName, "handlePreloadOnProgress", baseFinderFeed.getFeedObject(), byteString);
            }
        }
    }
}
