package com.tencent.mm.plugin.appbrand.page;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* loaded from: classes3.dex */
public class l0 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f81724d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandMenuHeader f81725e;

    public l0(AppBrandMenuHeader appBrandMenuHeader, List list) {
        this.f81725e = appBrandMenuHeader;
        this.f81724d = list;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect rect, View view, RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var) {
        super.e(rect, view, recyclerView, e3Var);
        rect.set(0, 0, 0, ((RecyclerView.LayoutParams) view.getLayoutParams()).b() == this.f81724d.size() + (-1) ? 0 : s65.x.a(this.f81725e.getContext(), 8.0f));
    }
}
