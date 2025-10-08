package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class xb implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yb f164443d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f164444e;

    public xb(yb ybVar, WxRecyclerAdapter wxRecyclerAdapter) {
        this.f164443d = ybVar;
        this.f164444e = wxRecyclerAdapter;
    }

    @Override // com.tencent.mm.modelbase.u0
    public final void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 netSceneBase) {
        e64.k1 k1Var;
        WxRecyclerAdapter wxRecyclerAdapter;
        kotlin.jvm.internal.o.g(netSceneBase, "netSceneBase");
        yb ybVar = this.f164443d;
        if (i16 == 0 && i17 == 0 && (k1Var = ((t54.g) netSceneBase).f361635f) != null) {
            ybVar.f164468e = k1Var.f219206e;
            ybVar.f164469f = k1Var.f219207f;
            ArrayList arrayList = new ArrayList();
            LinkedList linkedList = k1Var.f219205d;
            arrayList.addAll(linkedList);
            if (arrayList.size() > 1) {
                ph5.g0.t(arrayList, new wb());
            }
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                wxRecyclerAdapter = this.f164444e;
                if (!zHasNext) {
                    break;
                }
                Object next = it.next();
                if (next instanceof e64.b2) {
                    wxRecyclerAdapter.getData().add(new z54.b(ybVar.f164465b, (e64.b2) next));
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusLikeListActivity", "HistoryItemLoader: onSceneEnd likedSize=" + linkedList.size(), null);
            wxRecyclerAdapter.notifyDataSetChanged();
        }
        ybVar.f164466c.N(0);
    }
}
