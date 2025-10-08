package com.tencent.mm.plugin.finder.member.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.b;
import androidx.recyclerview.widget.k2;
import c75.r;
import c75.s;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.plugin.finder.member.convert.l;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.search.FTSSearchView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import j42.k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import je0.c;
import kf2.e;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mf2.f0;
import mf2.g0;
import mf2.m0;
import org.chromium.base.BaseSwitches;
import q35.m;
import q35.n;
import q35.v;
import q35.w;
import tw4.a;
import wk5.n0;
import wq4.am2;
import wq4.k82;

@a(7)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00a2\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016R\"\u0010\u0010\u001a\u00020\u00048\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0014\u001a\u00020\u00048\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\"\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000f\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/mm/plugin/finder/member/ui/FinderMemberSearchUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lq35/v;", "Lq35/m;", "Landroid/view/View;", "view", "Loh5/f0;", "onClickBackBtn", "onClickCancelBtn", "onClickClearTextBtn", "t", "Landroid/view/View;", "getLoadingView", "()Landroid/view/View;", "setLoadingView", "(Landroid/view/View;)V", "loadingView", "u", "getNothingView", "setNothingView", "nothingView", BaseSwitches.V, "getRetryView", "setRetryView", "retryView", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderMemberSearchUI extends MMFinderUI implements v, m {
    public volatile g C;
    public int D;

    /* renamed from: q, reason: collision with root package name */
    public FinderRefreshLayout f114490q;

    /* renamed from: r, reason: collision with root package name */
    public WxRecyclerView f114491r;

    /* renamed from: s, reason: collision with root package name */
    public FrameLayout f114492s;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public View loadingView;

    /* renamed from: u, reason: collision with root package name and from kotlin metadata */
    public View nothingView;

    /* renamed from: v, reason: collision with root package name and from kotlin metadata */
    public View retryView;

    /* renamed from: w, reason: collision with root package name */
    public WxRecyclerAdapter f114496w;

    /* renamed from: y, reason: collision with root package name */
    public FTSSearchView f114498y;

    /* renamed from: z, reason: collision with root package name */
    public String f114499z;

    /* renamed from: x, reason: collision with root package name */
    public final ArrayList f114497x = new ArrayList();
    public String A = "";
    public String B = "";
    public final Runnable E = new m0(this);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object T6(com.tencent.mm.plugin.finder.member.ui.FinderMemberSearchUI r8, java.lang.String r9, kotlin.coroutines.Continuation r10) {
        /*
            r8.getClass()
            boolean r0 = r10 instanceof mf2.e0
            if (r0 == 0) goto L16
            r0 = r10
            mf2.e0 r0 = (mf2.e0) r0
            int r1 = r0.f304773f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f304773f = r1
            goto L1b
        L16:
            mf2.e0 r0 = new mf2.e0
            r0.<init>(r8, r10)
        L1b:
            r5 = r0
            java.lang.Object r10 = r5.f304771d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f304773f
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L5b
            goto L54
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.Result$Companion r10 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L5b
            if2.i r1 = new if2.i     // Catch: java.lang.Throwable -> L5b
            java.lang.String r10 = r8.f114499z     // Catch: java.lang.Throwable -> L5b
            kotlin.jvm.internal.o.d(r10)     // Catch: java.lang.Throwable -> L5b
            com.tencent.mm.protobuf.g r8 = r8.C     // Catch: java.lang.Throwable -> L5b
            r3 = 0
            r1.<init>(r3, r10, r9, r8)     // Catch: java.lang.Throwable -> L5b
            r8 = 0
            r4 = 0
            r6 = 3
            r7 = 0
            r5.f304773f = r2     // Catch: java.lang.Throwable -> L5b
            r2 = r8
            java.lang.Object r10 = ch0.h.a(r1, r2, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L5b
            if (r10 != r0) goto L54
            goto L67
        L54:
            wq4.am2 r10 = (wq4.am2) r10     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r8 = kotlin.Result.m311constructorimpl(r10)     // Catch: java.lang.Throwable -> L5b
            goto L66
        L5b:
            r8 = move-exception
            kotlin.Result$Companion r9 = kotlin.Result.INSTANCE
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
            java.lang.Object r8 = kotlin.Result.m311constructorimpl(r8)
        L66:
            r0 = r8
        L67:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.member.ui.FinderMemberSearchUI.T6(com.tencent.mm.plugin.finder.member.ui.FinderMemberSearchUI, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final List U6(FinderMemberSearchUI finderMemberSearchUI, am2 am2Var) {
        finderMemberSearchUI.getClass();
        LinkedList<k82> search_results = am2Var.f394897d;
        o.f(search_results, "search_results");
        ArrayList arrayList = new ArrayList();
        for (k82 k82Var : search_results) {
            o.d(k82Var);
            arrayList.add(new e(k82Var));
        }
        return arrayList;
    }

    @Override // q35.m
    public boolean G0() {
        hideVKB();
        return X6();
    }

    @Override // q35.m
    public void R1(boolean z16) {
    }

    public final WxRecyclerView V6() {
        WxRecyclerView wxRecyclerView = this.f114491r;
        if (wxRecyclerView != null) {
            return wxRecyclerView;
        }
        o.o("recyclerView");
        throw null;
    }

    public final FinderRefreshLayout W6() {
        FinderRefreshLayout finderRefreshLayout = this.f114490q;
        if (finderRefreshLayout != null) {
            return finderRefreshLayout;
        }
        o.o("rlLayout");
        throw null;
    }

    @Override // q35.m
    public void X4(int i16, w wVar) {
    }

    public final boolean X6() {
        if (Y6()) {
            return true;
        }
        FTSSearchView fTSSearchView = this.f114498y;
        if (fTSSearchView == null) {
            o.o("searchView");
            throw null;
        }
        Runnable runnable = this.E;
        fTSSearchView.removeCallbacks(runnable);
        FTSSearchView fTSSearchView2 = this.f114498y;
        if (fTSSearchView2 != null) {
            fTSSearchView2.postDelayed(runnable, 500L);
            return false;
        }
        o.o("searchView");
        throw null;
    }

    public final boolean Y6() {
        FTSSearchView fTSSearchView = this.f114498y;
        if (fTSSearchView != null) {
            String totalQuery = fTSSearchView.getFtsEditText().getTotalQuery();
            return x8.K0(totalQuery != null ? n0.q0(totalQuery).toString() : null);
        }
        o.o("searchView");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dts;
    }

    @Override // q35.v
    public void onClickBackBtn(View view) {
        hideVKB();
        FTSSearchView fTSSearchView = this.f114498y;
        if (fTSSearchView == null) {
            o.o("searchView");
            throw null;
        }
        fTSSearchView.removeCallbacks(this.E);
        finish();
    }

    public void onClickCancelBtn(View view) {
        hideVKB();
        FTSSearchView fTSSearchView = this.f114498y;
        if (fTSSearchView == null) {
            o.o("searchView");
            throw null;
        }
        fTSSearchView.removeCallbacks(this.E);
        finish();
    }

    @Override // q35.m
    public void onClickClearTextBtn(View view) {
        FTSSearchView fTSSearchView = this.f114498y;
        if (fTSSearchView == null) {
            o.o("searchView");
            throw null;
        }
        fTSSearchView.getFtsEditText().m();
        showVKB();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f114499z = getIntent().getStringExtra("key_author_finder_name");
        View viewFindViewById = findViewById(R.id.m6e);
        o.f(viewFindViewById, "findViewById(...)");
        this.f114490q = (FinderRefreshLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.lqa);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f114491r = (WxRecyclerView) viewFindViewById2;
        V6().setHasFixedSize(true);
        V6().setItemViewCacheSize(20);
        k2 itemAnimator = V6().getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.f7812f = 0L;
        }
        WxRecyclerView wxRecyclerViewV6 = V6();
        AppCompatActivity context = getContext();
        o.f(context, "getContext(...)");
        wxRecyclerViewV6.setLayoutManager(new FinderLinearLayoutManager(context));
        WxRecyclerView wxRecyclerViewV62 = V6();
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new s() { // from class: com.tencent.mm.plugin.finder.member.ui.FinderMemberSearchUI$getAdapter$1
            @Override // c75.s
            public r getItemConvert(int type) {
                if (type == e.class.getName().hashCode()) {
                    return new l();
                }
                k.a("Finder.FinderMemberSearchUI", type);
                return new l2();
            }
        }, this.f114497x, false);
        this.f114496w = wxRecyclerAdapter;
        wxRecyclerAdapter.f20416o = new f0(this);
        wxRecyclerViewV62.setAdapter(wxRecyclerAdapter);
        View viewFindViewById3 = findViewById(R.id.imf);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f114492s = (FrameLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.oai);
        o.f(viewFindViewById4, "findViewById(...)");
        setLoadingView(viewFindViewById4);
        View viewFindViewById5 = findViewById(R.id.oao);
        o.f(viewFindViewById5, "findViewById(...)");
        setNothingView(viewFindViewById5);
        View viewFindViewById6 = findViewById(R.id.oav);
        o.f(viewFindViewById6, "findViewById(...)");
        setRetryView(viewFindViewById6);
        FrameLayout frameLayout = this.f114492s;
        if (frameLayout == null) {
            o.o("loadingLayout");
            throw null;
        }
        frameLayout.setVisibility(8);
        View view = this.retryView;
        if (view == null) {
            o.o("retryView");
            throw null;
        }
        view.setOnClickListener(null);
        W6().setOnSimpleAction(new g0(this));
        FTSSearchView fTSSearchView = new FTSSearchView((Context) this, false);
        this.f114498y = fTSSearchView;
        fTSSearchView.setSearchViewListener(this);
        FTSSearchView fTSSearchView2 = this.f114498y;
        if (fTSSearchView2 == null) {
            o.o("searchView");
            throw null;
        }
        fTSSearchView2.getFtsEditText().setHint(getString(R.string.mqo));
        FTSSearchView fTSSearchView3 = this.f114498y;
        if (fTSSearchView3 == null) {
            o.o("searchView");
            throw null;
        }
        fTSSearchView3.getFtsEditText().setFtsEditTextListener(this);
        FTSSearchView fTSSearchView4 = this.f114498y;
        if (fTSSearchView4 == null) {
            o.o("searchView");
            throw null;
        }
        fTSSearchView4.getFtsEditText().setCanDeleteTag(false);
        FTSSearchView fTSSearchView5 = this.f114498y;
        if (fTSSearchView5 == null) {
            o.o("searchView");
            throw null;
        }
        fTSSearchView5.getFtsEditText().g();
        FTSSearchView fTSSearchView6 = this.f114498y;
        if (fTSSearchView6 == null) {
            o.o("searchView");
            throw null;
        }
        fTSSearchView6.getFtsEditText().getClearBtn();
        final FTSSearchView fTSSearchView7 = this.f114498y;
        if (fTSSearchView7 == null) {
            o.o("searchView");
            throw null;
        }
        View viewFindViewById7 = fTSSearchView7.findViewById(R.id.aa8);
        fTSSearchView7.f196619e = viewFindViewById7;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById7, arrayList.toArray(), "com/tencent/mm/ui/search/FTSSearchView", "initMemberSearch", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById7.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById7, "com/tencent/mm/ui/search/FTSSearchView", "initMemberSearch", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        fTSSearchView7.f196619e.setPadding(fTSSearchView7.getResources().getDimensionPixelSize(R.dimen.f36506cn), fTSSearchView7.f196619e.getPaddingTop(), fTSSearchView7.f196619e.getPaddingRight(), fTSSearchView7.f196619e.getPaddingBottom());
        fTSSearchView7.f196620f.getLayoutParams().height = fTSSearchView7.getResources().getDimensionPixelSize(R.dimen.f36528d9);
        fTSSearchView7.f196620f.setBackgroundResource(R.drawable.cva);
        fTSSearchView7.f196619e.setOnClickListener(new View.OnClickListener() { // from class: q35.o$$a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i16 = FTSSearchView.f196617q;
                FTSSearchView fTSSearchView8 = fTSSearchView7;
                fTSSearchView8.getClass();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(view2);
                Object[] array = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/ui/search/FTSSearchView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", fTSSearchView8, array);
                v vVar = fTSSearchView8.f196627p;
                if (vVar != null) {
                    vVar.onClickBackBtn(view2);
                }
                ie0.a.h(fTSSearchView8, "com/tencent/mm/ui/search/FTSSearchView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        setActionbarColor(getContext().getResources().getColor(R.color.f35332c));
        b supportActionBar = getSupportActionBar();
        o.d(supportActionBar);
        FTSSearchView fTSSearchView8 = this.f114498y;
        if (fTSSearchView8 != null) {
            supportActionBar.y(fTSSearchView8);
        } else {
            o.o("searchView");
            throw null;
        }
    }

    @Override // q35.l
    public void p2(String str, String str2, List list, n nVar) {
        String string;
        if (str == null || (string = n0.q0(str).toString()) == null) {
            string = "";
        }
        if (!x8.K0(string)) {
            X6();
            return;
        }
        View view = this.loadingView;
        if (view == null) {
            o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/member/ui/FinderMemberSearchUI", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/member/ui/FinderMemberSearchUI", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.nothingView;
        if (view2 == null) {
            o.o("nothingView");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/member/ui/FinderMemberSearchUI", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/member/ui/FinderMemberSearchUI", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        W6().setVisibility(8);
    }

    public final void setLoadingView(View view) {
        o.g(view, "<set-?>");
        this.loadingView = view;
    }

    public final void setNothingView(View view) {
        o.g(view, "<set-?>");
        this.nothingView = view;
    }

    public final void setRetryView(View view) {
        o.g(view, "<set-?>");
        this.retryView = view;
    }
}
