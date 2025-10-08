package com.tencent.mm.plugin.finder.profile.widget;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.assist.s7;
import com.tencent.mm.plugin.finder.view.wb;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.aq0;
import wq4.rv1;
import wq4.sv1;
import wq4.ym2;

/* loaded from: classes3.dex */
public final class q3 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f117827d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b4 f117828e;

    public q3(int i16, b4 b4Var) {
        this.f117827d = i16;
        this.f117828e = b4Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public final void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var != null) {
            n1Var.setHasCallbackToQueue(true);
        }
        if (i16 == 0 && i17 == 0 && this.f117827d == 3) {
            com.tencent.mm.network.v0 reqResp = n1Var != null ? n1Var.getReqResp() : null;
            com.tencent.mm.modelbase.o oVar = reqResp instanceof com.tencent.mm.modelbase.o ? (com.tencent.mm.modelbase.o) reqResp : null;
            com.tencent.mm.protobuf.f fVar = oVar != null ? oVar.f66621b.f66604a : null;
            aq0 aq0Var = fVar instanceof aq0 ? (aq0) fVar : null;
            if (aq0Var != null) {
                StringBuilder sb6 = new StringBuilder("#doReserveInternal FinderAudienceReserveOpType_ReserveAll back coupon size: ");
                LinkedList list = aq0Var.getList(3);
                sb6.append(list != null ? Integer.valueOf(list.size()) : null);
                com.tencent.mm.sdk.platformtools.m2.j("FinderMoreLiveNoticeListWidget", sb6.toString(), null);
                ArrayList arrayList = new ArrayList();
                LinkedList<rv1> list2 = aq0Var.getList(3);
                if (list2 != null) {
                    for (rv1 rv1Var : list2) {
                        kotlin.jvm.internal.o.d(rv1Var);
                        ym2 ym2VarA = md2.o.a(rv1Var);
                        if (ym2VarA != null) {
                            if (!s7.a(ym2VarA)) {
                                ym2VarA = null;
                            }
                            if (ym2VarA != null) {
                                String string = rv1Var.getString(4);
                                if (string == null) {
                                    string = "";
                                }
                                arrayList.add(new wb(ym2VarA, string));
                            }
                        }
                    }
                }
                b4 b4Var = this.f117828e;
                com.tencent.mm.ui.widget.dialog.o3 o3Var = b4Var.f117638k;
                if (o3Var != null) {
                    o3Var.z();
                }
                sv1 sv1Var = b4Var.f117645r;
                if (sv1Var != null) {
                    RecyclerView recyclerView = b4Var.f117640m;
                    Object layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
                    LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                    b4.I.a(b4Var.f117629b, sv1Var, b4Var.f117646s, b4Var.D, null, "", 0L, b4Var.f117628a, arrayList, linearLayoutManager != null ? linearLayoutManager.w() : -1, b4Var);
                }
            }
        }
    }
}
