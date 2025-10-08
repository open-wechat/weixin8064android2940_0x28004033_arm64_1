package com.tencent.mm.plugin.profile.ui.tab;

import android.content.Intent;
import android.content.res.Resources;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.profile.ui.widget.BizProfileServiceInfoDrawer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public final class b4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactWidgetTabBizInfo f145177d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f145178e;

    public b4(ContactWidgetTabBizInfo contactWidgetTabBizInfo, List list) {
        this.f145177d = contactWidgetTabBizInfo;
        this.f145178e = list;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        ContactWidgetTabBizInfo contactWidgetTabBizInfo = this.f145177d;
        BizProfileServiceInfoDrawer bizProfileServiceInfoDrawer = contactWidgetTabBizInfo.T;
        if (bizProfileServiceInfoDrawer != null) {
            com.tencent.mm.storage.d3 d3Var = contactWidgetTabBizInfo.f145148m;
            kotlin.jvm.internal.o.d(d3Var);
            String strH1 = d3Var.h1();
            kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
            int i16 = contactWidgetTabBizInfo.f145150o;
            long j16 = contactWidgetTabBizInfo.f145144g;
            Intent intent = contactWidgetTabBizInfo.f145141d.getIntent();
            v vVar = contactWidgetTabBizInfo.f145160w;
            List menuList = this.f145178e;
            kotlin.jvm.internal.o.g(menuList, "menuList");
            kotlin.jvm.internal.o.g(intent, "intent");
            if (bizProfileServiceInfoDrawer.q()) {
                return;
            }
            pg3.f fVar = bizProfileServiceInfoDrawer.builder;
            hg3.z zVar = fVar != null ? fVar.f327104d : null;
            hg3.u uVar = zVar instanceof hg3.u ? (hg3.u) zVar : null;
            if (uVar != null) {
                uVar.f261504e = strH1;
                ((ArrayList) uVar.f261505f).addAll(menuList);
                uVar.f261506g = i16;
                uVar.f261507h = j16;
                uVar.f261508i = intent;
                uVar.f261510n = vVar;
                pg3.f fVar2 = uVar.f261509m;
                if (fVar2 != null && (recyclerView = fVar2.g().getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                    adapter.notifyDataSetChanged();
                }
                bizProfileServiceInfoDrawer.setVisibility(4);
                bizProfileServiceInfoDrawer.getSquares().setVisibility(4);
                pg3.f fVar3 = bizProfileServiceInfoDrawer.builder;
                kotlin.jvm.internal.o.d(fVar3);
                pg3.d dVar = new pg3.d(bizProfileServiceInfoDrawer);
                RecyclerView recyclerView2 = fVar3.g().getRecyclerView();
                if (recyclerView2.getMeasuredHeight() <= 0) {
                    recyclerView2.getViewTreeObserver().addOnGlobalLayoutListener(new hg3.t(recyclerView2, uVar, fVar3, dVar));
                    return;
                }
                int iA = uVar.a(fVar3);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizProfileServiceInfoDrawerPresenter", "content measure ready, height: " + iA, null);
                dVar.invoke(Integer.valueOf(iA));
            }
        }
    }
}
