package com.tencent.mm.plugin.textstatus.ui;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class lb extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinearLayoutManager f164138d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextStatusHistoryUI f164139e;

    public lb(LinearLayoutManager linearLayoutManager, TextStatusHistoryUI textStatusHistoryUI) {
        this.f164138d = linearLayoutManager;
        this.f164139e = textStatusHistoryUI;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusHistoryUI$initView$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (this.f164138d.y() >= r7.getItemCount() - 5) {
            p64.d dVar = this.f164139e.f163699g;
            if (dVar == null) {
                kotlin.jvm.internal.o.o("dataLoader");
                throw null;
            }
            dVar.b();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusHistoryUI$initView$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusHistoryUI$initView$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusHistoryUI$initView$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
