package com.tencent.mm.plugin.finder.ui.fav;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/fav/FinderGlobalMixFavFeedFragment;", "Lcom/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavFeedFragment;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderGlobalMixFavFeedFragment extends FinderGlobalFavFeedFragment {

    /* renamed from: x */
    public final int f121462x;

    /* renamed from: y */
    public final String f121463y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderGlobalMixFavFeedFragment(String source, int i16) {
        super(source);
        kotlin.jvm.internal.o.g(source, "source");
        this.f121462x = i16;
        this.f121463y = "Finder.GlobalMixFavFeedFragment";
    }

    @Override // com.tencent.mm.plugin.finder.ui.fav.FinderGlobalFavFeedFragment
    public a h0() {
        return new d0(this.f121462x);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fav.FinderGlobalFavFeedFragment
    public u j0(View view, a presenter) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        if (this.f121462x != 2) {
            return super.j0(view, presenter);
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        kotlin.jvm.internal.o.f(fragmentActivityRequireActivity, "requireActivity(...)");
        return new e0(fragmentActivityRequireActivity, this, presenter, view);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        m2.j(this.f121463y, "onCreate", null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fav.FinderGlobalFavFeedFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m2.j(this.f121463y, "onDestroy", null);
    }
}
