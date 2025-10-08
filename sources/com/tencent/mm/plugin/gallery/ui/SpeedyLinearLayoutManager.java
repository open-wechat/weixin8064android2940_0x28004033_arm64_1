package com.tencent.mm.plugin.gallery.ui;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import qt2.d6;

/* loaded from: classes10.dex */
public class SpeedyLinearLayoutManager extends LinearLayoutManager {

    /* renamed from: v, reason: collision with root package name */
    public final float f130235v;

    public SpeedyLinearLayoutManager(Context context) {
        super(context);
        this.f130235v = 50.0f;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, e3 e3Var, int i16) {
        d6 d6Var = new d6(this, recyclerView.getContext());
        d6Var.f7684a = i16;
        startSmoothScroll(d6Var);
    }

    public SpeedyLinearLayoutManager(Context context, AttributeSet attributeSet, int i16, int i17) {
        super(context, attributeSet, i16, i17);
        this.f130235v = 50.0f;
    }
}
