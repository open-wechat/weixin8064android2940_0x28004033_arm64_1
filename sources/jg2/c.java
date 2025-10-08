package jg2;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.c1;
import bv4.n0;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;
import com.tencent.mm.plugin.finder.nearby.live.square.NearbyLiveSquareUIC;
import com.tencent.mm.plugin.finder.view.FinderFragmentChangeObserver;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import d05.z;
import ea.i;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import pg2.y;
import rg0.j1;
import yc2.h0;
import yc2.u1;
import yc2.w;

/* loaded from: classes9.dex */
public final class c extends yf2.b {

    /* renamed from: h */
    public final /* synthetic */ NearbyLiveSquareUIC f279821h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(NearbyLiveSquareUIC nearbyLiveSquareUIC, AppCompatActivity appCompatActivity, LinkedList linkedList) {
        super((MMActivity) appCompatActivity, linkedList);
        this.f279821h = nearbyLiveSquareUIC;
        o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
    }

    @Override // yf2.a
    public void a(boolean z16, int i16, AbsNearByFragment fragment) {
        o.g(fragment, "fragment");
    }

    @Override // yf2.a
    public void i(int i16, int i17, int i18, int i19) {
        i iVarK;
        m2.j(FinderFragmentChangeObserver.TAG, "onFragmentChange from:" + i16 + " to:" + i17, null);
        NearbyLiveSquareUIC nearbyLiveSquareUIC = this.f279821h;
        if (i16 != -1 && i16 != i17) {
            m2.j(FinderFragmentChangeObserver.TAG, "onFragmentChange hit onPageScrolled scroll change.", null);
            Fragment fragment = nearbyLiveSquareUIC.getFragment();
            o.d(fragment);
            ((ng2.a) z.f207384a.b(fragment).a(ng2.a.class)).f311136d.e();
            j1.u().d().x(y2.USERINFO_NEVER_SCROLL_IN_LIVE_SQUARE_CNT_BOOLEAN_SYNC, Boolean.FALSE);
            hg2.a.f261462h = 3;
        }
        ((h0) n0.c(h0.class)).Jb(null, u1.f434586f, "94", w.f434643e, i18, i19);
        nearbyLiveSquareUIC.f114586n = i17;
        Fragment fragment2 = nearbyLiveSquareUIC.getFragment();
        o.d(fragment2);
        c1 c1VarA = z.f207384a.b(fragment2).a(y.class);
        o.f(c1VarA, "get(...)");
        TabLayout tabLayoutE3 = ((y) c1VarA).E3();
        if (tabLayoutE3 == null || (iVarK = tabLayoutE3.k(i17)) == null || iVarK.a()) {
            return;
        }
        iVarK.b();
    }

    @Override // yf2.b, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }
}
