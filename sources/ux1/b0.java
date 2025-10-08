package ux1;

import android.util.Pair;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes14.dex */
public final class b0 {

    /* renamed from: a */
    public WeakReference f376698a;

    /* renamed from: b */
    public final HashMap f376699b;

    /* renamed from: c */
    public final z f376700c;

    /* renamed from: d */
    public final a0 f376701d;

    public b0() {
        HashMap map = new HashMap();
        this.f376699b = map;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V"));
        arrayList.add(new Pair("onDrawOver", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V"));
        map.put("com/tencent/mm/plugin/finder/feed/FinderTimelineMachineViewCallback$SpacesItemDecoration", new Pair("androidx/recyclerview/widget/RecyclerView$ItemDecoration", arrayList));
        map.put("com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback$SpacesItemDecoration", new Pair("androidx/recyclerview/widget/RecyclerView$ItemDecoration", arrayList));
        map.put("com/tencent/mm/plugin/finder/storage/FinderStaggeredConfig$getItemDecoration$", new Pair("androidx/recyclerview/widget/RecyclerView$ItemDecoration", arrayList));
        WeakReference weakReference = this.f376698a;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f376700c = new z(this);
        this.f376701d = new a0();
    }
}
