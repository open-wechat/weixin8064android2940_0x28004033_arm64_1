package com.tencent.mm.plugin.finder.search;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.search.FTSSearchView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import wq4.dm2;
import wq4.xr2;

@tw4.a(7)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\f\rB\u0007\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/finder/search/FinderTopicSearchUI;", "Lcom/tencent/mm/ui/MMActivity;", "Lq35/v;", "Lq35/m;", "Landroid/view/View;", "view", "Loh5/f0;", "onClickCancelBtn", "onClickBackBtn", "onClickClearTextBtn", "<init>", "()V", "com/tencent/mm/plugin/finder/search/u4", "com/tencent/mm/plugin/finder/search/v4", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderTopicSearchUI extends MMActivity implements q35.v, q35.m {

    /* renamed from: e, reason: collision with root package name */
    public FTSSearchView f118152e;

    /* renamed from: g, reason: collision with root package name */
    public int f118154g;

    /* renamed from: h, reason: collision with root package name */
    public int f118155h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f118156i;

    /* renamed from: o, reason: collision with root package name */
    public int f118159o;

    /* renamed from: r, reason: collision with root package name */
    public View f118162r;

    /* renamed from: s, reason: collision with root package name */
    public CoordinatorLayout f118163s;

    /* renamed from: t, reason: collision with root package name */
    public RefreshLoadMoreLayout f118164t;

    /* renamed from: u, reason: collision with root package name */
    public RecyclerView f118165u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f118166v;

    /* renamed from: w, reason: collision with root package name */
    public View f118167w;

    /* renamed from: x, reason: collision with root package name */
    public zo.p0 f118168x;

    /* renamed from: y, reason: collision with root package name */
    public j4 f118169y;

    /* renamed from: f, reason: collision with root package name */
    public String f118153f = "";

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f118157m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    public String f118158n = "";

    /* renamed from: p, reason: collision with root package name */
    public boolean f118160p = true;

    /* renamed from: q, reason: collision with root package name */
    public final HashMap f118161q = new HashMap();

    @Override // q35.m
    public boolean G0() {
        hideVKB();
        if (L6()) {
            return true;
        }
        ql3.f.INSTANCE.idkeyStat(1265L, 9L, 1L, false);
        return false;
    }

    public final int K6() {
        RecyclerView recyclerView = this.f118165u;
        if (recyclerView != null) {
            androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
            return adapter != null ? adapter.getItemCount() : this.f118157m.size();
        }
        kotlin.jvm.internal.o.o("recyclerView");
        throw null;
    }

    public final boolean L6() {
        String string;
        FTSSearchView fTSSearchView = this.f118152e;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        String totalQuery = fTSSearchView.getFtsEditText().getTotalQuery();
        if (totalQuery == null || (string = wk5.n0.q0(totalQuery).toString()) == null) {
            string = "";
        }
        if (x8.K0(string)) {
            return true;
        }
        O6(string);
        j4 j4Var = this.f118169y;
        if (j4Var == null) {
            return false;
        }
        j4Var.c(string);
        return false;
    }

    public final void M6(int i16, int i17, dm2 dm2Var) {
        ArrayList arrayList;
        int iK6 = K6();
        int iK62 = K6();
        if (i16 == 0 && i17 == 0 && dm2Var != null) {
            ql3.f.INSTANCE.idkeyStat(1265L, 10L, 1L, false);
            LinkedList list = dm2Var.getList(7);
            kotlin.jvm.internal.o.f(list, "getTopicInfoList(...)");
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                arrayList = this.f118157m;
                if (!zHasNext) {
                    break;
                } else {
                    arrayList2.add(Boolean.valueOf(arrayList.add((xr2) it.next())));
                }
            }
            this.f118154g = dm2Var.getInteger(2);
            this.f118155h = dm2Var.getInteger(9);
            this.f118156i = dm2Var.getByteString(5);
            int iK63 = K6();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTopicSearchUI", "onSceneEnd " + dm2Var.getInteger(2) + ' ' + dm2Var.getInteger(3) + ' ' + arrayList.size(), null);
            iK62 = iK63;
        } else {
            ql3.f.INSTANCE.idkeyStat(1265L, 11L, 1L, false);
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f118164t;
        if (refreshLoadMoreLayout == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout.N(0);
        if (iK62 == 0) {
            View view = this.f118167w;
            if (view == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/search/FinderTopicSearchUI", "onCgiBack", "(IILcom/tencent/mm/protocal/protobuf/FinderSearchResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/search/FinderTopicSearchUI", "onCgiBack", "(IILcom/tencent/mm/protocal/protobuf/FinderSearchResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = this.f118166v;
            if (textView == null) {
                kotlin.jvm.internal.o.o("noResultView");
                throw null;
            }
            textView.setVisibility(0);
            RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f118164t;
            if (refreshLoadMoreLayout2 == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout2.setVisibility(8);
        } else {
            View view2 = this.f118167w;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/search/FinderTopicSearchUI", "onCgiBack", "(IILcom/tencent/mm/protocal/protobuf/FinderSearchResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/search/FinderTopicSearchUI", "onCgiBack", "(IILcom/tencent/mm/protocal/protobuf/FinderSearchResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView2 = this.f118166v;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("noResultView");
                throw null;
            }
            textView2.setVisibility(8);
            RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.f118164t;
            if (refreshLoadMoreLayout3 == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout3.setVisibility(0);
            CoordinatorLayout coordinatorLayout = this.f118163s;
            if (coordinatorLayout == null) {
                kotlin.jvm.internal.o.o("mainContainer");
                throw null;
            }
            coordinatorLayout.setVisibility(0);
            View view3 = this.f118162r;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("rootView");
                throw null;
            }
            view3.setBackground(getContext().getResources().getDrawable(R.color.f35330a));
        }
        if (iK6 == 0) {
            RecyclerView recyclerView = this.f118165u;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (iK6 < iK62) {
            RecyclerView recyclerView2 = this.f118165u;
            if (recyclerView2 == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            androidx.recyclerview.widget.c2 adapter2 = recyclerView2.getAdapter();
            if (adapter2 != null) {
                adapter2.notifyItemRangeInserted(iK6, iK62 - iK6);
            }
        }
    }

    public final void N6(boolean z16) {
        if (x8.K0(this.f118158n)) {
            return;
        }
        HashMap map = this.f118161q;
        if (!map.isEmpty()) {
            fk2.k3.f230412a.a(this.f118158n, this.f118153f, 0, map, 2);
            if (z16) {
                map.clear();
            }
        }
    }

    public final void O6(String str) {
        N6(true);
        this.f118153f = str;
        this.f118154g = 0;
        this.f118155h = 0;
        this.f118156i = null;
        this.f118157m.clear();
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        this.f118158n = string;
        zo.p0 p0Var = this.f118168x;
        if (p0Var != null) {
            p0Var.e();
        }
        zo.p0 p0Var2 = new zo.p0(str, this.f118154g, this.f118158n, this.f118156i, this.f118159o, null, null, null, null, null, false, 0, 4064, null);
        this.f118168x = p0Var2;
        ah0.v.S(p0Var2.j(), new a5(this));
        View view = this.f118167w;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderTopicSearchUI", "startSearch", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/search/FinderTopicSearchUI", "startSearch", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = this.f118166v;
        if (textView == null) {
            kotlin.jvm.internal.o.o("noResultView");
            throw null;
        }
        textView.setVisibility(8);
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f118164t;
        if (refreshLoadMoreLayout == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout.setVisibility(8);
        RecyclerView recyclerView = this.f118165u;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/FinderTopicSearchUI", "startSearch", "(Ljava/lang/String;)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/search/FinderTopicSearchUI", "startSearch", "(Ljava/lang/String;)V", "Undefined", "scrollToPosition", "(I)V");
    }

    @Override // q35.m
    public void R1(boolean z16) {
        if (z16) {
            String str = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya() + ",1";
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSearchReportLogic", "report19184 " + str, null);
            ql3.f.INSTANCE.kvStat(19184, str);
        }
    }

    @Override // q35.m
    public void X4(int i16, q35.w wVar) {
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean enableActivityAnimation() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.f34573p, R.anim.f34573p);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b_q;
    }

    @Override // q35.v
    public void onClickBackBtn(View view) {
        hideVKB();
        finish();
    }

    public void onClickCancelBtn(View view) {
        hideVKB();
        finish();
    }

    @Override // q35.m
    public void onClickClearTextBtn(View view) {
        FTSSearchView fTSSearchView = this.f118152e;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView.getFtsEditText().m();
        showVKB();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        fixStatusbar(true);
        super.onCreate(bundle);
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(getResources().getColor(R.color.a9e));
        FTSSearchView fTSSearchView = new FTSSearchView((Context) this, false);
        this.f118152e = fTSSearchView;
        fTSSearchView.setSearchViewListener(this);
        FTSSearchView fTSSearchView2 = this.f118152e;
        if (fTSSearchView2 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView2.getFtsEditText().setHint(getString(R.string.f46521y8));
        FTSSearchView fTSSearchView3 = this.f118152e;
        if (fTSSearchView3 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView3.getFtsEditText().setFtsEditTextListener(this);
        FTSSearchView fTSSearchView4 = this.f118152e;
        if (fTSSearchView4 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView4.getFtsEditText().setCanDeleteTag(false);
        FTSSearchView fTSSearchView5 = this.f118152e;
        if (fTSSearchView5 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView5.getFtsEditText().g();
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        kotlin.jvm.internal.o.d(supportActionBar);
        FTSSearchView fTSSearchView6 = this.f118152e;
        if (fTSSearchView6 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        supportActionBar.y(fTSSearchView6);
        this.f118159o = getIntent().getIntExtra("request_type", 4);
        this.f118160p = getIntent().getBooleanExtra("need_history", false);
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        this.f118158n = string;
        this.f118153f = "";
        FTSSearchView fTSSearchView7 = this.f118152e;
        if (fTSSearchView7 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView7.getFtsEditText().m();
        FTSSearchView fTSSearchView8 = this.f118152e;
        if (fTSSearchView8 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView8.getFtsEditText().s();
        if (this.f118160p) {
            View viewFindViewById = getContext().findViewById(R.id.h0r);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderTopicSearchUI", "initData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/search/FinderTopicSearchUI", "initData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f118169y = new j4(this, new z4(this));
        } else {
            View viewFindViewById2 = getContext().findViewById(R.id.h0r);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/FinderTopicSearchUI", "initData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/search/FinderTopicSearchUI", "initData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTopicSearchUI", "initData", null);
        View viewFindViewById3 = getContext().findViewById(R.id.m7g);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f118162r = viewFindViewById3;
        View viewFindViewById4 = getContext().findViewById(R.id.j8y);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f118163s = (CoordinatorLayout) viewFindViewById4;
        View viewFindViewById5 = getContext().findViewById(R.id.m6e);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) viewFindViewById5;
        this.f118164t = refreshLoadMoreLayout;
        this.f118165u = refreshLoadMoreLayout.getRecyclerView();
        View viewFindViewById6 = getContext().findViewById(R.id.kcj);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f118166v = (TextView) viewFindViewById6;
        View viewFindViewById7 = getContext().findViewById(R.id.im7);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f118167w = viewFindViewById7;
        FinderLinearLayoutManager finderLinearLayoutManager = new FinderLinearLayoutManager(this);
        RecyclerView recyclerView = this.f118165u;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView.setLayoutManager(finderLinearLayoutManager);
        RecyclerView recyclerView2 = this.f118165u;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView2.setAdapter(new v4(this, 0, 1, null));
        RecyclerView recyclerView3 = this.f118165u;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView3.setHasFixedSize(true);
        RecyclerView recyclerView4 = this.f118165u;
        if (recyclerView4 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView4.setItemViewCacheSize(5);
        RecyclerView recyclerView5 = this.f118165u;
        if (recyclerView5 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView5.setOnTouchListener(new w4(this));
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f118164t;
        if (refreshLoadMoreLayout2 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout2.setEnablePullDownHeader(false);
        RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.f118164t;
        if (refreshLoadMoreLayout3 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        View viewInflate = ad.b(getContext()).inflate(R.layout.bs5, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        refreshLoadMoreLayout3.setLoadMoreFooter(viewInflate);
        RefreshLoadMoreLayout refreshLoadMoreLayout4 = this.f118164t;
        if (refreshLoadMoreLayout4 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout4.setActionCallback(new y4(this));
        String str = this.f118153f;
        if (str != null) {
            FTSSearchView fTSSearchView9 = this.f118152e;
            if (fTSSearchView9 == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            fTSSearchView9.getFtsEditText().n(str, null);
        }
        RecyclerView recyclerView6 = this.f118165u;
        if (recyclerView6 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        androidx.recyclerview.widget.c2 adapter = recyclerView6.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        RecyclerView recyclerView7 = this.f118165u;
        if (recyclerView7 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(recyclerView7, arrayList3.toArray(), "com/tencent/mm/plugin/finder/search/FinderTopicSearchUI", "initContentView", "()V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView7.Z0(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(recyclerView7, "com/tencent/mm/plugin/finder/search/FinderTopicSearchUI", "initContentView", "()V", "Undefined", "scrollToPosition", "(I)V");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        j4 j4Var = this.f118169y;
        if (j4Var != null) {
            j4Var.a();
        }
        N6(true);
        super.onDestroy();
    }

    @Override // q35.l
    public void p2(String str, String str2, List list, q35.n nVar) {
        String string;
        if (str == null || (string = wk5.n0.q0(str).toString()) == null) {
            string = "";
        }
        if (x8.K0(string)) {
            View view = this.f118167w;
            if (view == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderTopicSearchUI", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/search/FinderTopicSearchUI", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = this.f118166v;
            if (textView == null) {
                kotlin.jvm.internal.o.o("noResultView");
                throw null;
            }
            textView.setVisibility(8);
            RefreshLoadMoreLayout refreshLoadMoreLayout = this.f118164t;
            if (refreshLoadMoreLayout == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout.setVisibility(8);
        } else {
            L6();
        }
        j4 j4Var = this.f118169y;
        if (j4Var != null) {
            j4Var.b(string);
        }
    }
}
