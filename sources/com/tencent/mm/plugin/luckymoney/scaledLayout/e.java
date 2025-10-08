package com.tencent.mm.plugin.luckymoney.scaledLayout;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes14.dex */
public abstract class e {

    /* renamed from: a */
    public final RecyclerView.LayoutManager f137063a;

    public e(RecyclerView.LayoutManager layoutManager, c cVar) {
        new Rect();
        this.f137063a = layoutManager;
    }

    public abstract int a(View view);

    public abstract int b(View view);

    public abstract int c();

    public abstract int d();

    public abstract int e();
}
