package com.tencent.mm.plugin.mv.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes9.dex */
public class SpeedyLinearLayoutManager extends LinearLayoutManager {

    /* renamed from: v, reason: collision with root package name */
    public float f142943v;

    public SpeedyLinearLayoutManager(Context context, int i16, boolean z16) {
        super(context, i16, z16);
        this.f142943v = 50.0f;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var, int i16) {
        f4 f4Var = new f4(this, recyclerView.getContext());
        f4Var.f7684a = i16;
        startSmoothScroll(f4Var);
    }

    public SpeedyLinearLayoutManager(Context context, AttributeSet attributeSet, int i16, int i17) {
        super(context, attributeSet, i16, i17);
        this.f142943v = 50.0f;
    }
}
