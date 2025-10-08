package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/profile/uic/FinderProfileDraftFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileDraftFragment extends FinderHomeTabFragment {

    /* renamed from: t */
    public final boolean f116511t;

    public FinderProfileDraftFragment() {
        this(false, 1, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        return ph5.o1.a(h3.class);
    }

    public FinderProfileDraftFragment(boolean z16) {
        this.f116511t = z16;
        this.f121580p = 109;
    }

    public /* synthetic */ FinderProfileDraftFragment(boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? true : z16);
    }
}
