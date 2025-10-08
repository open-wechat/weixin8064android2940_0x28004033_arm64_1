package com.tencent.mm.plugin.fav.ui.gallery;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class k1 extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f95399d;

    public k1(r1 r1Var, Context context) {
        this.f95399d = context;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect rect, View view, RecyclerView recyclerView, e3 e3Var) {
        int dimension = (int) this.f95399d.getResources().getDimension(R.dimen.f36709ib);
        rect.bottom = dimension;
        rect.top = dimension;
        rect.left = dimension;
        rect.right = dimension;
    }
}
