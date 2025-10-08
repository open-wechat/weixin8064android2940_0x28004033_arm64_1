package com.tencent.mm.plugin.finder.profile;

import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.profile.uic.hi;
import com.tencent.mm.plugin.finder.profile.uic.sf;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/profile/FinderProfileTemplateFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "Lcom/tencent/mm/plugin/finder/profile/uic/sf;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileTemplateFragment extends FinderHomeTabFragment implements sf {
    public FinderProfileTemplateFragment() {
        this.f121580p = 203;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return ph5.z.y0(new Class[]{hi.class, jz.class});
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    /* renamed from: W */
    public int getF114601s() {
        FragmentActivity activity = getActivity();
        MMFinderUI mMFinderUI = activity instanceof MMFinderUI ? (MMFinderUI) activity : null;
        if (mMFinderUI != null) {
            return mMFinderUI.getA();
        }
        return 0;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment
    public int c0() {
        return 3;
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.sf
    public void h(boolean z16) {
        hi hiVar = (hi) d05.z.f207384a.b(this).e(hi.class);
        if (hiVar != null) {
            if (z16) {
                hiVar.D3().f429161b.setBackgroundResource(R.color.a9e);
            } else {
                hiVar.D3().f429161b.setBackgroundResource(R.color.f35335f);
            }
        }
    }
}
