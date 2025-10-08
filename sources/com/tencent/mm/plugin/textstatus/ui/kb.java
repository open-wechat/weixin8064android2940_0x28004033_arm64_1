package com.tencent.mm.plugin.textstatus.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes9.dex */
public final class kb implements c75.y0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f164120a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextStatusHistoryUI f164121b;

    public kb(WxRecyclerAdapter wxRecyclerAdapter, TextStatusHistoryUI textStatusHistoryUI) {
        this.f164120a = wxRecyclerAdapter;
        this.f164121b = textStatusHistoryUI;
    }

    @Override // c75.y0
    public void a(RecyclerView recyclerView, c75.w0 data) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(data, "data");
        if (data.f20466e >= this.f164120a.getItemCount() - 1) {
            TextStatusHistoryUI textStatusHistoryUI = this.f164121b;
            if (textStatusHistoryUI.f163700h) {
                return;
            }
            f64.o.f(f64.o.f226133a, 14L, null, null, 0L, null, 0L, 62, null);
            textStatusHistoryUI.f163700h = true;
        }
    }
}
