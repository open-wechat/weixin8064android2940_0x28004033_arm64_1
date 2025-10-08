package rg2;

import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.FinderLiveSquareNewEntranceUI;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.LiveEntranceFragment;
import com.tencent.mm.plugin.finder.nest.FinderChildRecyclerView;
import com.tencent.mm.plugin.finder.nest.FinderParentRecyclerView;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class p extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: d */
    public final /* synthetic */ v f345773d;

    public p(v vVar) {
        this.f345773d = vVar;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentUICMoreIcon$initTitleView$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnContextClick = super.onContextClick(motionEvent);
        ie0.a.i(zOnContextClick, this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentUICMoreIcon$initTitleView$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
        return zOnContextClick;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent e16) {
        int iW;
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentUICMoreIcon$initTitleView$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        com.tencent.mm.sdk.platformtools.m2.j("LiveEntranceFragmentUICMoreIcon", "onDoubleTap", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        v vVar = this.f345773d;
        if (jCurrentTimeMillis - vVar.f345837h > 1000) {
            vVar.f345837h = System.currentTimeMillis();
            AppCompatActivity activity = vVar.getActivity();
            FinderLiveSquareNewEntranceUI finderLiveSquareNewEntranceUI = activity instanceof FinderLiveSquareNewEntranceUI ? (FinderLiveSquareNewEntranceUI) activity : null;
            if (finderLiveSquareNewEntranceUI != null) {
                LiveEntranceFragment fragment = finderLiveSquareNewEntranceUI.f114631t;
                kotlin.jvm.internal.o.g(fragment, "fragment");
                androidx.lifecycle.c1 c1VarA = d05.z.f207384a.b(fragment).a(l.class);
                kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                z1 z1Var = ((l) c1VarA).f345735d;
                if (z1Var == null) {
                    kotlin.jvm.internal.o.o("liveFriendsCallback");
                    throw null;
                }
                FinderParentRecyclerView finderParentRecyclerView = z1Var.f345881j;
                if (finderParentRecyclerView == null) {
                    kotlin.jvm.internal.o.o("recyclerView");
                    throw null;
                }
                RecyclerView.LayoutManager layoutManager = finderParentRecyclerView.getLayoutManager();
                if (layoutManager instanceof StaggeredGridLayoutManager) {
                    int[] iArr = new int[2];
                    ((StaggeredGridLayoutManager) layoutManager).u(iArr);
                    iW = iArr[0];
                } else {
                    iW = layoutManager instanceof LinearLayoutManager ? ((LinearLayoutManager) layoutManager).w() : 0;
                }
                FinderParentRecyclerView finderParentRecyclerView2 = z1Var.f345881j;
                if (finderParentRecyclerView2 == null) {
                    kotlin.jvm.internal.o.o("recyclerView");
                    throw null;
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "[onActionbarClick] position=" + iW + " childRecyclerView: " + finderParentRecyclerView2.f1(), null);
                FinderParentRecyclerView finderParentRecyclerView3 = z1Var.f345881j;
                if (finderParentRecyclerView3 == null) {
                    kotlin.jvm.internal.o.o("recyclerView");
                    throw null;
                }
                finderParentRecyclerView3.setCanScrollVertically(true);
                FinderParentRecyclerView finderParentRecyclerView4 = z1Var.f345881j;
                if (finderParentRecyclerView4 == null) {
                    kotlin.jvm.internal.o.o("recyclerView");
                    throw null;
                }
                boolean z16 = iW <= 12;
                com.tencent.mm.sdk.platformtools.m2.j("FinderParentRecyclerView", "scrollToTop isNeedSmooth: " + z16, null);
                FinderChildRecyclerView finderChildRecyclerViewF1 = finderParentRecyclerView4.f1();
                if (finderChildRecyclerViewF1 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(finderChildRecyclerViewF1, arrayList2.toArray(), "com/tencent/mm/plugin/finder/nest/FinderParentRecyclerView", "scrollToTop", "(Z)V", "Undefined", "scrollToPosition", "(I)V");
                    finderChildRecyclerViewF1.Z0(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(finderChildRecyclerViewF1, "com/tencent/mm/plugin/finder/nest/FinderParentRecyclerView", "scrollToTop", "(Z)V", "Undefined", "scrollToPosition", "(I)V");
                }
                if (z16) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList3.add(0);
                    Collections.reverse(arrayList3);
                    ie0.a.d(finderParentRecyclerView4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/nest/FinderParentRecyclerView", "scrollToTop", "(Z)V", "Undefined", "smoothScrollToPosition", "(I)V");
                    finderParentRecyclerView4.b1(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(finderParentRecyclerView4, "com/tencent/mm/plugin/finder/nest/FinderParentRecyclerView", "scrollToTop", "(Z)V", "Undefined", "smoothScrollToPosition", "(I)V");
                }
                if (iW <= 12) {
                    WxRefreshLayout wxRefreshLayout = z1Var.f345892p;
                    if (wxRefreshLayout == null) {
                        kotlin.jvm.internal.o.o("refreshLayout");
                        throw null;
                    }
                    wxRefreshLayout.postDelayed(new z(z1Var), 20L);
                } else {
                    WxRefreshLayout wxRefreshLayout2 = z1Var.f345892p;
                    if (wxRefreshLayout2 == null) {
                        kotlin.jvm.internal.o.o("refreshLayout");
                        throw null;
                    }
                    wxRefreshLayout2.postDelayed(new z(z1Var), 100L);
                }
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentUICMoreIcon$initTitleView$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentUICMoreIcon$initTitleView$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        super.onLongPress(motionEvent);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentUICMoreIcon$initTitleView$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        com.tencent.mm.sdk.platformtools.m2.j("LiveEntranceFragmentUICMoreIcon", "onSingleTapConfirmed", null);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentUICMoreIcon$initTitleView$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        com.tencent.mm.sdk.platformtools.m2.j("LiveEntranceFragmentUICMoreIcon", "onSingleTapUp", null);
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentUICMoreIcon$initTitleView$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return false;
    }
}
