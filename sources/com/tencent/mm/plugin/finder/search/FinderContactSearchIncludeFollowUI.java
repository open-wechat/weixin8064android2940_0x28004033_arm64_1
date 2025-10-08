package com.tencent.mm.plugin.finder.search;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.FinderFollowListContract;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.search.FTSSearchView;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import wq4.al2;
import wq4.dm2;
import wq4.k04;
import wq4.ox0;
import wq4.wl2;

@tw4.a(7)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\f\rB\u0007\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI;", "Lcom/tencent/mm/ui/vas/VASActivity;", "Lq35/v;", "Lq35/m;", "Landroid/view/View;", "view", "Loh5/f0;", "onClickBackBtn", "onClickCancelBtn", "onClickClearTextBtn", "<init>", "()V", "com/tencent/mm/plugin/finder/search/b", "com/tencent/mm/plugin/finder/search/c", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderContactSearchIncludeFollowUI extends VASActivity implements q35.v, q35.m {
    public static final /* synthetic */ int F = 0;
    public RecyclerView A;
    public TextView B;
    public View C;
    public j4 D;
    public zo.p0 E;

    /* renamed from: e, reason: collision with root package name */
    public FTSSearchView f118054e;

    /* renamed from: g, reason: collision with root package name */
    public int f118056g;

    /* renamed from: h, reason: collision with root package name */
    public int f118057h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f118058i;

    /* renamed from: o, reason: collision with root package name */
    public int f118061o;

    /* renamed from: q, reason: collision with root package name */
    public int f118063q;

    /* renamed from: s, reason: collision with root package name */
    public boolean f118065s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f118066t;

    /* renamed from: u, reason: collision with root package name */
    public long f118067u;

    /* renamed from: v, reason: collision with root package name */
    public int f118068v;

    /* renamed from: x, reason: collision with root package name */
    public View f118070x;

    /* renamed from: y, reason: collision with root package name */
    public CoordinatorLayout f118071y;

    /* renamed from: z, reason: collision with root package name */
    public RefreshLoadMoreLayout f118072z;

    /* renamed from: f, reason: collision with root package name */
    public String f118055f = "";

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f118059m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f118060n = new ArrayList();

    /* renamed from: p, reason: collision with root package name */
    public String f118062p = "";

    /* renamed from: r, reason: collision with root package name */
    public boolean f118064r = true;

    /* renamed from: w, reason: collision with root package name */
    public final HashMap f118069w = new HashMap();

    @Override // q35.m
    public boolean G0() {
        hideVKB();
        if (M6()) {
            return true;
        }
        ql3.f.INSTANCE.idkeyStat(1265L, 9L, 1L, false);
        return false;
    }

    public final int L6() {
        RecyclerView recyclerView = this.A;
        if (recyclerView != null) {
            androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
            return adapter != null ? adapter.getItemCount() : this.f118059m.size();
        }
        kotlin.jvm.internal.o.o("recyclerView");
        throw null;
    }

    public final boolean M6() {
        String string;
        FTSSearchView fTSSearchView = this.f118054e;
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
        Q6(string);
        j4 j4Var = this.D;
        if (j4Var == null) {
            return false;
        }
        j4Var.c(string);
        return false;
    }

    public final void N6(int i16, int i17, dm2 dm2Var) {
        ArrayList arrayList;
        int iL6 = L6();
        int iL62 = L6();
        if (i16 == 0 && i17 == 0 && dm2Var != null) {
            ql3.f.INSTANCE.idkeyStat(1265L, 10L, 1L, false);
            LinkedList list = dm2Var.getList(1);
            kotlin.jvm.internal.o.f(list, "getInfoList(...)");
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                arrayList = this.f118059m;
                if (!zHasNext) {
                    break;
                } else {
                    arrayList2.add(Boolean.valueOf(arrayList.add((wl2) it.next())));
                }
            }
            this.f118056g = dm2Var.getInteger(2);
            this.f118057h = dm2Var.getInteger(3);
            this.f118058i = dm2Var.getByteString(5);
            int iL63 = L6();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderContactSearchIncludeFollowUI", "onSceneEnd " + dm2Var.getInteger(2) + ' ' + dm2Var.getInteger(3) + ' ' + arrayList.size(), null);
            iL62 = iL63;
        } else {
            ql3.f.INSTANCE.idkeyStat(1265L, 11L, 1L, false);
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f118072z;
        if (refreshLoadMoreLayout == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout.N(0);
        if (iL62 == 0) {
            View view = this.C;
            if (view == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI", "onCgiBack", "(IILcom/tencent/mm/protocal/protobuf/FinderSearchResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI", "onCgiBack", "(IILcom/tencent/mm/protocal/protobuf/FinderSearchResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = this.B;
            if (textView == null) {
                kotlin.jvm.internal.o.o("noResultView");
                throw null;
            }
            textView.setVisibility(0);
            RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f118072z;
            if (refreshLoadMoreLayout2 == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout2.setVisibility(8);
        } else {
            View view2 = this.C;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI", "onCgiBack", "(IILcom/tencent/mm/protocal/protobuf/FinderSearchResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI", "onCgiBack", "(IILcom/tencent/mm/protocal/protobuf/FinderSearchResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView2 = this.B;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("noResultView");
                throw null;
            }
            textView2.setVisibility(8);
            RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.f118072z;
            if (refreshLoadMoreLayout3 == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout3.setVisibility(0);
            CoordinatorLayout coordinatorLayout = this.f118071y;
            if (coordinatorLayout == null) {
                kotlin.jvm.internal.o.o("mainContainer");
                throw null;
            }
            coordinatorLayout.setVisibility(0);
        }
        if (iL6 == 0) {
            RecyclerView recyclerView = this.A;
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
        if (iL6 < iL62) {
            RecyclerView recyclerView2 = this.A;
            if (recyclerView2 == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            androidx.recyclerview.widget.c2 adapter2 = recyclerView2.getAdapter();
            if (adapter2 != null) {
                adapter2.notifyItemRangeInserted(iL6, iL62 - iL6);
            }
        }
    }

    public final void O6(wl2 wl2Var, int i16) {
        if (this.f118065s) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderContactSearchIncludeFollowUI", "onContactItemClick select atContact", null);
            FinderContact finderContact = (FinderContact) wl2Var.getCustom(0);
            if (finderContact == null) {
                finderContact = new FinderContact();
            }
            k04 k04VarI = j42.r.i(finderContact);
            getIntent().putExtra("at_select_contact", k04VarI != null ? k04VarI.toByteArray() : null);
            Intent intent = getIntent();
            b32.g gVar = b32.h.f11556a;
            FinderContact finderContact2 = (FinderContact) wl2Var.getCustom(0);
            intent.putExtra("is_follow", b32.g.h(gVar, finderContact2 != null ? finderContact2.getUsername() : null, null, false, false, 14, null));
            setResult(-1, getIntent());
            finish();
            return;
        }
        FinderFollowListContract finderFollowListContract = FinderFollowListContract.f115685a;
        FinderContact finderContact3 = (FinderContact) wl2Var.getCustom(0);
        finderFollowListContract.a(this, finderContact3 != null ? b32.d.h(finderContact3, null, false, 3, null) : null, false);
        String requestId = this.f118062p;
        String str = this.f118055f;
        FinderContact finderContact4 = (FinderContact) wl2Var.getCustom(0);
        String username = finderContact4 != null ? finderContact4.getUsername() : null;
        kotlin.jvm.internal.o.g(requestId, "requestId");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        String strR = wk5.i0.r(str, ",", " ", false);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(requestId);
        sb6.append(',');
        sb6.append(strR);
        sb6.append(",0,1,");
        if (username == null) {
            username = "";
        }
        sb6.append(username);
        sb6.append(',');
        sb6.append(i16);
        sb6.append(",2");
        String string = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSearchReportLogic", "report18690 %s", string);
        ql3.f.INSTANCE.kvStat(18690, string);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        if (jzVar != null) {
            fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
            al2 al2VarJ3 = jzVar.J3();
            FinderContact finderContact5 = (FinderContact) wl2Var.getCustom(0);
            f3Var.ya(6, 0L, al2VarJ3, 1, finderContact5 != null ? finderContact5.getUsername() : null);
        }
    }

    public final void P6(boolean z16) {
        if (x8.K0(this.f118062p)) {
            return;
        }
        HashMap map = this.f118069w;
        if (!map.isEmpty()) {
            fk2.k3.f230412a.a(this.f118062p, this.f118055f, 0, map, 2);
            if (z16) {
                map.clear();
            }
        }
    }

    public final void Q6(String str) {
        P6(true);
        this.f118055f = str;
        this.f118056g = 0;
        this.f118057h = 0;
        this.f118058i = null;
        if (this.f118063q == 4) {
            this.f118060n.clear();
        } else {
            this.f118059m.clear();
        }
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        this.f118062p = string;
        zo.p0 p0Var = this.E;
        if (p0Var != null) {
            p0Var.e();
        }
        zo.p0 p0Var2 = new zo.p0(str, this.f118056g, this.f118062p, this.f118058i, this.f118063q, null, null, null, null, null, false, 0, 4064, null);
        this.E = p0Var2;
        ah0.v.S(p0Var2.j(), new m(this)).m(this);
        View view = this.C;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI", "startSearch", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI", "startSearch", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = this.B;
        if (textView == null) {
            kotlin.jvm.internal.o.o("noResultView");
            throw null;
        }
        textView.setVisibility(8);
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f118072z;
        if (refreshLoadMoreLayout == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout.setVisibility(8);
        RecyclerView recyclerView = this.A;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI", "startSearch", "(Ljava/lang/String;)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI", "startSearch", "(Ljava/lang/String;)V", "Undefined", "scrollToPosition", "(I)V");
        View view2 = this.f118070x;
        if (view2 != null) {
            view2.setBackground(getContext().getResources().getDrawable(R.color.f35330a));
        } else {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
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

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.f34573p, R.anim.f34573p);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.afh;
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
        FTSSearchView fTSSearchView = this.f118054e;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView.getFtsEditText().m();
        showVKB();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        fixStatusbar(true);
        super.onCreate(bundle);
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(getResources().getColor(R.color.a9e));
        FTSSearchView fTSSearchView = new FTSSearchView((Context) this, false);
        this.f118054e = fTSSearchView;
        fTSSearchView.setSearchViewListener(this);
        FTSSearchView fTSSearchView2 = this.f118054e;
        if (fTSSearchView2 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView2.getFtsEditText().setHint(getString(R.string.f46521y8));
        FTSSearchView fTSSearchView3 = this.f118054e;
        if (fTSSearchView3 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView3.getFtsEditText().setFtsEditTextListener(this);
        FTSSearchView fTSSearchView4 = this.f118054e;
        if (fTSSearchView4 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView4.getFtsEditText().setCanDeleteTag(false);
        FTSSearchView fTSSearchView5 = this.f118054e;
        if (fTSSearchView5 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView5.getFtsEditText().g();
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        kotlin.jvm.internal.o.d(supportActionBar);
        FTSSearchView fTSSearchView6 = this.f118054e;
        if (fTSSearchView6 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        supportActionBar.y(fTSSearchView6);
        this.f118063q = getIntent().getIntExtra("request_type", 3);
        this.f118065s = getIntent().getBooleanExtra("from_at_contact", false);
        this.f118064r = getIntent().getBooleanExtra("need_history", false);
        this.f118066t = getIntent().getBooleanExtra("key_need_hide_top_padding", false);
        this.f118067u = getIntent().getLongExtra("key_finder_object_id", 0L);
        this.f118068v = getIntent().getIntExtra("key_remind_finder_half_screen_source", 0);
        ox0 ox0Var = k4.f118309c;
        if (ox0Var != null) {
            k4.f118309c = null;
            String string = ox0Var.getString(6);
            if (string == null) {
                string = "";
            }
            this.f118062p = string;
            String string2 = ox0Var.getString(0);
            this.f118055f = string2 != null ? string2 : "";
            this.f118056g = ox0Var.getInteger(1);
            this.f118057h = ox0Var.getInteger(2);
            this.f118058i = ox0Var.getByteString(4);
            this.f118061o = ox0Var.getInteger(5);
            LinkedList list = ox0Var.getList(7);
            kotlin.jvm.internal.o.f(list, "getContactList(...)");
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Boolean.valueOf(this.f118059m.add((wl2) it.next())));
            }
        } else {
            String string3 = UUID.randomUUID().toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            this.f118062p = string3;
            this.f118055f = "";
            FTSSearchView fTSSearchView7 = this.f118054e;
            if (fTSSearchView7 == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            fTSSearchView7.getFtsEditText().m();
            FTSSearchView fTSSearchView8 = this.f118054e;
            if (fTSSearchView8 == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            fTSSearchView8.getFtsEditText().s();
        }
        if (this.f118064r) {
            View viewFindViewById = getContext().findViewById(R.id.h0r);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI", "initData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI", "initData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.D = new j4(this, new g(this));
        } else {
            View viewFindViewById2 = getContext().findViewById(R.id.h0r);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI", "initData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI", "initData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (this.f118065s) {
            setResult(0, getIntent());
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderContactSearchIncludeFollowUI", "fromAtContact:%s", Boolean.valueOf(this.f118065s));
        View viewFindViewById3 = getContext().findViewById(R.id.m7g);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f118070x = viewFindViewById3;
        View viewFindViewById4 = getContext().findViewById(R.id.j8y);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f118071y = (CoordinatorLayout) viewFindViewById4;
        View viewFindViewById5 = getContext().findViewById(R.id.m6e);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) viewFindViewById5;
        this.f118072z = refreshLoadMoreLayout;
        this.A = refreshLoadMoreLayout.getRecyclerView();
        View viewFindViewById6 = getContext().findViewById(R.id.kcj);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.B = (TextView) viewFindViewById6;
        View viewFindViewById7 = getContext().findViewById(R.id.im7);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.C = viewFindViewById7;
        if (this.f118066t) {
            View view = this.f118070x;
            if (view == null) {
                kotlin.jvm.internal.o.o("rootView");
                throw null;
            }
            view.setPadding(0, 0, 0, 0);
        }
        FinderLinearLayoutManager finderLinearLayoutManager = new FinderLinearLayoutManager(this);
        RecyclerView recyclerView = this.A;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView.setLayoutManager(finderLinearLayoutManager);
        RecyclerView recyclerView2 = this.A;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView2.setAdapter(new b(this, 0, 1, null));
        RecyclerView recyclerView3 = this.A;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView3.setHasFixedSize(true);
        RecyclerView recyclerView4 = this.A;
        if (recyclerView4 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView4.setItemViewCacheSize(5);
        RecyclerView recyclerView5 = this.A;
        if (recyclerView5 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView5.setOnTouchListener(new d(this));
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f118072z;
        if (refreshLoadMoreLayout2 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout2.setEnablePullDownHeader(false);
        RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.f118072z;
        if (refreshLoadMoreLayout3 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        View viewInflate = ad.b(getContext()).inflate(R.layout.bs5, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        refreshLoadMoreLayout3.setLoadMoreFooter(viewInflate);
        RefreshLoadMoreLayout refreshLoadMoreLayout4 = this.f118072z;
        if (refreshLoadMoreLayout4 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout4.setActionCallback(new f(this));
        String str = this.f118055f;
        if (str != null) {
            FTSSearchView fTSSearchView9 = this.f118054e;
            if (fTSSearchView9 == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            fTSSearchView9.getFtsEditText().n(str, null);
        }
        RecyclerView recyclerView6 = this.A;
        if (recyclerView6 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        androidx.recyclerview.widget.c2 adapter = recyclerView6.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        RecyclerView recyclerView7 = this.A;
        if (recyclerView7 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        int i16 = this.f118061o;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Integer.valueOf(i16));
        Collections.reverse(arrayList4);
        ie0.a.d(recyclerView7, arrayList4.toArray(), "com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI", "initContentView", "()V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView7.Z0(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(recyclerView7, "com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI", "initContentView", "()V", "Undefined", "scrollToPosition", "(I)V");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        j4 j4Var = this.D;
        if (j4Var != null) {
            j4Var.a();
        }
        P6(true);
        super.onDestroy();
    }

    @Override // q35.l
    public void p2(String str, String str2, List list, q35.n nVar) {
        String string;
        if (str == null || (string = wk5.n0.q0(str).toString()) == null) {
            string = "";
        }
        if (x8.K0(string)) {
            View view = this.C;
            if (view == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/search/FinderContactSearchIncludeFollowUI", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = this.B;
            if (textView == null) {
                kotlin.jvm.internal.o.o("noResultView");
                throw null;
            }
            textView.setVisibility(8);
            RefreshLoadMoreLayout refreshLoadMoreLayout = this.f118072z;
            if (refreshLoadMoreLayout == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout.setVisibility(8);
        } else {
            M6();
        }
        j4 j4Var = this.D;
        if (j4Var != null) {
            j4Var.b(string);
        }
    }
}
