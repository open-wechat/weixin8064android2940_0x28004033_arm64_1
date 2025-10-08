package ag2;

import android.view.View;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.live.square.NearbyLiveSquareUIC;
import com.tencent.mm.plugin.finder.nearby.live.square.page.NearbyLiveSquareTabFragment;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import d05.z;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import rg0.j1;

/* loaded from: classes9.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f3161d;

    public l(m mVar) {
        this.f3161d = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int dimension;
        View view;
        m mVar = this.f3161d;
        mVar.getClass();
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_FIRST_SHOW_NEARBY_LIVE_SQUARE_SCROLL_GUIDE_CNT_INT_SYNC;
        int iR = r2VarD.r(y2Var, 0);
        boolean zO = j1.u().d().o(y2.USERINFO_NEVER_SCROLL_IN_LIVE_SQUARE_CNT_BOOLEAN_SYNC, true);
        m2.j("FinderLivePageScrollGuideHelper", "onAnimationStart scrollGuideCnt:" + iR + " isNeverScroll:" + zO, null);
        if (!zO) {
            m2.j("FinderLivePageScrollGuideHelper", "onAnimationStart return for isNeverScroll:" + zO, null);
            return;
        }
        if (iR > mVar.f3162a) {
            m2.j("FinderLivePageScrollGuideHelper", "onAnimationStart return for scrollGuideCnt:" + iR, null);
            return;
        }
        View view2 = mVar.f3164c;
        o.d(view2);
        View view3 = new View(view2.getContext());
        m2.j("FinderLivePageScrollGuideHelper", "attachFloatView floatView:" + view3, null);
        view3.setTag("FinderLivePageScrollGuideHelper");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        view3.setOnTouchListener(new j(mVar));
        View view4 = mVar.f3164c;
        o.e(view4, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout");
        ((CoordinatorLayout) view4).addView(view3, layoutParams);
        NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment = mVar.f3167f;
        View viewFindViewById = (nearbyLiveSquareTabFragment == null || (view = nearbyLiveSquareTabFragment.getView()) == null) ? null : view.findViewById(R.id.mcb);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            View view5 = viewFindViewById;
            ie0.a.d(view5, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/guide/FinderLivePageScrollGuideHelper", "showNextPageFragmentGuide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/nearby/guide/FinderLivePageScrollGuideHelper", "showNextPageFragmentGuide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment2 = mVar.f3167f;
        if (nearbyLiveSquareTabFragment2 == null) {
            dimension = 0;
        } else {
            Fragment parentFragment = nearbyLiveSquareTabFragment2.getParentFragment();
            o.d(parentFragment);
            z zVar = z.f207384a;
            int size = ((NearbyLiveSquareUIC) zVar.b(parentFragment).a(NearbyLiveSquareUIC.class)).f114587o.size();
            NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment3 = mVar.f3167f;
            o.d(nearbyLiveSquareTabFragment3);
            Fragment parentFragment2 = nearbyLiveSquareTabFragment3.getParentFragment();
            o.d(parentFragment2);
            int iD3 = ((NearbyLiveSquareUIC) zVar.b(parentFragment2).a(NearbyLiveSquareUIC.class)).D3();
            if (size == iD3 + 1) {
                m2.s("FinderLivePageScrollGuideHelper", "getSmoothScrollDistance return 0 for size:" + size + " index:" + iD3, null);
                dimension = 0;
            } else {
                View view6 = mVar.f3165d;
                int width = (view6 != null ? view6.getWidth() : 0) * iD3;
                View view7 = mVar.f3165d;
                o.d(view7);
                dimension = width + ((int) view7.getContext().getResources().getDimension(R.dimen.f36543dn));
                m2.j("FinderLivePageScrollGuideHelper", "getSmoothScrollDistance distance:" + dimension, null);
            }
        }
        mVar.f(dimension, 0, 0);
        j1.u().d().x(y2Var, Integer.valueOf(iR + 1));
        mVar.f3168g = true;
    }
}
