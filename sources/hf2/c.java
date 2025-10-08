package hf2;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberAllSubTabFragment;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberAllTabFragment;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class c extends FinderTabUIC {

    /* renamed from: v */
    public String f261104v;

    /* renamed from: w */
    public int f261105w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f261104v = "";
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public IFinderTabProvider K3() {
        return new b(this);
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC, com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.dcc;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        String str;
        super.onCreate(bundle);
        Fragment fragment = getFragment();
        FinderMemberAllTabFragment finderMemberAllTabFragment = fragment instanceof FinderMemberAllTabFragment ? (FinderMemberAllTabFragment) fragment : null;
        if (finderMemberAllTabFragment == null || (str = finderMemberAllTabFragment.f114460t) == null) {
            str = "";
        }
        this.f261104v = str;
        Fragment fragment2 = getFragment();
        if (fragment2 instanceof FinderMemberAllTabFragment) {
        }
        Fragment fragment3 = getFragment();
        FinderMemberAllTabFragment finderMemberAllTabFragment2 = fragment3 instanceof FinderMemberAllTabFragment ? (FinderMemberAllTabFragment) fragment3 : null;
        this.f261105w = finderMemberAllTabFragment2 != null ? finderMemberAllTabFragment2.f114463w : 0;
        ((FinderViewPager) findViewById(R.id.q0q)).setEnableSrollHorizontally(false);
        ArrayList<FinderHomeTabFragment> arrayList = new ArrayList();
        FinderMemberAllSubTabFragment finderMemberAllSubTabFragment = new FinderMemberAllSubTabFragment();
        finderMemberAllSubTabFragment.f114461u = 9;
        finderMemberAllSubTabFragment.f121580p = 9;
        finderMemberAllSubTabFragment.f121581q = getContext().getString(R.string.lrf);
        finderMemberAllSubTabFragment.d0(this.f261104v);
        finderMemberAllSubTabFragment.f114463w = this.f261105w;
        arrayList.add(finderMemberAllSubTabFragment);
        FinderMemberAllSubTabFragment finderMemberAllSubTabFragment2 = new FinderMemberAllSubTabFragment();
        finderMemberAllSubTabFragment2.f114461u = 10;
        finderMemberAllSubTabFragment2.f121580p = 10;
        finderMemberAllSubTabFragment2.f121581q = getContext().getString(R.string.les);
        finderMemberAllSubTabFragment2.d0(this.f261104v);
        finderMemberAllSubTabFragment2.f114463w = this.f261105w;
        arrayList.add(finderMemberAllSubTabFragment2);
        TabLayout tabLayout = this.f125649g;
        if (tabLayout != null) {
            tabLayout.setTabRippleColor(null);
            ViewGroup.LayoutParams layoutParams = tabLayout.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = a3.f181964e.getDimensionPixelSize(R.dimen.dv);
            }
            ViewGroup.LayoutParams layoutParams2 = tabLayout.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.bottomMargin = a3.f181964e.getDimensionPixelSize(R.dimen.dv);
            }
        }
        for (FinderHomeTabFragment finderHomeTabFragment : arrayList) {
            Activity context = getContext();
            String str2 = finderHomeTabFragment.f121581q;
            kotlin.jvm.internal.o.d(str2);
            ff2.l lVar = new ff2.l(context, -1, str2, false, finderHomeTabFragment.f121580p, 0, R.layout.doc, true);
            lVar.f228690q = s65.x.a(lVar.f228687n, 8.0f);
            FinderTabUIC.E3(this, lVar, finderHomeTabFragment, false, 4, null);
        }
    }
}
