package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;

/* loaded from: classes2.dex */
public final class j80 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k80 f126742d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j80(k80 k80Var) {
        super(0);
        this.f126742d = k80Var;
    }

    @Override // di5.a
    public Object invoke() {
        Fragment fragment = this.f126742d.getFragment();
        FinderHomeTabFragment finderHomeTabFragment = fragment instanceof FinderHomeTabFragment ? (FinderHomeTabFragment) fragment : null;
        return Integer.valueOf(finderHomeTabFragment != null ? finderHomeTabFragment.f121580p : 0);
    }
}
