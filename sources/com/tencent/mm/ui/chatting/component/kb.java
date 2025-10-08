package com.tencent.mm.ui.chatting.component;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes3.dex */
public class kb extends androidx.recyclerview.widget.m2 {

    /* renamed from: d, reason: collision with root package name */
    public final int f187659d;

    public kb(int i16, int i17) {
        this.f187659d = i16;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect rect, View view, RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var) {
        rect.left = this.f187659d * (recyclerView.t0(view) % 4);
    }
}
