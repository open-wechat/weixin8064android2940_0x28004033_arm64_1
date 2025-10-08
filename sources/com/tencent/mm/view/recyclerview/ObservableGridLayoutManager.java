package com.tencent.mm.view.recyclerview;

import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.w2;
import c75.t;
import kotlin.Metadata;
import oh5.n;
import qt2.a;
import rt2.h0;
import rt2.j0;
import rt2.m0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/view/recyclerview/ObservableGridLayoutManager;", "Lcom/tencent/mm/view/recyclerview/WxGridLayoutManager;", "c75/t", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class ObservableGridLayoutManager extends WxGridLayoutManager {
    public t D;

    @Override // com.tencent.mm.view.recyclerview.WxGridLayoutManager, androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(w2 w2Var, e3 e3Var) {
        t tVar = this.D;
        if (tVar != null) {
            m0 m0Var = ((j0) tVar).f349473a;
            h0 h0Var = (h0) ((n) m0Var.f349484h).getValue();
            if (h0Var != null ? h0Var.f349443g : false) {
                m0Var.L3();
                c2 adapter = m0Var.I3().getAdapter();
                a aVar = adapter instanceof a ? (a) adapter : null;
                if (aVar != null) {
                    aVar.f339716y = true;
                }
            }
        }
        super.onLayoutChildren(w2Var, e3Var);
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(e3 e3Var) {
        super.onLayoutCompleted(e3Var);
        t tVar = this.D;
        if (tVar != null) {
            m0 m0Var = ((j0) tVar).f349473a;
            String str = m0Var.f349482f;
            m0Var.M3(0L);
        }
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i16, w2 w2Var, e3 e3Var) {
        return super.scrollVerticallyBy(i16, w2Var, e3Var);
    }
}
