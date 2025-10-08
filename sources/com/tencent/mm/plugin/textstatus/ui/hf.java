package com.tencent.mm.plugin.textstatus.ui;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes3.dex */
public final class hf extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final /* synthetic */ TextStatusSquareActivity f164053d;

    public hf(TextStatusSquareActivity textStatusSquareActivity) {
        this.f164053d = textStatusSquareActivity;
    }

    @Override // androidx.recyclerview.widget.m2
    public void d(Rect outRect, int i16, RecyclerView parent) {
        androidx.recyclerview.widget.c2 adapter;
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(parent, "parent");
        TextStatusSquareActivity textStatusSquareActivity = this.f164053d;
        WxRecyclerView wxRecyclerView = textStatusSquareActivity.f163761f;
        if (i16 == ((wxRecyclerView == null || (adapter = wxRecyclerView.getAdapter()) == null) ? 1 : adapter.getItemCount()) - 1) {
            outRect.bottom = is4.a.b(textStatusSquareActivity, 16);
        } else {
            outRect.bottom = is4.a.b(textStatusSquareActivity, 8);
        }
    }
}
