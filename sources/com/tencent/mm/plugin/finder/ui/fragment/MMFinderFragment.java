package com.tencent.mm.plugin.finder.ui.fragment;

import ah0.v;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.ui.component.UIComponentFragment;
import d05.a0;
import ie0.a;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.o;
import pp2.h8;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/fragment/MMFinderFragment;", "Lcom/tencent/mm/ui/component/UIComponentFragment;", "<init>", "()V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public abstract class MMFinderFragment extends UIComponentFragment {
    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public void T() {
        a.a("com/tencent/mm/plugin/finder/ui/fragment/MMFinderFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleFocused", "()V", this);
        super.T();
        a.h(this, "com/tencent/mm/plugin/finder/ui/fragment/MMFinderFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleFocused", "()V");
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public void U() {
        a.a("com/tencent/mm/plugin/finder/ui/fragment/MMFinderFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleUnFocused", "()V", this);
        super.U();
        a.h(this, "com/tencent/mm/plugin/finder/ui/fragment/MMFinderFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleUnFocused", "()V");
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public void V(HashSet set) {
        o.g(set, "set");
        super.V(set);
        set.add(a0.a(i0.a(h8.class)));
    }

    /* renamed from: W */
    public int getF114601s() {
        return 0;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        o.g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        this.f193371h = viewOnCreateView;
        return viewOnCreateView;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        v.T(0L, new tl2.a0(this));
    }
}
