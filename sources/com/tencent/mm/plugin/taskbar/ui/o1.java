package com.tencent.mm.plugin.taskbar.ui;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes9.dex */
public class o1 extends LinearLayoutManager {

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ TaskBarView f162750v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(TaskBarView taskBarView, Context context) {
        super(context);
        this.f162750v = taskBarView;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: canScrollVertically */
    public boolean getF116385r() {
        int i16 = TaskBarView.W2;
        return !this.f162750v.p1();
    }
}
