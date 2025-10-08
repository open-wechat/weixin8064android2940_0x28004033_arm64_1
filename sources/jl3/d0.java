package jl3;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.y1;
import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoOneFragment;
import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoThreeFragment;

/* loaded from: classes9.dex */
public final class d0 extends y1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(DemoThreeFragment demoThreeFragment, FragmentManager fragmentManager) {
        super(fragmentManager, 0);
        kotlin.jvm.internal.o.d(fragmentManager);
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return 3;
    }

    @Override // androidx.fragment.app.y1
    public Fragment getItem(int i16) {
        return new DemoOneFragment();
    }

    @Override // androidx.viewpager.widget.a
    public CharSequence getPageTitle(int i16) {
        return "\u9875\u9762" + (i16 + 1);
    }
}
