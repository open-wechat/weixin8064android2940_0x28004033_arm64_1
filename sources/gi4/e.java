package gi4;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.t2;
import ci4.n;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes9.dex */
public final class e extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final RecyclerView f247269d;

    /* renamed from: e, reason: collision with root package name */
    public final f f247270e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f247271f;

    /* renamed from: g, reason: collision with root package name */
    public final Map f247272g;

    public e(RecyclerView recyclerView, f ctx) {
        o.g(recyclerView, "recyclerView");
        o.g(ctx, "ctx");
        this.f247269d = recyclerView;
        this.f247270e = ctx;
        this.f247271f = true;
        this.f247272g = new LinkedHashMap();
        recyclerView.f(this);
        c2 adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.registerAdapterDataObserver(new c(this));
        }
        recyclerView.post(new b(this));
    }

    public final void a() {
        int iW;
        int iY;
        String strV;
        RecyclerView.LayoutManager layoutManager;
        int i16;
        Map map;
        String str;
        LinkedHashMap linkedHashMap;
        Boolean bool;
        String strV2;
        e eVar = this;
        if (!eVar.f247271f) {
            m2.j("FTSExposeChecker", "doTrace: not visible", null);
            return;
        }
        RecyclerView.LayoutManager layoutManager2 = eVar.f247269d.getLayoutManager();
        if (layoutManager2 == null) {
            return;
        }
        boolean z16 = false;
        if (layoutManager2 instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager2;
            iW = linearLayoutManager.w();
            iY = linearLayoutManager.y();
        } else if (layoutManager2 instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager2;
            int i17 = staggeredGridLayoutManager.f7602d;
            int[] iArr = new int[i17];
            int[] iArr2 = new int[i17];
            staggeredGridLayoutManager.u(iArr);
            staggeredGridLayoutManager.v(iArr2);
            int i18 = iArr[0];
            int i19 = iArr2[0];
            for (int i26 = 1; i26 < i17; i26++) {
                int i27 = iArr[i26];
                if (i18 > i27) {
                    i18 = i27;
                }
            }
            for (int i28 = 1; i28 < i17; i28++) {
                int i29 = iArr2[i28];
                if (i19 < i29) {
                    i19 = i29;
                }
            }
            iW = i18;
            iY = i19;
        } else {
            iW = -1;
            iY = -1;
        }
        Integer numValueOf = Integer.valueOf(iW);
        Integer numValueOf2 = Integer.valueOf(iY);
        int iIntValue = numValueOf.intValue();
        int iIntValue2 = numValueOf2.intValue();
        if (iIntValue > iIntValue2) {
            return;
        }
        while (true) {
            Map map2 = eVar.f247272g;
            f fVar = eVar.f247270e;
            n nVar = (n) n0.Y(((a) fVar).f247265a.a(), iIntValue);
            if (nVar == null || (strV = nVar.v()) == null) {
                strV = "";
            }
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) map2;
            Object obj = linkedHashMap2.get(strV);
            Boolean bool2 = Boolean.TRUE;
            if (o.b(obj, bool2)) {
                layoutManager = layoutManager2;
            } else {
                View viewFindViewByPosition = layoutManager2.findViewByPosition(iIntValue);
                fVar.getClass();
                if (viewFindViewByPosition == null) {
                    layoutManager = layoutManager2;
                    i16 = iIntValue;
                    map = map2;
                    str = "";
                    linkedHashMap = linkedHashMap2;
                    bool = bool2;
                } else {
                    Rect rect = new Rect();
                    if (viewFindViewByPosition.getLocalVisibleRect(rect)) {
                        double height = viewFindViewByPosition.getHeight();
                        double width = viewFindViewByPosition.getWidth();
                        layoutManager = layoutManager2;
                        double d16 = rect.left;
                        str = "";
                        double d17 = rect.top;
                        linkedHashMap = linkedHashMap2;
                        bool = bool2;
                        double d18 = rect.right;
                        i16 = iIntValue;
                        map = map2;
                        double d19 = rect.bottom;
                        if ((d16 == 0.0d ? d18 == width ? d17 == 0.0d ? !((d19 > height ? 1 : (d19 == height ? 0 : -1)) == 0) ? d19 / height : 1.0d : (height - d17) / height : d18 / width : (width - d16) / width) * 100 >= 50) {
                            z16 = true;
                        }
                    } else {
                        layoutManager = layoutManager2;
                        i16 = iIntValue;
                        map = map2;
                        str = "";
                        linkedHashMap = linkedHashMap2;
                        bool = bool2;
                    }
                    z16 = false;
                }
                if (z16) {
                    a aVar = (a) fVar;
                    iIntValue = i16;
                    n nVar2 = (n) n0.Y(aVar.f247265a.a(), iIntValue);
                    String str2 = (nVar2 == null || (strV2 = nVar2.v()) == null) ? str : strV2;
                    Boolean bool3 = bool;
                    if (!o.b(linkedHashMap.get(str2), bool3)) {
                        map.put(str2, bool3);
                        n nVar3 = (n) n0.Y(aVar.f247265a.a(), iIntValue);
                        if (nVar3 != null) {
                            nVar3.w();
                        }
                    }
                } else {
                    iIntValue = i16;
                }
            }
            if (iIntValue == iIntValue2) {
                return;
            }
            iIntValue++;
            eVar = this;
            layoutManager2 = layoutManager;
            z16 = false;
        }
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/teach/base/report/FTSExposeChecker", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/teach/base/report/FTSExposeChecker", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/teach/base/report/FTSExposeChecker", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        o.g(recyclerView, "recyclerView");
        a();
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/teach/base/report/FTSExposeChecker", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
