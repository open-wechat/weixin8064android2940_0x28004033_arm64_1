package fp0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k2;
import androidx.recyclerview.widget.l3;
import com.google.android.material.tabs.TabLayout;
import com.tencent.maas.material.MJMaterialCategory;
import com.tencent.maas.material.MJMaterialInfo;
import com.tencent.maas.material.MJMaterialPack;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.AdjustSeekBar;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import cp0.i1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import js0.e4;
import js0.m7;
import ph5.n0;
import rq0.p5;

/* loaded from: classes6.dex */
public final class u extends com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.l {

    /* renamed from: J, reason: collision with root package name */
    public gp0.k f232553J;
    public float K;
    public boolean L;
    public ViewGroup M;
    public AdjustSeekBar N;
    public TextView P;
    public TabLayout Q;
    public RecyclerView R;
    public View S;
    public View T;
    public i U;
    public final oh5.g V;
    public final ArrayList W;

    /* renamed from: p0, reason: collision with root package name */
    public final r f232554p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Context context, pq0.r focusedSegmentVM) {
        super(context, focusedSegmentVM);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(focusedSegmentVM, "focusedSegmentVM");
        gp0.k kVar = gp0.k.f255111f;
        this.f232553J = gp0.k.f255111f;
        this.K = 1.0f;
        this.V = oh5.h.a(new l(this));
        this.W = new ArrayList();
        this.f232554p0 = new r(this);
    }

    public static final void L(u uVar, int i16, gp0.k kVar) {
        MJMaterialPack mJMaterialPack;
        MJMaterialInfo mJMaterialInfo;
        Object next;
        Timeline timelineD;
        Timeline timelineD2;
        uVar.getClass();
        if (kotlin.jvm.internal.o.b(kVar, gp0.k.f255112g)) {
            return;
        }
        gp0.k filterInfo = i16 == 0 ? gp0.k.f255111f : kVar;
        if (!kotlin.jvm.internal.o.b(uVar.f232553J.f255113a, kVar.f255113a)) {
            uVar.K = 1.0f;
            uVar.J();
            i iVar = uVar.U;
            if (iVar != null) {
                float f16 = uVar.K;
                h hVar = (h) iVar;
                Segment segment = hVar.f232537c.f329847a;
                ClipSegment clipSegment = segment instanceof ClipSegment ? (ClipSegment) segment : null;
                if (clipSegment != null && (timelineD2 = clipSegment.D()) != null) {
                    ClipSegment.G0(clipSegment, f16, timelineD2);
                }
                hVar.f232536b.G3().S3();
            }
            uVar.getAdapter().v(i16, filterInfo);
            i iVar2 = uVar.U;
            if (iVar2 != null) {
                h hVar2 = (h) iVar2;
                kotlin.jvm.internal.o.g(filterInfo, "filterInfo");
                i1 i1Var = hVar2.f232536b;
                p5 p5VarE3 = i1Var.E3();
                p5VarE3.getClass();
                String filterID = filterInfo.f255113a;
                kotlin.jvm.internal.o.g(filterID, "filterID");
                m7 m7Var = (m7) p5VarE3.O3();
                m7Var.getClass();
                kotlinx.coroutines.l.d(m7Var.ga(), null, null, new e4(m7Var, filterID, null), 3, null);
                if (kotlin.jvm.internal.o.b(filterInfo, gp0.k.f255111f)) {
                    Segment segment2 = hVar2.f232537c.f329847a;
                    ClipSegment clipSegment2 = segment2 instanceof ClipSegment ? (ClipSegment) segment2 : null;
                    if (clipSegment2 != null && (timelineD = clipSegment2.D()) != null) {
                        ClipSegment.k1(clipSegment2, "", timelineD);
                    }
                    i1Var.G3().S3();
                } else {
                    gp0.c cVar = (gp0.c) i1Var.g4().f299029d.getValue();
                    if (cVar != null && (mJMaterialPack = cVar.f255101a) != null) {
                        Iterator it = ((ArrayList) mJMaterialPack.a()).iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                mJMaterialInfo = null;
                                break;
                            }
                            Iterator it5 = ((ArrayList) ((MJMaterialCategory) it.next()).a()).iterator();
                            while (true) {
                                if (!it5.hasNext()) {
                                    next = null;
                                    break;
                                } else {
                                    next = it5.next();
                                    if (kotlin.jvm.internal.o.b(((MJMaterialInfo) next).f29674b, filterID)) {
                                        break;
                                    }
                                }
                            }
                            mJMaterialInfo = (MJMaterialInfo) next;
                            if (mJMaterialInfo != null) {
                                break;
                            }
                        }
                        if (mJMaterialInfo != null) {
                            lp0.f fVarG4 = i1Var.g4();
                            gp0.b bVar = gp0.b.f255099d;
                            gp0.a aVar = new gp0.a(mJMaterialInfo, filterInfo.f255117e);
                            fVarG4.getClass();
                            kotlinx.coroutines.l.d(fVarG4.f299027b, null, null, new lp0.d(aVar, fVarG4, bVar, null), 3, null);
                        }
                    }
                }
            }
        }
        uVar.setSelectedFilterInfo(filterInfo);
        uVar.getAdapter().x(filterInfo);
        uVar.P(filterInfo.f255116d);
        uVar.post(new t(uVar));
    }

    public static final void M(u uVar) {
        RecyclerView recyclerView = uVar.R;
        RecyclerView.LayoutManager layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int iT = (linearLayoutManager.t() + linearLayoutManager.x()) / 2;
        gp0.k kVar = (gp0.k) n0.Y(uVar.getAdapter().f347609d, iT);
        if (kVar == null) {
            return;
        }
        if (kotlin.jvm.internal.o.b(kVar.f255113a, gp0.k.f255112g.f255113a) && (kVar = (gp0.k) n0.Y(uVar.getAdapter().f347609d, iT + 1)) == null) {
            gp0.k kVar2 = (gp0.k) n0.Y(uVar.getAdapter().f347609d, iT - 1);
            if (kVar2 == null) {
                kVar2 = gp0.k.f255111f;
            }
            kVar = kVar2;
        }
        uVar.P(kVar.f255116d);
    }

    public static final void N(u uVar, int i16) {
        uVar.getClass();
        m2.j("FilterPanel", "smoothScrollToCenter: index " + i16, null);
        RecyclerView recyclerView = uVar.R;
        if (recyclerView != null) {
            or0.f.a(recyclerView, i16, true);
        }
    }

    public static final void O(u uVar, float f16) {
        uVar.getClass();
        if (Float.compare(f16, 0) == 0) {
            TextView textView = uVar.P;
            if (textView == null) {
                return;
            }
            textView.setText("0");
            return;
        }
        TextView textView2 = uVar.P;
        if (textView2 == null) {
            return;
        }
        String str = String.format("%d", Arrays.copyOf(new Object[]{Integer.valueOf((int) (f16 * 100))}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        textView2.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f getAdapter() {
        return (f) ((oh5.n) this.V).getValue();
    }

    private final void setSelectedFilterInfo(gp0.k kVar) {
        this.f232553J = kVar;
        post(new t(this));
    }

    public final void P(int i16) {
        ea.i iVarK;
        Iterator it = this.W.iterator();
        int i17 = 0;
        while (true) {
            if (!it.hasNext()) {
                i17 = -1;
                break;
            } else {
                if (((gp0.j) it.next()).f255110b == i16) {
                    break;
                } else {
                    i17++;
                }
            }
        }
        if (i17 < 0) {
            return;
        }
        m2.j("FilterPanel", "selectTab: tabIndex " + i17, null);
        TabLayout tabLayout = this.Q;
        if (tabLayout == null || (iVarK = tabLayout.k(i17)) == null) {
            return;
        }
        iVarK.b();
    }

    public final void Q(List categories, String str) {
        kotlin.jvm.internal.o.g(categories, "categories");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.W;
        arrayList2.clear();
        gp0.k kVar = gp0.k.f255111f;
        arrayList.add(gp0.k.f255111f);
        Iterator it = categories.iterator();
        while (it.hasNext()) {
            MJMaterialCategory mJMaterialCategory = (MJMaterialCategory) it.next();
            if (!mJMaterialCategory.a().isEmpty()) {
                String str2 = mJMaterialCategory.f29670c;
                kotlin.jvm.internal.o.f(str2, "getCategoryName(...)");
                arrayList2.add(new gp0.j(str2, mJMaterialCategory.f29669b));
                gp0.k kVar2 = gp0.k.f255111f;
                arrayList.add(gp0.k.f255112g);
                for (MJMaterialInfo mJMaterialInfo : mJMaterialCategory.a()) {
                    String str3 = mJMaterialInfo.f29674b;
                    kotlin.jvm.internal.o.f(str3, "getMaterialID(...)");
                    String str4 = mJMaterialInfo.f29676d;
                    kotlin.jvm.internal.o.f(str4, "getMaterialName(...)");
                    String str5 = mJMaterialInfo.f29677e;
                    kotlin.jvm.internal.o.f(str5, "getPreviewImageURL(...)");
                    gp0.k kVar3 = new gp0.k(str3, str4, str5, mJMaterialCategory.f29669b, lo0.i.f298885d);
                    if (kotlin.jvm.internal.o.b(str, kVar3.f255113a)) {
                        setSelectedFilterInfo(kVar3);
                    }
                    arrayList.add(kVar3);
                }
            }
        }
        post(new q(this, arrayList));
        ViewGroup viewGroup = this.M;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        TabLayout tabLayout = this.Q;
        if (tabLayout != null) {
            tabLayout.setVisibility(0);
        }
        RecyclerView recyclerView = this.R;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        View view = this.S;
        if (view != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/filter/FilterPanel", "showContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/filter/FilterPanel", "showContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.T;
        if (view2 == null) {
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/filter/FilterPanel", "showContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/filter/FilterPanel", "showContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void R(gp0.a clipData, boolean z16) {
        Object next;
        kotlin.jvm.internal.o.g(clipData, "clipData");
        Iterator it = getAdapter().f347609d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (kotlin.jvm.internal.o.b(((gp0.k) next).f255113a, clipData.f255097a.f29674b)) {
                    break;
                }
            }
        }
        gp0.k kVar = (gp0.k) next;
        if (kVar == null) {
            return;
        }
        int i16 = kVar.f255116d;
        gp0.k kVar2 = gp0.k.f255111f;
        String filterID = kVar.f255113a;
        kotlin.jvm.internal.o.g(filterID, "filterID");
        String filterName = kVar.f255114b;
        kotlin.jvm.internal.o.g(filterName, "filterName");
        String previewImageURL = kVar.f255115c;
        kotlin.jvm.internal.o.g(previewImageURL, "previewImageURL");
        lo0.i materialLoadState = clipData.f255098b;
        kotlin.jvm.internal.o.g(materialLoadState, "materialLoadState");
        S(new gp0.k(filterID, filterName, previewImageURL, i16, materialLoadState), z16);
    }

    public final void S(gp0.k kVar, boolean z16) {
        Iterator it = getAdapter().f347609d.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else if (kotlin.jvm.internal.o.b(((gp0.k) it.next()).f255113a, kVar.f255113a)) {
                break;
            } else {
                i16++;
            }
        }
        m2.j("FilterPanel", "updateFilterState: index " + i16, null);
        if (i16 < 0) {
            return;
        }
        getAdapter().v(i16, kVar);
        if (z16) {
            getAdapter().x(kVar);
            post(new s(this, kVar, i16));
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public void c(Context context, FrameLayout bodyContainerLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bodyContainerLayout, "bodyContainerLayout");
        ad.b(context).inflate(R.layout.dfs, bodyContainerLayout);
    }

    public final float getFilterIntensity() {
        return this.K;
    }

    @Override // bp0.f
    public String getToolbarTitle() {
        String strR = is4.a.r(getContext(), R.string.ll9);
        kotlin.jvm.internal.o.f(strR, "getString(...)");
        return strR;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.l, com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void p() {
        super.p();
        ViewGroup viewGroup = this.M;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        TabLayout tabLayout = this.Q;
        if (tabLayout != null) {
            tabLayout.setVisibility(8);
        }
        RecyclerView recyclerView = this.R;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        View view = this.S;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/filter/FilterPanel", "hideContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/filter/FilterPanel", "hideContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.T;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/filter/FilterPanel", "hideContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/filter/FilterPanel", "hideContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        I(new o(this), new p(this));
        z.b(this, this.S, null);
    }

    public final void setFilterIntensity(float f16) {
        this.K = f16;
    }

    public final void setFilterOptionCallback(i optionCallback) {
        kotlin.jvm.internal.o.g(optionCallback, "optionCallback");
        this.U = optionCallback;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void u(com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q panel) {
        List<di5.l> onProgressChangedCallback;
        kotlin.jvm.internal.o.g(panel, "panel");
        this.M = (ViewGroup) findViewById(R.id.q7k);
        this.N = (AdjustSeekBar) findViewById(R.id.q7j);
        this.P = (TextView) findViewById(R.id.q7l);
        this.Q = (TabLayout) findViewById(R.id.q4x);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.e4u);
        k2 itemAnimator = recyclerView.getItemAnimator();
        l3 l3Var = itemAnimator instanceof l3 ? (l3) itemAnimator : null;
        if (l3Var != null) {
            l3Var.f7827g = false;
        }
        recyclerView.f(new j(this));
        this.R = recyclerView;
        this.S = findViewById(R.id.q3i);
        this.T = findViewById(R.id.hmo);
        AdjustSeekBar adjustSeekBar = this.N;
        if (adjustSeekBar != null && (onProgressChangedCallback = adjustSeekBar.getOnProgressChangedCallback()) != null) {
            onProgressChangedCallback.add(new m(this));
        }
        RecyclerView recyclerView2 = this.R;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(getAdapter());
        }
        RecyclerView recyclerView3 = this.R;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        RecyclerView recyclerView4 = this.R;
        if (recyclerView4 != null) {
            recyclerView4.N(new a(is4.a.h(getContext(), R.dimen.f36506cn), is4.a.h(getContext(), R.dimen.f36464bn)));
        }
        TabLayout tabLayout = this.Q;
        if (tabLayout != null) {
            tabLayout.a(this.f232554p0);
        }
        View view = this.S;
        if (view != null) {
            view.setOnClickListener(new n(this));
        }
        post(new t(this));
    }
}
