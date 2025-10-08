package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class u6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n7 f180265d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6(n7 n7Var) {
        super(0);
        this.f180265d = n7Var;
    }

    @Override // di5.a
    public Object invoke() {
        n7 n7Var = this.f180265d;
        View viewFindViewById = n7Var.i().findViewById(R.id.f40338bm0);
        viewFindViewById.setOnTouchListener(new s6(viewFindViewById, n7Var));
        viewFindViewById.setOnClickListener(new t6(n7Var));
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = eo.j0.a(viewFindViewById.getContext(), -1);
            viewFindViewById.setLayoutParams(marginLayoutParams);
        }
        return viewFindViewById;
    }
}
