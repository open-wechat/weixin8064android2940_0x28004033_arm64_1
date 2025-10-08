package sj2;

import android.content.res.Resources;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderCollectionPurchaseListUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderLivePurchaseListUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderLivePurchaseMicListUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderLivePurchaseTabUI;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberCardListUI;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class l extends FinderTabUIC {

    /* renamed from: v, reason: collision with root package name */
    public boolean f356802v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f356802v = true;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public IFinderTabProvider K3() {
        return new g();
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public void Y3(int i16) {
        if (this.f356802v) {
            this.f356802v = false;
        } else {
            if (i16 < 0 || i16 >= T3().size()) {
                return;
            }
            boolean z16 = ((po2.i) T3().get(i16)) instanceof h;
        }
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC, com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b7v;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        FinderJumpInfo finderJumpInfo;
        TabLayout tabLayout;
        super.onCreate(bundle);
        ViewPager viewPager = this.f125650h;
        if (viewPager instanceof FinderViewPager) {
            ((FinderViewPager) viewPager).setEnableViewPagerScroll(true);
        }
        ViewPager viewPager2 = this.f125650h;
        if (viewPager2 instanceof FinderViewPager) {
            ((FinderViewPager) viewPager2).setEnableViewPagerScroll(true);
        }
        this.f125649g = (TabLayout) findViewById(R.id.nup);
        this.f125650h = (ViewPager) findViewById(R.id.p16);
        findViewById(R.id.cod).setOnClickListener(new k(this));
        if (getIntent().getIntExtra("key_purchase_member_count", 0) > 0) {
            String string = getContext().getString(R.string.elg);
            o.f(string, "getString(...)");
            FinderTabUIC.E3(this, new h(string), new FinderMemberCardListUI(), false, 4, null);
        }
        if (getIntent().getIntExtra("key_purchase_paid_collection_count", 0) > 0) {
            String string2 = getContext().getString(R.string.eyc);
            o.f(string2, "getString(...)");
            FinderTabUIC.E3(this, new h(string2), new FinderCollectionPurchaseListUI(), false, 4, null);
        }
        boolean z16 = getIntent().getIntExtra("key_purchase_live_count", 0) > 0;
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("KEY_PURCHASE_PAY_MIC_COURSE_JUMP_INTENT");
        if (byteArrayExtra != null) {
            finderJumpInfo = new FinderJumpInfo();
            try {
                finderJumpInfo.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        } else {
            finderJumpInfo = null;
        }
        FinderJumpInfo finderJumpInfo2 = finderJumpInfo;
        boolean z17 = getIntent().getIntExtra("key_purchase_pay_mic_course_count", 0) > 0 && finderJumpInfo2 != null;
        if (z16 && z17) {
            String string3 = getContext().getString(R.string.mre);
            o.f(string3, "getString(...)");
            FinderTabUIC.E3(this, new h(string3), new FinderLivePurchaseTabUI(), false, 4, null);
        } else {
            if (z16) {
                String string4 = getContext().getString(R.string.mre);
                o.f(string4, "getString(...)");
                FinderTabUIC.E3(this, new h(string4), new FinderLivePurchaseListUI(), false, 4, null);
            }
            if (z17) {
                String string5 = getContext().getString(R.string.mre);
                o.f(string5, "getString(...)");
                FinderTabUIC.E3(this, new h(string5), new FinderLivePurchaseMicListUI(finderJumpInfo2), false, 4, null);
            }
        }
        if (T3().size() > 1 || (tabLayout = this.f125649g) == null) {
            return;
        }
        tabLayout.setSelectedTabIndicatorColor(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Fragment fragment) {
        super(fragment);
        o.g(fragment, "fragment");
        this.f356802v = true;
    }
}
