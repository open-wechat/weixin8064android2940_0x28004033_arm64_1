package com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment;

import android.content.res.Resources;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import jl3.d0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/repairer/ui/demo/refresh/fragment/DemoThreeFragment;", "Lcom/tencent/mm/plugin/repairer/ui/demo/refresh/fragment/BaseFragment;", "<init>", "()V", "jl3/d0", "ui-repairer_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class DemoThreeFragment extends BaseFragment {

    /* renamed from: f, reason: collision with root package name */
    public ViewPager f148770f;

    /* renamed from: g, reason: collision with root package name */
    public TabLayout f148771g;

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public void S() {
    }

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public void T(View view) throws Resources.NotFoundException {
        o.g(view, "view");
        this.f148770f = (ViewPager) view.findViewById(R.id.p16);
        this.f148771g = (TabLayout) view.findViewById(R.id.nup);
        FragmentActivity activity = getActivity();
        d0 d0Var = new d0(this, activity != null ? activity.getSupportFragmentManager() : null);
        ViewPager viewPager = this.f148770f;
        if (viewPager != null) {
            viewPager.setAdapter(d0Var);
        }
        TabLayout tabLayout = this.f148771g;
        if (tabLayout != null) {
            tabLayout.setupWithViewPager(this.f148770f);
        }
    }

    @Override // com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.BaseFragment
    public int getLayoutId() {
        return R.layout.cff;
    }
}
