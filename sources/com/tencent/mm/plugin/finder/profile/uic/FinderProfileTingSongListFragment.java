package com.tencent.mm.plugin.finder.profile.uic;

import android.os.Bundle;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/finder/profile/uic/FinderProfileTingSongListFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "Lcom/tencent/mm/plugin/finder/profile/uic/sf;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileTingSongListFragment extends FinderHomeTabFragment implements sf {

    /* renamed from: t */
    public final IResponse f116565t;

    public FinderProfileTingSongListFragment(g32.o6 o6Var, IResponse initIResponse) {
        kotlin.jvm.internal.o.g(initIResponse, "initIResponse");
        this.f116565t = initIResponse;
        this.f121580p = 304;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        return ph5.o1.a(yj.class);
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.sf
    public void h(boolean z16) {
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        if (x74.l.f421331a.i(getContext())) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Kd(this, 46004);
            return;
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderProfileTingSongListFragment);
    }
}
