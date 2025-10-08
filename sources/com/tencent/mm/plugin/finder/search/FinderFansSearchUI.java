package com.tencent.mm.plugin.finder.search;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.search.FTSSearchView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import org.json.JSONException;
import pp2.xa;
import wq4.al2;
import wq4.gx0;
import wq4.k92;
import wq4.ns0;
import wq4.pl2;

@tw4.a(7)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\b\u0012\u0004\u0012\u00020\u00060\u0005:\u0002\u000f\u0010B\u0007\u00a2\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\u000b\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\f\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/finder/search/FinderFansSearchUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lq35/v;", "Lq35/m;", "Lcom/tencent/mm/modelbase/u0;", "Lpp2/xa;", "Lwq4/k92;", "Landroid/view/View;", "view", "Loh5/f0;", "onClickBackBtn", "onClickCancelBtn", "onClickClearTextBtn", "<init>", "()V", "com/tencent/mm/plugin/finder/search/f0", "com/tencent/mm/plugin/finder/search/i0", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFansSearchUI extends MMFinderUI implements q35.v, q35.m, com.tencent.mm.modelbase.u0, xa {
    public static final /* synthetic */ int I = 0;
    public TextView A;
    public View B;
    public g32.a5 C;
    public com.tencent.mm.plugin.finder.view.w2 D;
    public final boolean G;
    public zo.m H;

    /* renamed from: q, reason: collision with root package name */
    public FTSSearchView f118085q;

    /* renamed from: s, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f118087s;

    /* renamed from: t, reason: collision with root package name */
    public int f118088t;

    /* renamed from: v, reason: collision with root package name */
    public i0 f118090v;

    /* renamed from: w, reason: collision with root package name */
    public View f118091w;

    /* renamed from: x, reason: collision with root package name */
    public CoordinatorLayout f118092x;

    /* renamed from: y, reason: collision with root package name */
    public RefreshLoadMoreLayout f118093y;

    /* renamed from: z, reason: collision with root package name */
    public RecyclerView f118094z;

    /* renamed from: r, reason: collision with root package name */
    public String f118086r = "";

    /* renamed from: u, reason: collision with root package name */
    public final ArrayList f118089u = new ArrayList();
    public String E = "";
    public String F = "";

    public FinderFansSearchUI() {
        ((ap.i) bv4.n0.c(ap.i.class)).getClass();
        a20 a20Var = a20.f118939a;
        this.G = ((Boolean) ((o32.g) ((oh5.n) a20.Ec).getValue()).p()).booleanValue();
    }

    @Override // q35.m
    public boolean G0() {
        hideVKB();
        return U6();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 75;
    }

    @Override // q35.m
    public void R1(boolean z16) {
    }

    public final void T6(pl2 pl2Var) {
        ArrayList arrayList;
        LinkedList list = pl2Var.getList(3);
        kotlin.jvm.internal.o.f(list, "getFansContactList(...)");
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList = this.f118089u;
            if (!zHasNext) {
                break;
            } else {
                arrayList2.add(Boolean.valueOf(arrayList.add((gx0) it.next())));
            }
        }
        this.f118088t = pl2Var.getInteger(1);
        this.f118087s = pl2Var.getByteString(2);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFansSearchUI", "onSceneEnd " + pl2Var.getInteger(1) + ' ' + arrayList.size(), null);
        String str = this.f118086r;
        int i16 = pl2Var.getList(3).isEmpty() ? 1 : 2;
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        String str2 = this.F;
        String str3 = this.E;
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        f3Var.ic(1, str2, str3, str, 2, 1, 2, i16, 0, jzVar != null ? jzVar.J3() : null);
    }

    public final boolean U6() {
        String string;
        FTSSearchView fTSSearchView = this.f118085q;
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
        this.f118086r = string;
        this.f118088t = 0;
        this.f118087s = null;
        this.f118089u.clear();
        String string2 = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        this.E = string2;
        if (this.G) {
            zo.m mVar = this.H;
            if (mVar != null) {
                mVar.e();
            }
            bv4.m mVarC = bv4.n0.c(ap.i.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            com.tencent.mm.protobuf.g gVar = this.f118087s;
            AppCompatActivity context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            al2 al2VarD = np2.c.d(context);
            r0 r0Var = new r0(this);
            t0 t0Var = new t0(this);
            zo.m mVar2 = new zo.m(string, gVar, al2VarD);
            mVar2.j().i(new ap.r(r0Var, t0Var));
            this.H = mVar2;
        } else {
            g32.a5 a5Var = this.C;
            if (a5Var != null) {
                rg0.j1.d().d(a5Var);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f118087s;
            AppCompatActivity context2 = getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            this.C = new g32.a5(string, gVar2, np2.c.d(context2));
            rg0.j1.d().g(this.C);
            rg0.j1.d().a(6665, this);
        }
        View view = this.B;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderFansSearchUI", "startSearch", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/search/FinderFansSearchUI", "startSearch", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = this.A;
        if (textView == null) {
            kotlin.jvm.internal.o.o("noResultView");
            throw null;
        }
        textView.setVisibility(8);
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f118093y;
        if (refreshLoadMoreLayout == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout.setVisibility(8);
        RecyclerView recyclerView = this.f118094z;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/FinderFansSearchUI", "startSearch", "(Ljava/lang/String;)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/search/FinderFansSearchUI", "startSearch", "(Ljava/lang/String;)V", "Undefined", "scrollToPosition", "(I)V");
        View view2 = this.f118091w;
        if (view2 != null) {
            view2.setBackground(getContext().getResources().getDrawable(R.color.f35330a));
            return false;
        }
        kotlin.jvm.internal.o.o("rootView");
        throw null;
    }

    public final void V6() {
        RecyclerView recyclerView = this.f118094z;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : this.f118089u.size();
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f118093y;
        if (refreshLoadMoreLayout == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout.N(0);
        if (itemCount == 0) {
            View view = this.B;
            if (view == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderFansSearchUI", "refreshUIStateOnCgiBack", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/search/FinderFansSearchUI", "refreshUIStateOnCgiBack", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = this.A;
            if (textView == null) {
                kotlin.jvm.internal.o.o("noResultView");
                throw null;
            }
            textView.setVisibility(0);
            RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f118093y;
            if (refreshLoadMoreLayout2 == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout2.setVisibility(8);
        } else {
            View view2 = this.B;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/FinderFansSearchUI", "refreshUIStateOnCgiBack", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/search/FinderFansSearchUI", "refreshUIStateOnCgiBack", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView2 = this.A;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("noResultView");
                throw null;
            }
            textView2.setVisibility(8);
            RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.f118093y;
            if (refreshLoadMoreLayout3 == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout3.setVisibility(0);
            CoordinatorLayout coordinatorLayout = this.f118092x;
            if (coordinatorLayout == null) {
                kotlin.jvm.internal.o.o("mainContainer");
                throw null;
            }
            coordinatorLayout.setVisibility(0);
        }
        RecyclerView recyclerView2 = this.f118094z;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        androidx.recyclerview.widget.c2 adapter2 = recyclerView2.getAdapter();
        if (adapter2 != null) {
            adapter2.notifyDataSetChanged();
        }
    }

    @Override // q35.m
    public void X4(int i16, q35.w wVar) {
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMFragmentActivity
    public boolean enableActivityAnimation() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.f34573p, R.anim.f34573p);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.agv;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        k92 req = (k92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        ah0.v.V(new p0(ret, this, req));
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
        FTSSearchView fTSSearchView = this.f118085q;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView.getFtsEditText().m();
        showVKB();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        fixStatusbar(true);
        super.onCreate(bundle);
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(getResources().getColor(R.color.a9e));
        FTSSearchView fTSSearchView = new FTSSearchView((Context) this, false);
        this.f118085q = fTSSearchView;
        fTSSearchView.setSearchViewListener(this);
        FTSSearchView fTSSearchView2 = this.f118085q;
        if (fTSSearchView2 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView2.getFtsEditText().setHint(getString(R.string.y_));
        FTSSearchView fTSSearchView3 = this.f118085q;
        if (fTSSearchView3 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView3.getFtsEditText().setFtsEditTextListener(this);
        FTSSearchView fTSSearchView4 = this.f118085q;
        if (fTSSearchView4 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView4.getFtsEditText().setCanDeleteTag(false);
        FTSSearchView fTSSearchView5 = this.f118085q;
        if (fTSSearchView5 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView5.getFtsEditText().g();
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        kotlin.jvm.internal.o.d(supportActionBar);
        FTSSearchView fTSSearchView6 = this.f118085q;
        if (fTSSearchView6 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        supportActionBar.y(fTSSearchView6);
        this.f118086r = "";
        FTSSearchView fTSSearchView7 = this.f118085q;
        if (fTSSearchView7 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView7.getFtsEditText().m();
        FTSSearchView fTSSearchView8 = this.f118085q;
        if (fTSSearchView8 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView8.getFtsEditText().s();
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        this.F = string;
        this.f118090v = new i0(this);
        View viewFindViewById = findViewById(R.id.m7g);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f118091w = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.j8y);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f118092x = (CoordinatorLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.m6e);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) viewFindViewById3;
        this.f118093y = refreshLoadMoreLayout;
        this.f118094z = refreshLoadMoreLayout.getRecyclerView();
        View viewFindViewById4 = findViewById(R.id.kcj);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.A = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.im7);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.B = viewFindViewById5;
        FinderLinearLayoutManager finderLinearLayoutManager = new FinderLinearLayoutManager(this);
        RecyclerView recyclerView = this.f118094z;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView.setLayoutManager(finderLinearLayoutManager);
        RecyclerView recyclerView2 = this.f118094z;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        i0 i0Var = this.f118090v;
        if (i0Var == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        recyclerView2.setAdapter(i0Var);
        RecyclerView recyclerView3 = this.f118094z;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView3.setHasFixedSize(true);
        RecyclerView recyclerView4 = this.f118094z;
        if (recyclerView4 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView4.setItemViewCacheSize(5);
        RecyclerView recyclerView5 = this.f118094z;
        if (recyclerView5 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView5.setOnTouchListener(new j0(this));
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f118093y;
        if (refreshLoadMoreLayout2 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout2.setEnablePullDownHeader(false);
        RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.f118093y;
        if (refreshLoadMoreLayout3 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        View viewInflate = ad.b(getContext()).inflate(R.layout.bs5, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        refreshLoadMoreLayout3.setLoadMoreFooter(viewInflate);
        RefreshLoadMoreLayout refreshLoadMoreLayout4 = this.f118093y;
        if (refreshLoadMoreLayout4 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout4.setActionCallback(new o0(this));
        String str = this.f118086r;
        if (str != null) {
            FTSSearchView fTSSearchView9 = this.f118085q;
            if (fTSSearchView9 == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            fTSSearchView9.getFtsEditText().n(str, null);
        }
        RecyclerView recyclerView6 = this.f118094z;
        if (recyclerView6 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        androidx.recyclerview.widget.c2 adapter = recyclerView6.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        RecyclerView recyclerView7 = this.f118094z;
        if (recyclerView7 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView7, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderFansSearchUI", "initContentView", "()V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView7.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView7, "com/tencent/mm/plugin/finder/search/FinderFansSearchUI", "initContentView", "()V", "Undefined", "scrollToPosition", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public void onCreateBeforeSetContentView() {
        super.onCreateBeforeSetContentView();
        setTheme(R.style.f49916lx);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        if (this.G) {
            zo.m mVar = this.H;
            if (mVar != null) {
                mVar.e();
            }
        } else {
            rg0.j1.d().s(6665, this);
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        rg0.j1.d().s(6665, this);
        if (i16 == 0 && i17 == 0) {
            g32.a5 a5Var = this.C;
            pl2 pl2Var = a5Var != null ? a5Var.f235365m : null;
            kotlin.jvm.internal.o.e(pl2Var, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderSearchFansResponse");
            T6(pl2Var);
        }
        V6();
    }

    @Override // q35.l
    public void p2(String str, String str2, List list, q35.n nVar) {
        String string;
        if (str == null || (string = wk5.n0.q0(str).toString()) == null) {
            string = "";
        }
        if (!x8.K0(string)) {
            U6();
            return;
        }
        View view = this.B;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderFansSearchUI", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/search/FinderFansSearchUI", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = this.A;
        if (textView == null) {
            kotlin.jvm.internal.o.o("noResultView");
            throw null;
        }
        textView.setVisibility(8);
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f118093y;
        if (refreshLoadMoreLayout != null) {
            refreshLoadMoreLayout.setVisibility(8);
        } else {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
    }
}
