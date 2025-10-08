package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class gb implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hb f164001d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f164002e;

    public gb(hb hbVar, WxRecyclerAdapter wxRecyclerAdapter) {
        this.f164001d = hbVar;
        this.f164002e = wxRecyclerAdapter;
    }

    @Override // com.tencent.mm.modelbase.u0
    public final void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 netSceneBase) {
        e64.k1 k1Var;
        kotlin.jvm.internal.o.g(netSceneBase, "netSceneBase");
        hb hbVar = this.f164001d;
        if (i16 == 0 && i17 == 0 && (k1Var = ((t54.g) netSceneBase).f361635f) != null) {
            hbVar.f164048d = k1Var.f219206e;
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(k1Var.f219205d);
            if (arrayList.size() > 1) {
                ph5.g0.t(arrayList, new fb());
            }
            StringBuilder sb6 = new StringBuilder("loadNextPage: callback dataList size=");
            sb6.append(arrayList.size());
            sb6.append(", old size=");
            WxRecyclerAdapter wxRecyclerAdapter = this.f164002e;
            sb6.append(wxRecyclerAdapter.getData().size());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusHalfScreenLikeListUI", sb6.toString(), null);
            wxRecyclerAdapter.getData().clear();
            for (Object obj : arrayList) {
                if (obj instanceof e64.b2) {
                    wxRecyclerAdapter.getData().add(new z54.b(hbVar.f164045a, (e64.b2) obj));
                }
            }
            wxRecyclerAdapter.notifyDataSetChanged();
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout = hbVar.f164046b;
        if (refreshLoadMoreLayout != null) {
            refreshLoadMoreLayout.N(0);
        }
    }
}
