package com.tencent.mm.ui.widget.dialog;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes12.dex */
public class i2 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f198491d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMFilterDialog f198492e;

    public i2(MMFilterDialog mMFilterDialog, int i16) {
        this.f198492e = mMFilterDialog;
        this.f198491d = i16;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect rect, View view, RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var) {
        super.e(rect, view, recyclerView, e3Var);
        if (recyclerView.u0(view) != 0) {
            v2 v2Var = this.f198492e.f198305o;
            if (v2Var == v2.Border || v2Var == v2.Grey) {
                rect.left = this.f198491d;
            }
        }
    }
}
