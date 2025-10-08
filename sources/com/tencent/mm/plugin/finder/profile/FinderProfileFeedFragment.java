package com.tencent.mm.plugin.finder.profile;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.plugin.finder.profile.uic.FinderProfileFeedUIC;
import com.tencent.mm.plugin.finder.profile.uic.g4;
import com.tencent.mm.plugin.finder.profile.uic.sf;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.gu;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/profile/FinderProfileFeedFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "Lcom/tencent/mm/plugin/finder/profile/uic/sf;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileFeedFragment extends FinderHomeTabFragment implements sf {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f116363t = 0;

    public FinderProfileFeedFragment() {
        this.f121580p = 104;
        oh5.h.a(new e(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return ph5.z.y0(new Class[]{FinderProfileFeedUIC.class, g4.class});
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void V(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.V(set);
        set.remove(gu.class);
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.sf
    public void h(boolean z16) {
        if (z16) {
            FinderProfileFeedUIC finderProfileFeedUIC = (FinderProfileFeedUIC) d05.z.f207384a.b(this).e(FinderProfileFeedUIC.class);
            if (finderProfileFeedUIC != null) {
                finderProfileFeedUIC.setCoveredStyle();
                return;
            }
            return;
        }
        FinderProfileFeedUIC finderProfileFeedUIC2 = (FinderProfileFeedUIC) d05.z.f207384a.b(this).e(FinderProfileFeedUIC.class);
        if (finderProfileFeedUIC2 != null) {
            finderProfileFeedUIC2.setNormalStyle();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Ld(this, qq1.c.FinderProfileUI);
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).sd(this, qq1.a.Finder);
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Rd(this, "FinderProfileFeedFragment");
    }
}
