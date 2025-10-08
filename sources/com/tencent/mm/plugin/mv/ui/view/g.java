package com.tencent.mm.plugin.mv.ui.view;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes10.dex */
public final class g extends androidx.recyclerview.widget.e2 {

    /* renamed from: a */
    public final /* synthetic */ i f143026a;

    public g(i iVar) {
        this.f143026a = iVar;
    }

    @Override // androidx.recyclerview.widget.e2
    public void b() {
        RecyclerView recyclerView;
        i iVar = this.f143026a;
        if (iVar.f143051m != -1 || (recyclerView = iVar.f143046h) == null) {
            return;
        }
        recyclerView.post(new e(iVar));
    }

    @Override // androidx.recyclerview.widget.e2
    public void e(int i16, int i17) {
        RecyclerView recyclerView;
        i iVar = this.f143026a;
        if (iVar.f143051m != -1 || (recyclerView = iVar.f143046h) == null) {
            return;
        }
        recyclerView.post(new f(iVar));
    }
}
