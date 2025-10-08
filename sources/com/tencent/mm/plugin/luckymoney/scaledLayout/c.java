package com.tencent.mm.plugin.luckymoney.scaledLayout;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes14.dex */
public class c extends e {
    public c(RecyclerView.LayoutManager layoutManager) {
        super(layoutManager, null);
    }

    @Override // com.tencent.mm.plugin.luckymoney.scaledLayout.e
    public int a(View view) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        return this.f137063a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
    }

    @Override // com.tencent.mm.plugin.luckymoney.scaledLayout.e
    public int b(View view) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        return this.f137063a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
    }

    @Override // com.tencent.mm.plugin.luckymoney.scaledLayout.e
    public int c() {
        return this.f137063a.getPaddingLeft();
    }

    @Override // com.tencent.mm.plugin.luckymoney.scaledLayout.e
    public int d() {
        RecyclerView.LayoutManager layoutManager = this.f137063a;
        return (layoutManager.getWidth() - layoutManager.getPaddingLeft()) - layoutManager.getPaddingRight();
    }

    @Override // com.tencent.mm.plugin.luckymoney.scaledLayout.e
    public int e() {
        RecyclerView.LayoutManager layoutManager = this.f137063a;
        return (layoutManager.getHeight() - layoutManager.getPaddingTop()) - layoutManager.getPaddingBottom();
    }
}
