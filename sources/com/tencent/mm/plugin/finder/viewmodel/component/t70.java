package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;

/* loaded from: classes2.dex */
public final class t70 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u70 f127882d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t70(u70 u70Var) {
        super(0);
        this.f127882d = u70Var;
    }

    @Override // di5.a
    public Object invoke() {
        Fragment fragment = this.f127882d.getFragment();
        FinderHomeTabFragment finderHomeTabFragment = fragment instanceof FinderHomeTabFragment ? (FinderHomeTabFragment) fragment : null;
        return Integer.valueOf(finderHomeTabFragment != null ? finderHomeTabFragment.f121580p : 0);
    }
}
