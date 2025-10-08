package com.tencent.mm.plugin.finder.ui;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes13.dex */
public final class b6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i6 f121270d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinearLayoutManager f121271e;

    public b6(i6 i6Var, LinearLayoutManager linearLayoutManager) {
        this.f121270d = i6Var;
        this.f121271e = linearLayoutManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i6 i6Var = this.f121270d;
        RecyclerView recyclerView = i6Var.f121668k;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        i6Var.o(recyclerView, this.f121271e, 1, true);
        i6Var.f121672o = null;
    }
}
