package com.tencent.mm.plugin.finder.search;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.search.FTSEditTextView;
import com.tencent.mm.ui.search.FTSSearchView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import nt0.kc;
import org.json.JSONException;
import pp2.qa;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\t\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\n\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\b\f\u0010\r\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/finder/search/FinderMixSearchUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lq35/v;", "Lq35/m;", "Lq35/k;", "Landroid/view/View;", "view", "Loh5/f0;", "onClickBackBtn", "onClickCancelBtn", "onClickClearTextBtn", "Lcom/tencent/mm/plugin/finder/search/FinderMixSearchPresenter;", "presenter", "Lcom/tencent/mm/plugin/finder/search/FinderMixSearchPresenter;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes2.dex */
public final class FinderMixSearchUI extends MMFinderUI implements q35.v, q35.m, q35.k {

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f118144x = 0;
    private FinderMixSearchPresenter presenter;

    /* renamed from: q, reason: collision with root package name */
    public FTSSearchView f118145q;

    /* renamed from: r, reason: collision with root package name */
    public s3 f118146r;

    /* renamed from: s, reason: collision with root package name */
    public j4 f118147s;

    /* renamed from: t, reason: collision with root package name */
    public t4 f118148t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f118149u;

    /* renamed from: v, reason: collision with root package name */
    public int f118150v;

    /* renamed from: w, reason: collision with root package name */
    public final i3 f118151w = new i3();

    @Override // q35.m
    public boolean G0() {
        U6();
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 23;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 3;
    }

    @Override // q35.m
    public void R1(boolean z16) {
        if (z16) {
            String str = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya() + ",1";
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSearchReportLogic", "report19184 " + str, null);
            ql3.f.INSTANCE.kvStat(19184, str);
        }
    }

    public final boolean U6() {
        String string;
        hideVKB();
        FTSSearchView fTSSearchView = this.f118145q;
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
        FinderMixSearchPresenter finderMixSearchPresenter = this.presenter;
        if (finderMixSearchPresenter == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        finderMixSearchPresenter.s(string, 1, false, null, this.f118150v);
        j4 j4Var = this.f118147s;
        if (j4Var == null) {
            kotlin.jvm.internal.o.o("historyLogic");
            throw null;
        }
        j4Var.c(string);
        j4 j4Var2 = this.f118147s;
        if (j4Var2 == null) {
            kotlin.jvm.internal.o.o("historyLogic");
            throw null;
        }
        j4Var2.f118294b.getCount();
        j4 j4Var3 = this.f118147s;
        if (j4Var3 == null) {
            kotlin.jvm.internal.o.o("historyLogic");
            throw null;
        }
        if (j4Var3.f118294b.getCount() > 1) {
            FTSSearchView fTSSearchView2 = this.f118145q;
            if (fTSSearchView2 == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            fTSSearchView2.setCancelBtnVisible(0);
        } else {
            FTSSearchView fTSSearchView3 = this.f118145q;
            if (fTSSearchView3 == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            fTSSearchView3.setCancelBtnVisible(8);
        }
        t4 t4Var = this.f118148t;
        if (t4Var != null) {
            t4Var.b();
            return true;
        }
        kotlin.jvm.internal.o.o("searchSuggestionManager");
        throw null;
    }

    @Override // q35.m
    public void X4(int i16, q35.w wVar) {
    }

    @Override // q35.k
    public boolean a4(View view) {
        U6();
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.f34573p, R.anim.f34573p);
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
        FTSSearchView fTSSearchView = this.f118145q;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView.getFtsEditText().m();
        showVKB();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a20 a20Var = a20.f118939a;
        this.f118149u = ((Number) ((o32.g) ((oh5.n) a20.f119227t3).getValue()).p()).intValue() == 1;
        this.f118150v = getIntent().getIntExtra("request_type", 0);
        String stringExtra = getIntent().getStringExtra("key_click_sub_tab_context_id");
        if (!TextUtils.isEmpty(stringExtra)) {
            ((jz) d05.z.f207384a.a(this).a(jz.class)).f126838r = stringExtra;
        }
        FTSSearchView fTSSearchView = this.f118150v == 13 ? new FTSSearchView((Context) this, false, true) : new FTSSearchView((Context) this, false);
        this.f118145q = fTSSearchView;
        fTSSearchView.setSearchViewListener(this);
        FTSSearchView fTSSearchView2 = this.f118145q;
        if (fTSSearchView2 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView2.getFtsEditText().setHint(getString(R.string.f46521y8));
        FTSSearchView fTSSearchView3 = this.f118145q;
        if (fTSSearchView3 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView3.getFtsEditText().setFtsEditTextListener(this);
        FTSSearchView fTSSearchView4 = this.f118145q;
        if (fTSSearchView4 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView4.getFtsEditText().setCanDeleteTag(false);
        FTSSearchView fTSSearchView5 = this.f118145q;
        if (fTSSearchView5 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView5.getFtsEditText().setActionSearchDoneListener(this);
        if (this.f118149u) {
            int i16 = this.f118150v == 13 ? R.color.f35353u : R.color.BW_93;
            FTSSearchView fTSSearchView6 = this.f118145q;
            if (fTSSearchView6 == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            View viewFindViewById = fTSSearchView6.findViewById(R.id.aa8);
            fTSSearchView6.f196619e = viewFindViewById;
            viewFindViewById.setOnClickListener(new q35.s(fTSSearchView6));
            View view = fTSSearchView6.f196619e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/search/FTSSearchView", "initHotSearch", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/search/FTSSearchView", "initHotSearch", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            fTSSearchView6.f196618d.setVisibility(8);
            fTSSearchView6.f196620f.setBackgroundColor(fTSSearchView6.getResources().getColor(i16));
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) fTSSearchView6.f196622h.getLayoutParams();
            layoutParams.width = -2;
            layoutParams.setMarginEnd((int) fTSSearchView6.getResources().getDimension(R.dimen.f36506cn));
            fTSSearchView6.f196622h.setLayoutParams(layoutParams);
        }
        FTSSearchView fTSSearchView7 = this.f118145q;
        if (fTSSearchView7 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView7.getFtsEditText().m();
        FTSSearchView fTSSearchView8 = this.f118145q;
        if (fTSSearchView8 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView8.getFtsEditText().s();
        FTSSearchView fTSSearchView9 = this.f118145q;
        if (fTSSearchView9 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView9.getFtsEditText().g();
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        kotlin.jvm.internal.o.d(supportActionBar);
        FTSSearchView fTSSearchView10 = this.f118145q;
        if (fTSSearchView10 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        supportActionBar.y(fTSSearchView10);
        this.f118147s = new j4(this, false, this.f118150v == 13, new e3(this), new f3());
        FinderMixSearchPresenter finderMixSearchPresenter = new FinderMixSearchPresenter(this, this.f118150v);
        this.presenter = finderMixSearchPresenter;
        s3 s3Var = new s3(this, finderMixSearchPresenter, this.f118150v);
        this.f118146r = s3Var;
        FinderMixSearchPresenter finderMixSearchPresenter2 = this.presenter;
        if (finderMixSearchPresenter2 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        finderMixSearchPresenter2.f118141v = s3Var;
        finderMixSearchPresenter2.f118142w.alive();
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        ok2.h hVar = (ok2.h) zVar.a(context).e(ok2.h.class);
        if (hVar != null) {
            FinderMixSearchPresenter finderMixSearchPresenter3 = this.presenter;
            if (finderMixSearchPresenter3 == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            hVar.f320347z = finderMixSearchPresenter3;
            if (this.f118146r == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
        }
        s3 s3Var2 = this.f118146r;
        if (s3Var2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        s3Var2.f118416q.setOnTouchListener(new g3(this));
        FTSSearchView fTSSearchView11 = this.f118145q;
        if (fTSSearchView11 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        FTSEditTextView ftsEditText = fTSSearchView11.getFtsEditText();
        kotlin.jvm.internal.o.f(ftsEditText, "getFtsEditText(...)");
        int i17 = this.f118150v;
        this.f118148t = new t4(this, ftsEditText, i17, 1, false, i17 == 13, new h3(this));
        if (this.f118150v == 13) {
            getController().q0(getContext().getResources().getColor(R.color.f35353u));
            setBackGroundColorResource(R.color.f35353u);
            p55.j bounceView = getBounceView();
            if (bounceView != null) {
                bounceView.setStart2EndBgColor(getContext().getResources().getColor(R.color.f35353u));
            }
            p55.j bounceView2 = getBounceView();
            if (bounceView2 != null) {
                bounceView2.setEnd2StartBgColor(getContext().getResources().getColor(R.color.f35353u));
            }
        }
        j4 j4Var = this.f118147s;
        if (j4Var == null) {
            kotlin.jvm.internal.o.o("historyLogic");
            throw null;
        }
        j4Var.f118293a.setVisibility(0);
        s3 s3Var3 = this.f118146r;
        if (s3Var3 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        i3 i3Var = this.f118151w;
        RecyclerView recyclerView = s3Var3.f118417r;
        if (recyclerView != null) {
            recyclerView.f(i3Var);
        }
        s3 s3Var4 = this.f118146r;
        if (s3Var4 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RecyclerView recyclerView2 = s3Var4.f118418s;
        if (recyclerView2 != null) {
            recyclerView2.f(i3Var);
        }
        if (!this.f118149u) {
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230313d = String.valueOf(kc.c());
            String string = UUID.randomUUID().toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
            String str = ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230313d;
            AppCompatActivity context2 = getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            jz jzVar = context2 instanceof MMFragmentActivity ? (jz) zVar.a(context2).a(jz.class) : null;
            f3Var.ic(1, str, string, "", 1, 1, 1, 0, 0, jzVar != null ? jzVar.J3() : null);
        }
        if (getIntent().getIntExtra("request_type", 0) == 13) {
            kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar.Rd(this, "FinderMixSearchUI_Live");
            ((kq1.a) aVar.Ld(this, qq1.c.FinderMixSearchUI_Live)).sd(this, qq1.a.FinderLive);
        } else {
            kq1.a aVar2 = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar2.Rd(this, "FinderMixSearchUI_Finder");
            ((kq1.a) aVar2.Ld(this, qq1.c.FinderMixSearchUI_Finder)).sd(this, qq1.a.Finder);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        j4 j4Var = this.f118147s;
        if (j4Var == null) {
            kotlin.jvm.internal.o.o("historyLogic");
            throw null;
        }
        j4Var.a();
        FinderMixSearchPresenter finderMixSearchPresenter = this.presenter;
        if (finderMixSearchPresenter == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        finderMixSearchPresenter.onDetach();
        hideVKB();
        s3 s3Var = this.f118146r;
        if (s3Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        i3 i3Var = this.f118151w;
        RecyclerView recyclerView = s3Var.f118417r;
        if (recyclerView != null) {
            recyclerView.U0(i3Var);
        }
        s3 s3Var2 = this.f118146r;
        if (s3Var2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RecyclerView recyclerView2 = s3Var2.f118418s;
        if (recyclerView2 != null) {
            recyclerView2.U0(i3Var);
        }
        if (!this.f118149u) {
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230313d = "";
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException {
        super.onPause();
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        yc2.u1 u1Var = yc2.u1.f434586f;
        yc2.m1 m1Var = yc2.m1.f434097d;
        qa.K3(qaVar, null, u1Var, "temp_4", yc2.w.f434644f, 0, 0L, 0, 112, null);
        if (this.f118148t != null) {
            return;
        }
        kotlin.jvm.internal.o.o("searchSuggestionManager");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        yc2.u1 u1Var = yc2.u1.f434586f;
        yc2.m1 m1Var = yc2.m1.f434097d;
        qa.K3(qaVar, null, u1Var, "temp_4", yc2.w.f434643e, 0, 0L, 0, 112, null);
        if (this.f118148t != null) {
            return;
        }
        kotlin.jvm.internal.o.o("searchSuggestionManager");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onSwipeBack() {
        super.onSwipeBack();
        hideVKB();
    }

    @Override // q35.l
    public void p2(String str, String str2, List list, q35.n nVar) {
        String string;
        if (str == null || (string = wk5.n0.q0(str).toString()) == null) {
            string = "";
        }
        j4 j4Var = this.f118147s;
        if (j4Var == null) {
            kotlin.jvm.internal.o.o("historyLogic");
            throw null;
        }
        j4Var.b(string);
        s3 s3Var = this.f118146r;
        if (s3Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        if (x8.K0(string)) {
            s3Var.f118412m.setVisibility(8);
            View view = s3Var.f118413n;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback", "onTextChange", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback", "onTextChange", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = s3Var.f118416q;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback", "onTextChange", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback", "onTextChange", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(h12.x1.class);
        set.add(ok2.h.class);
    }
}
