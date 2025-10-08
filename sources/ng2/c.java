package ng2;

import ag2.l;
import ag2.m;
import android.view.View;
import androidx.fragment.app.Fragment;
import bg2.v0;
import com.tencent.mm.plugin.finder.nearby.live.square.NearbyLiveSquareUIC;
import com.tencent.mm.plugin.finder.nearby.live.square.page.NearbyLiveSquareTabFragment;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import d05.z;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import rg0.j1;
import s65.q3;
import wq4.al2;
import wq4.i52;

/* loaded from: classes9.dex */
public final class c extends v0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(MMActivity activity, Fragment fragment, al2 contextObj, i52 i52Var, String by_pass, String str) {
        super(activity, contextObj, by_pass, str);
        o.g(activity, "activity");
        o.g(fragment, "fragment");
        o.g(contextObj, "contextObj");
        o.g(by_pass, "by_pass");
        this.f15647m = fragment;
        this.f15648n = i52Var;
    }

    @Override // bg2.c
    public int getCommentScene() {
        return this.f15642e.getInteger(5);
    }

    @Override // bg2.v0, gj2.a
    public void onDetach() {
        Fragment fragment = this.f15647m;
        o.d(fragment);
        Fragment parentFragment = fragment.getParentFragment();
        o.d(parentFragment);
        ((a) z.f207384a.b(parentFragment).a(a.class)).f311136d.e();
        super.onDetach();
    }

    @Override // bg2.v0, bg2.c
    public void onRefreshEnd(q3 reason) throws JSONException {
        Fragment fragment;
        Fragment parentFragment;
        o.g(reason, "reason");
        super.onRefreshEnd(reason);
        int commentScene = getCommentScene();
        if (commentScene == 9500001 || commentScene == 9500002 || commentScene == 9500004 || commentScene == 9500003) {
            return;
        }
        if ((getCommentScene() == 112) || (fragment = this.f15647m) == null || (parentFragment = fragment.getParentFragment()) == null) {
            return;
        }
        NearbyLiveSquareUIC nearbyLiveSquareUIC = (NearbyLiveSquareUIC) z.f207384a.b(parentFragment).a(NearbyLiveSquareUIC.class);
        Fragment fragment2 = this.f15647m;
        o.e(fragment2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.nearby.live.square.page.NearbyLiveSquareTabFragment");
        NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment = (NearbyLiveSquareTabFragment) fragment2;
        nearbyLiveSquareUIC.getClass();
        LinkedList linkedList = nearbyLiveSquareUIC.f114587o;
        Iterator it = linkedList.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else {
                if (nearbyLiveSquareTabFragment.f114605s.getInteger(0) == ((NearbyLiveSquareTabFragment) it.next()).f114605s.getInteger(0)) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        int i17 = i16 + 1;
        NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment2 = (i17 < 0 || i17 >= linkedList.size() || linkedList.size() == 0) ? null : (NearbyLiveSquareTabFragment) linkedList.get(i17);
        m mVar = ((a) z.f207384a.b(parentFragment).a(a.class)).f311136d;
        StringBuilder sb6 = new StringBuilder("start delayMs:");
        int i18 = mVar.f3163b;
        sb6.append(i18);
        sb6.append(" maxCnt:");
        int i19 = mVar.f3162a;
        sb6.append(i19);
        m2.j("FinderLivePageScrollGuideHelper", sb6.toString(), null);
        View view = mVar.f3165d;
        int[] iArr = mVar.f3166e;
        if (view != null) {
            view.getLocationOnScreen(iArr);
        }
        mVar.f3167f = nearbyLiveSquareTabFragment2;
        int iR = j1.u().d().r(y2.USERINFO_FIRST_SHOW_NEARBY_LIVE_SQUARE_SCROLL_GUIDE_CNT_INT_SYNC, 0);
        boolean zO = j1.u().d().o(y2.USERINFO_NEVER_SCROLL_IN_LIVE_SQUARE_CNT_BOOLEAN_SYNC, true);
        m2.j("FinderLivePageScrollGuideHelper", "start scrollGuideCnt:" + iR + " isNeverScroll:" + zO + " pos[" + iArr[0] + ", " + iArr[1] + ']', null);
        if (nearbyLiveSquareTabFragment2 == null) {
            m2.j("FinderLivePageScrollGuideHelper", "start return for nextPageFragment:" + nearbyLiveSquareTabFragment2, null);
            return;
        }
        if (!zO) {
            m2.j("FinderLivePageScrollGuideHelper", "start return for isNeverScroll:" + zO, null);
        } else {
            if (iR > i19) {
                m2.j("FinderLivePageScrollGuideHelper", "start return for scrollGuideCnt:" + iR, null);
                return;
            }
            long j16 = i18;
            Runnable runnable = mVar.f3171j;
            com.tencent.mm.sdk.platformtools.q3 q3Var = mVar.f3170i;
            if (runnable != null) {
                q3Var.removeCallbacks(runnable);
                mVar.f3171j = null;
            }
            l lVar = new l(mVar);
            mVar.f3171j = lVar;
            q3Var.postDelayed(lVar, j16);
        }
    }

    @Override // bg2.v0
    public int s() {
        i52 i52Var = this.f15648n;
        return (i52Var != null ? i52Var.getInteger(0) : 0) + 15;
    }

    @Override // bg2.v0
    public int v() {
        i52 i52Var = this.f15648n;
        return (i52Var != null ? i52Var.getInteger(0) : 0) + 1001;
    }
}
