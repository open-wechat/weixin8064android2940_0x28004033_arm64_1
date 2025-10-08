package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;

/* loaded from: classes2.dex */
public final class f60 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g60 f126311d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f60(g60 g60Var) {
        super(0);
        this.f126311d = g60Var;
    }

    @Override // di5.a
    public Object invoke() {
        Fragment fragment = this.f126311d.getFragment();
        kotlin.jvm.internal.o.e(fragment, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment");
        return Integer.valueOf(((FinderHomeTabFragment) fragment).f121580p);
    }
}
