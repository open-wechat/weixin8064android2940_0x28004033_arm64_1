package com.tencent.mm.plugin.appbrand.widget.recent;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes8.dex */
public abstract class AppBrandRecentView extends RecyclerView {
    public k0 U1;
    public z1 V1;

    public AppBrandRecentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public abstract void f1();

    @Override // androidx.recyclerview.widget.RecyclerView
    public abstract androidx.recyclerview.widget.c2 getAdapter();

    public abstract int getCount();

    public abstract h0 getOnItemClickListener();

    public k0 getRefreshListener() {
        return this.U1;
    }

    public z1 getSceneFactory() {
        return this.V1;
    }

    public abstract void setDataQuery(i0 i0Var);

    public abstract void setOnItemClickListener(h0 h0Var);

    public void setRefreshListener(k0 k0Var) {
        this.U1 = k0Var;
    }

    public void setSceneFactory(z1 z1Var) {
        this.V1 = z1Var;
    }

    public AppBrandRecentView(Context context) {
        super(context, null);
    }
}
