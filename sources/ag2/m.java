package ag2;

import android.os.Looper;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.live.square.NearbyLiveSquareUIC;
import com.tencent.mm.plugin.finder.nearby.live.square.page.NearbyLiveSquareTabFragment;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import d05.z;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import oh5.n;
import wq4.i52;
import x52.c2;

/* loaded from: classes9.dex */
public final class m {

    /* renamed from: c, reason: collision with root package name */
    public View f3164c;

    /* renamed from: d, reason: collision with root package name */
    public View f3165d;

    /* renamed from: f, reason: collision with root package name */
    public NearbyLiveSquareTabFragment f3167f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f3168g;

    /* renamed from: j, reason: collision with root package name */
    public Runnable f3171j;

    /* renamed from: a, reason: collision with root package name */
    public final int f3162a = ((Number) ((o32.g) ((n) c2.f420126w).getValue()).p()).intValue();

    /* renamed from: b, reason: collision with root package name */
    public final int f3163b = ((Number) ((o32.g) ((n) c2.f420127x).getValue()).p()).intValue();

    /* renamed from: e, reason: collision with root package name */
    public final int[] f3166e = new int[2];

    /* renamed from: h, reason: collision with root package name */
    public final GestureDetector f3169h = new GestureDetector(new k(this));

    /* renamed from: i, reason: collision with root package name */
    public final q3 f3170i = new q3(Looper.getMainLooper());

    public static final boolean a(m mVar, MotionEvent motionEvent) {
        mVar.getClass();
        float rawX = motionEvent != null ? motionEvent.getRawX() : 0.0f;
        if (motionEvent != null) {
            motionEvent.getRawY();
        }
        View view = mVar.f3165d;
        int width = view != null ? view.getWidth() : 0;
        View view2 = mVar.f3165d;
        o.d(view2);
        return rawX < ((float) width) - view2.getContext().getResources().getDimension(R.dimen.f36543dn) && rawX > 0.0f;
    }

    public static final boolean b(m mVar, MotionEvent motionEvent) {
        mVar.getClass();
        float rawX = motionEvent != null ? motionEvent.getRawX() : 0.0f;
        if (motionEvent != null) {
            motionEvent.getRawY();
        }
        View view = mVar.f3165d;
        int width = view != null ? view.getWidth() : 0;
        View view2 = mVar.f3165d;
        o.d(view2);
        float f16 = width;
        return rawX > f16 - view2.getContext().getResources().getDimension(R.dimen.f36543dn) && rawX < f16;
    }

    public static final boolean c(m mVar, MotionEvent motionEvent) {
        mVar.getClass();
        if (motionEvent != null) {
            motionEvent.getRawX();
        }
        return (motionEvent != null ? motionEvent.getRawY() : 0.0f) < ((float) mVar.f3166e[1]);
    }

    public static final void d(m mVar) {
        i52 i52Var;
        NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment = mVar.f3167f;
        if (nearbyLiveSquareTabFragment == null) {
            return;
        }
        Fragment parentFragment = nearbyLiveSquareTabFragment.getParentFragment();
        o.d(parentFragment);
        NearbyLiveSquareUIC nearbyLiveSquareUIC = (NearbyLiveSquareUIC) z.f207384a.b(parentFragment).a(NearbyLiveSquareUIC.class);
        NearbyLiveSquareTabFragment nearbyLiveSquareTabFragmentC3 = nearbyLiveSquareUIC.C3();
        Iterator it = nearbyLiveSquareUIC.f114587o.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else {
                if ((nearbyLiveSquareTabFragmentC3 == null || (i52Var = nearbyLiveSquareTabFragmentC3.f114605s) == null || i52Var.getInteger(0) != ((NearbyLiveSquareTabFragment) it.next()).f114605s.getInteger(0)) ? false : true) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        NearbyLiveSquareUIC.G3(nearbyLiveSquareUIC, i16 + 1, false, null, 6, null);
    }

    public final void e() {
        int width;
        View view;
        m2.j("FinderLivePageScrollGuideHelper", "cancel", null);
        Runnable runnable = this.f3171j;
        if (runnable != null) {
            this.f3170i.removeCallbacks(runnable);
            this.f3171j = null;
        }
        if (!this.f3168g) {
            m2.j("FinderLivePageScrollGuideHelper", "cancel for isStartAnim:" + this.f3168g, null);
            return;
        }
        NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment = this.f3167f;
        if (nearbyLiveSquareTabFragment == null) {
            width = 0;
        } else {
            Fragment parentFragment = nearbyLiveSquareTabFragment.getParentFragment();
            o.d(parentFragment);
            z zVar = z.f207384a;
            int size = ((NearbyLiveSquareUIC) zVar.b(parentFragment).a(NearbyLiveSquareUIC.class)).f114587o.size();
            NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment2 = this.f3167f;
            o.d(nearbyLiveSquareTabFragment2);
            Fragment parentFragment2 = nearbyLiveSquareTabFragment2.getParentFragment();
            o.d(parentFragment2);
            int iD3 = ((NearbyLiveSquareUIC) zVar.b(parentFragment2).a(NearbyLiveSquareUIC.class)).D3();
            if (size == iD3 + 1) {
                m2.s("FinderLivePageScrollGuideHelper", "getSmoothScrollDistance return 0 for size:" + size + " index:" + iD3, null);
                width = 0;
            } else {
                View view2 = this.f3165d;
                width = (view2 != null ? view2.getWidth() : 0) * iD3;
                m2.j("FinderLivePageScrollGuideHelper", "getSmoothScrollDistance distance:" + width, null);
            }
        }
        f(width, 0, 0);
        NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment3 = this.f3167f;
        View viewFindViewById = (nearbyLiveSquareTabFragment3 == null || (view = nearbyLiveSquareTabFragment3.getView()) == null) ? null : view.findViewById(R.id.mcb);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/guide/FinderLivePageScrollGuideHelper", "dismissNextPageFragmentGuide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/nearby/guide/FinderLivePageScrollGuideHelper", "dismissNextPageFragmentGuide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view3 = this.f3164c;
        View viewFindViewWithTag = view3 != null ? view3.findViewWithTag("FinderLivePageScrollGuideHelper") : null;
        if (viewFindViewWithTag != null) {
            viewFindViewWithTag.setOnTouchListener(null);
        }
        m2.j("FinderLivePageScrollGuideHelper", "detachFloatView view:" + viewFindViewWithTag, null);
        View view4 = this.f3164c;
        o.e(view4, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout");
        ((CoordinatorLayout) view4).removeView(viewFindViewWithTag);
        this.f3168g = false;
    }

    public final void f(int i16, int i17, int i18) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Class cls = Integer.TYPE;
            Method declaredMethod = ViewPager.class.getDeclaredMethod("smoothScrollTo", cls, cls, cls);
            declaredMethod.setAccessible(true);
            View view = this.f3165d;
            o.e(view, "null cannot be cast to non-null type androidx.viewpager.widget.ViewPager");
            declaredMethod.invoke((ViewPager) view, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        } catch (Exception e16) {
            m2.s("FinderLivePageScrollGuideHelper", "smoothScrollTo " + e16.getMessage(), null);
        }
    }
}
