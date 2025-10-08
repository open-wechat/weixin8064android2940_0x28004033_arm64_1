package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderEmojiListUIC;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/profile/uic/FinderProfileEmojiFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "Lcom/tencent/mm/plugin/finder/profile/uic/sf;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileEmojiFragment extends FinderHomeTabFragment implements sf {
    public FinderProfileEmojiFragment() {
        this.f121580p = 112;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        return ph5.o1.a(FinderEmojiListUIC.class);
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.sf
    public void h(boolean z16) {
        FinderEmojiListUIC finderEmojiListUIC = (FinderEmojiListUIC) d05.z.f207384a.b(this).e(FinderEmojiListUIC.class);
        if (finderEmojiListUIC != null) {
            if (z16) {
                finderEmojiListUIC.F3().f429243b.setBackgroundResource(R.color.a9e);
            } else {
                finderEmojiListUIC.F3().f429243b.setBackgroundResource(R.color.f);
            }
        }
    }
}
