package jg2;

import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.c1;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.plugin.finder.nearby.live.square.NearbyLiveSquareUIC;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import ea.i;
import kotlin.jvm.internal.o;
import oh5.f0;
import pg2.y;
import wq4.i52;

/* loaded from: classes9.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ NearbyLiveSquareUIC f279820d;

    public b(NearbyLiveSquareUIC nearbyLiveSquareUIC, ViewPager viewPager) {
        this.f279820d = nearbyLiveSquareUIC;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        i iVarK;
        NearbyLiveSquareUIC nearbyLiveSquareUIC = this.f279820d;
        Fragment fragment = nearbyLiveSquareUIC.getFragment();
        o.d(fragment);
        f0 f0Var = null;
        if (fragment.getView() == null) {
            m2.j("NearbyLiveSquareUIC", "addFragments after post view is null", null);
            return;
        }
        Fragment fragment2 = nearbyLiveSquareUIC.getFragment();
        o.d(fragment2);
        if (fragment2.isDetached()) {
            m2.j("NearbyLiveSquareUIC", "addFragments after fragment detached", null);
            return;
        }
        i52 i52Var = nearbyLiveSquareUIC.f114583h;
        c cVar = nearbyLiveSquareUIC.f114590r;
        if (i52Var != null) {
            StringBuilder sb6 = new StringBuilder("addFragments go to target page:targetTabInfo=");
            i52 i52Var2 = nearbyLiveSquareUIC.f114583h;
            sb6.append(i52Var2 != null ? Integer.valueOf(i52Var2.getInteger(0)) : null);
            sb6.append('-');
            i52 i52Var3 = nearbyLiveSquareUIC.f114583h;
            sb6.append(i52Var3 != null ? i52Var3.getString(1) : null);
            m2.j("NearbyLiveSquareUIC", sb6.toString(), null);
            nearbyLiveSquareUIC.F3(i52Var.getInteger(0));
            cVar.onPageSelected(nearbyLiveSquareUIC.E3(i52Var.getInteger(0)));
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            Fragment fragment3 = nearbyLiveSquareUIC.getFragment();
            o.d(fragment3);
            c1 c1VarA = z.f207384a.b(fragment3).a(y.class);
            o.f(c1VarA, "get(...)");
            TabLayout tabLayoutE3 = ((y) c1VarA).E3();
            if (tabLayoutE3 != null && (iVarK = tabLayoutE3.k(0)) != null && !iVarK.a()) {
                iVarK.b();
            }
            cVar.onPageSelected(0);
        }
    }
}
