package com.google.android.material.internal;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import l0.i0;
import l0.r;

/* loaded from: classes12.dex */
public class NavigationMenuView extends RecyclerView implements i0 {
    public NavigationMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // l0.i0
    public void r(r rVar) {
    }

    public NavigationMenuView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        setLayoutManager(new LinearLayoutManager(context, 1, false));
    }
}
