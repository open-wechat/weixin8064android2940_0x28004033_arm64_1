package hf2;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderMemberQAFeedLoader;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberQASubTabFragment;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberQATabFragment;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class b1 extends FinderTabUIC {

    /* renamed from: v */
    public String f261101v;

    /* renamed from: w */
    public int f261102w;

    /* renamed from: x */
    public int f261103x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f261101v = "";
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public IFinderTabProvider K3() {
        return new a1(this);
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC, com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.dcc;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        on2.b bVar;
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1000 && i17 == -1 && (bVar = this.f125652m) != null) {
            Fragment item = bVar.getItem(0);
            if (intent != null) {
                long longExtra = intent.getLongExtra("key_member_saerch_feed_id", 0L);
                FinderTabUIC.h4(this, 0, false, 2, null);
                com.tencent.mm.plugin.finder.member.question.t tVar = (com.tencent.mm.plugin.finder.member.question.t) d05.z.f207384a.b(item).a(com.tencent.mm.plugin.finder.member.question.t.class);
                com.tencent.mm.plugin.finder.member.question.w wVar = tVar.f114433f;
                if (wVar == null) {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
                wVar.e();
                com.tencent.mm.plugin.finder.member.question.s sVar = tVar.f114432e;
                if (sVar == null) {
                    kotlin.jvm.internal.o.o("presenter");
                    throw null;
                }
                FinderMemberQAFeedLoader finderMemberQAFeedLoader = sVar.f114422f;
                finderMemberQAFeedLoader.f101655g = longExtra;
                finderMemberQAFeedLoader.removeAll(0);
                finderMemberQAFeedLoader.requestRefresh();
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        String str;
        super.onCreate(bundle);
        Fragment fragment = getFragment();
        FinderMemberQATabFragment finderMemberQATabFragment = fragment instanceof FinderMemberQATabFragment ? (FinderMemberQATabFragment) fragment : null;
        if (finderMemberQATabFragment == null || (str = finderMemberQATabFragment.f114460t) == null) {
            str = "";
        }
        this.f261101v = str;
        Fragment fragment2 = getFragment();
        FinderMemberQATabFragment finderMemberQATabFragment2 = fragment2 instanceof FinderMemberQATabFragment ? (FinderMemberQATabFragment) fragment2 : null;
        if (finderMemberQATabFragment2 != null) {
            String str2 = finderMemberQATabFragment2.f114462v;
        }
        Fragment fragment3 = getFragment();
        if (fragment3 instanceof FinderMemberQATabFragment) {
        }
        Fragment fragment4 = getFragment();
        FinderMemberQATabFragment finderMemberQATabFragment3 = fragment4 instanceof FinderMemberQATabFragment ? (FinderMemberQATabFragment) fragment4 : null;
        this.f261102w = finderMemberQATabFragment3 != null ? finderMemberQATabFragment3.f114463w : 0;
        Fragment fragment5 = getFragment();
        FinderMemberQATabFragment finderMemberQATabFragment4 = fragment5 instanceof FinderMemberQATabFragment ? (FinderMemberQATabFragment) fragment5 : null;
        this.f261103x = finderMemberQATabFragment4 != null ? finderMemberQATabFragment4.f121580p : 0;
        ((FinderViewPager) findViewById(R.id.q0q)).setEnableSrollHorizontally(false);
        ArrayList<FinderHomeTabFragment> arrayList = new ArrayList();
        if (this.f261103x == 2) {
            FinderMemberQASubTabFragment finderMemberQASubTabFragment = new FinderMemberQASubTabFragment();
            finderMemberQASubTabFragment.f114461u = 3;
            finderMemberQASubTabFragment.f121580p = 3;
            finderMemberQASubTabFragment.f121581q = getContext().getString(R.string.lrf);
            finderMemberQASubTabFragment.d0(this.f261101v);
            finderMemberQASubTabFragment.f114463w = this.f261102w;
            finderMemberQASubTabFragment.f114479z = 5;
            arrayList.add(finderMemberQASubTabFragment);
            FinderMemberQASubTabFragment finderMemberQASubTabFragment2 = new FinderMemberQASubTabFragment();
            finderMemberQASubTabFragment2.f114461u = 4;
            finderMemberQASubTabFragment2.f121580p = 4;
            finderMemberQASubTabFragment2.f121581q = getContext().getString(R.string.les);
            finderMemberQASubTabFragment2.d0(this.f261101v);
            finderMemberQASubTabFragment2.f114463w = this.f261102w;
            finderMemberQASubTabFragment2.f114479z = 6;
            arrayList.add(finderMemberQASubTabFragment2);
            if (!kotlin.jvm.internal.o.b(this.f261101v, np2.c.e(getContext()))) {
                FinderMemberQASubTabFragment finderMemberQASubTabFragment3 = new FinderMemberQASubTabFragment();
                finderMemberQASubTabFragment3.f114461u = 5;
                finderMemberQASubTabFragment3.f121580p = 5;
                finderMemberQASubTabFragment3.f121581q = getContext().getString(R.string.leu);
                finderMemberQASubTabFragment3.d0(this.f261101v);
                finderMemberQASubTabFragment3.f114463w = this.f261102w;
                finderMemberQASubTabFragment3.f114479z = 7;
                arrayList.add(finderMemberQASubTabFragment3);
            }
        }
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
            String str3 = finderHomeTabFragment.f121581q;
            kotlin.jvm.internal.o.d(str3);
            ff2.l lVar = new ff2.l(context, -1, str3, false, finderHomeTabFragment.f121580p, 0, R.layout.doc, true);
            lVar.f228690q = s65.x.a(lVar.f228687n, 8.0f);
            FinderTabUIC.E3(this, lVar, finderHomeTabFragment, false, 4, null);
        }
    }
}
