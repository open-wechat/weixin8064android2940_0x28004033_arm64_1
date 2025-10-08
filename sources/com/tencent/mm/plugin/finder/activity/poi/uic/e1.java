package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.poi.fragment.FinderPoiTabFragment;
import com.tencent.mm.plugin.finder.feed.cm;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f96229d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Fragment f96230e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(f1 f1Var, Fragment fragment) {
        super(0);
        this.f96229d = f1Var;
        this.f96230e = fragment;
    }

    @Override // di5.a
    public Object invoke() {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        f1 f1Var = this.f96229d;
        AppCompatActivity activity = f1Var.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        cm cmVar = new cm((MMActivity) activity, 2, f1Var.C3(), false, 8, null);
        Fragment fragment = this.f96230e;
        View view = fragment.getView();
        if (view != null && (refreshLoadMoreLayout = (RefreshLoadMoreLayout) view.findViewById(R.id.m6e)) != null) {
            cmVar.f101166n = refreshLoadMoreLayout;
            refreshLoadMoreLayout.setSuperNestedScroll(true);
        }
        View view2 = fragment.getView();
        cmVar.A = view2 != null ? view2.findViewById(R.id.f40819dg3) : null;
        cmVar.B = f1Var.B3();
        FinderPoiTabFragment finderPoiTabFragment = fragment instanceof FinderPoiTabFragment ? (FinderPoiTabFragment) fragment : null;
        cmVar.C = finderPoiTabFragment != null ? finderPoiTabFragment.f96092y : null;
        f1Var.E3();
        return cmVar;
    }
}
