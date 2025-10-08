package com.tencent.mm.plugin.finder.member.preview;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f114376d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(y0 y0Var) {
        super(0);
        this.f114376d = y0Var;
    }

    @Override // di5.a
    public Object invoke() {
        View view;
        View view2;
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        y0 y0Var = this.f114376d;
        AppCompatActivity activity = y0Var.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity;
        int i16 = y0Var.f114385m;
        i0 i0Var = new i0(mMActivity, 0, i16 != 0 ? i16 != 1 ? 0 : 208 : 207, false, i16, y0Var.f114382g);
        Fragment fragment = y0Var.getFragment();
        if (fragment != null && (view2 = fragment.getView()) != null && (refreshLoadMoreLayout = (RefreshLoadMoreLayout) view2.findViewById(R.id.m6e)) != null) {
            i0Var.f101166n = refreshLoadMoreLayout;
        }
        Fragment fragment2 = y0Var.getFragment();
        i0Var.f114312w = (fragment2 == null || (view = fragment2.getView()) == null) ? null : view.findViewById(R.id.f40819dg3);
        return i0Var;
    }
}
