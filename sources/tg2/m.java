package tg2;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import fg2.i0;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import ph5.n0;
import ph5.z;
import rg2.v2;
import rg2.x2;
import rg2.y2;
import sf2.j5;
import ug2.f0;
import wq4.nk2;
import x52.nl;

/* loaded from: classes9.dex */
public class m extends t2 {

    /* renamed from: d */
    public final ArrayList f364336d;

    /* renamed from: e */
    public final di5.a f364337e;

    /* renamed from: f */
    public final y2 f364338f;

    /* renamed from: g */
    public final di5.a f364339g;

    /* renamed from: h */
    public final di5.a f364340h;

    /* renamed from: i */
    public final int f364341i;

    /* renamed from: m */
    public final String f364342m;

    /* renamed from: n */
    public final int f364343n;

    /* renamed from: o */
    public long f364344o;

    /* renamed from: p */
    public final int f364345p;

    public m(ArrayList feedDataList, di5.a autoPlayManager, y2 caller, di5.a loadMoreCall, di5.a canLoadingMore, int i16) {
        kotlin.jvm.internal.o.g(feedDataList, "feedDataList");
        kotlin.jvm.internal.o.g(autoPlayManager, "autoPlayManager");
        kotlin.jvm.internal.o.g(caller, "caller");
        kotlin.jvm.internal.o.g(loadMoreCall, "loadMoreCall");
        kotlin.jvm.internal.o.g(canLoadingMore, "canLoadingMore");
        this.f364336d = feedDataList;
        this.f364337e = autoPlayManager;
        this.f364338f = caller;
        this.f364339g = loadMoreCall;
        this.f364340h = canLoadingMore;
        this.f364341i = i16;
        this.f364342m = "NewEntrancePlayChecker";
        this.f364343n = b();
        this.f364345p = a3.f181960a.getResources().getDisplayMetrics().heightPixels;
    }

    public final void a(RecyclerView recyclerView) throws JSONException {
        j5 j5Var;
        if (recyclerView != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager");
            FinderStaggeredGridLayoutManager finderStaggeredGridLayoutManager = (FinderStaggeredGridLayoutManager) layoutManager;
            int i16 = this.f364341i;
            int[] iArr = new int[i16];
            int[] iArr2 = new int[i16];
            finderStaggeredGridLayoutManager.u(iArr);
            finderStaggeredGridLayoutManager.v(iArr2);
            int I = z.I(iArr);
            int iZ = z.Z(iArr2);
            int i17 = this.f364345p / 2;
            m2.j(c(), "#findMiddleElement firstVisibleItemPos=" + I + ", lastVisibleItemPos=" + iZ, null);
            if (I <= iZ) {
                while (true) {
                    View viewFindViewByPosition = finderStaggeredGridLayoutManager.findViewByPosition(I);
                    if (viewFindViewByPosition != null) {
                        j5Var = (j5) n0.Y(this.f364336d, I);
                        oh5.g gVar = nl.f420510n3;
                        if ((((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() == 1 ? v2.f345841b : null) != null && v2.f345842c) {
                            if (j5Var instanceof BaseFinderFeed) {
                                nk2 nk2Var = ((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() == 1 ? v2.f345841b : null;
                                if (nk2Var != null && ((BaseFinderFeed) j5Var).getFeedObject().getFeedObject().getId() == nk2Var.getLong(3)) {
                                    m2.j(c(), "#findMiddleElement redDot find it. index=" + I, null);
                                    break;
                                }
                            }
                        } else {
                            Rect rect = new Rect();
                            viewFindViewByPosition.getGlobalVisibleRect(rect);
                            if (rect.contains(rect.left, i17)) {
                                m2.j(c(), "#findMiddleElement find it. index=" + I, null);
                                break;
                            }
                        }
                    }
                    if (I == iZ) {
                        break;
                    } else {
                        I++;
                    }
                }
                j5Var = null;
            } else {
                j5Var = null;
            }
            if (j5Var == null) {
                m2.j(c(), "#checkAutoPlay ops! you are git the margin", null);
                return;
            }
            y2 y2Var = this.f364338f;
            y2Var.getClass();
            Iterator it = ((ArrayList) y2Var.f345857a).iterator();
            while (it.hasNext()) {
                ((x2) it.next()).a(j5Var);
            }
            di5.a aVar = this.f364337e;
            i0 i0Var = (i0) aVar.invoke();
            if (i0Var != null) {
                i0Var.H(d(j5Var));
            }
            String strC = c();
            StringBuilder sb6 = new StringBuilder("#checkAutoPlay find it. is my self play? ");
            i0 i0Var2 = (i0) aVar.invoke();
            sb6.append(i0Var2 != null ? Boolean.valueOf(i0Var2.K) : null);
            m2.j(strC, sb6.toString(), null);
        }
    }

    public int b() {
        return ((Number) a20.f118939a.c0().p()).intValue();
    }

    public String c() {
        return this.f364342m;
    }

    public boolean d(j5 j5Var) {
        return (j5Var instanceof vg2.b) || (j5Var instanceof ug2.c) || (j5Var instanceof f0);
    }

    public final void e(String source, RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (((Boolean) this.f364340h.invoke()).booleanValue()) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager");
            int[] iArr = new int[this.f364341i];
            ((FinderStaggeredGridLayoutManager) layoutManager).v(iArr);
            int iZ = z.Z(iArr);
            ArrayList arrayList = this.f364336d;
            int size = arrayList.size();
            int i16 = this.f364343n;
            boolean z16 = size > 0 && iZ >= arrayList.size() - i16;
            m2.j(c(), "checkLoadMore: source=" + source + ", enableLoadMore=" + z16 + ", lastPos=" + iZ + ", preloadCount=" + i16 + ", dataSize=" + arrayList.size(), null);
            if (z16) {
                this.f364339g.invoke();
            }
        }
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/NewEntranceRVScrollAutoPlayChecker", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        m2.j(c(), "onScrollStateChanged: " + i16, null);
        v2.f345841b = null;
        if (i16 == 0) {
            a(recyclerView);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/NewEntranceRVScrollAutoPlayChecker", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/NewEntranceRVScrollAutoPlayChecker", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f364344o > 50) {
            this.f364344o = jCurrentTimeMillis;
            e("onScrolled", recyclerView);
        }
        Iterator it = ((ArrayList) this.f364338f.f345857a).iterator();
        while (it.hasNext()) {
            ((x2) it.next()).e();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/NewEntranceRVScrollAutoPlayChecker", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
