package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/profile/uic/FinderProfileQQMusicFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "Lcom/tencent/mm/plugin/finder/profile/uic/sf;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileQQMusicFragment extends FinderHomeTabFragment implements sf {
    public FinderProfileQQMusicFragment() {
        this.f121580p = 111;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return ph5.o1.a(de.class);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    /* renamed from: W */
    public int getF114601s() {
        return 121;
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.sf
    public void h(boolean z16) {
        de deVar = (de) d05.z.f207384a.b(this).e(de.class);
        if (deVar != null) {
            if (z16) {
                deVar.D3().f429150b.setBackgroundResource(R.color.a9e);
            } else {
                deVar.D3().f429150b.setBackgroundResource(R.color.f35335f);
            }
        }
    }
}
