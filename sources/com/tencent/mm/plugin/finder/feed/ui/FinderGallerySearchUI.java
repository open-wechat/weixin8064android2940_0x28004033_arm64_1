package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.search.FTSEditTextView;
import com.tencent.mm.ui.search.FTSSearchView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import org.json.JSONException;
import wq4.dm2;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderGallerySearchUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lq35/v;", "Lq35/m;", "Landroid/view/View;", "view", "Loh5/f0;", "onClickBackBtn", "onClickCancelBtn", "onClickClearTextBtn", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderGallerySearchUI extends MMFinderUI implements q35.v, q35.m {
    public boolean A;
    public RefreshLoadMoreLayout B;
    public RecyclerView C;
    public TextView D;
    public View E;
    public com.tencent.mm.plugin.finder.search.j4 F;
    public com.tencent.mm.plugin.finder.search.t4 G;
    public zo.p0 K;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.gallery.d f103442r;

    /* renamed from: s, reason: collision with root package name */
    public FTSSearchView f103443s;

    /* renamed from: u, reason: collision with root package name */
    public int f103445u;

    /* renamed from: v, reason: collision with root package name */
    public int f103446v;

    /* renamed from: w, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f103447w;

    /* renamed from: q, reason: collision with root package name */
    public final String f103441q = "Finder.FinderGallerySearchUI";

    /* renamed from: t, reason: collision with root package name */
    public String f103444t = "";

    /* renamed from: x, reason: collision with root package name */
    public final ArrayList f103448x = new ArrayList();

    /* renamed from: y, reason: collision with root package name */
    public String f103449y = "";

    /* renamed from: z, reason: collision with root package name */
    public int f103450z = 1;
    public final oh5.g H = oh5.h.a(new v3(this));
    public final oh5.g I = oh5.h.a(new u3(this));

    /* renamed from: J, reason: collision with root package name */
    public final int f103440J = 10000;

    /* JADX WARN: Removed duplicated region for block: B:23:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void V6(com.tencent.mm.plugin.finder.feed.ui.FinderGallerySearchUI r21, java.lang.String r22, com.tencent.mm.protobuf.g r23, int r24, java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.FinderGallerySearchUI.V6(com.tencent.mm.plugin.finder.feed.ui.FinderGallerySearchUI, java.lang.String, com.tencent.mm.protobuf.g, int, java.lang.Object):void");
    }

    @Override // q35.m
    public boolean G0() {
        String string;
        hideVKB();
        FTSSearchView fTSSearchView = this.f103443s;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        String totalQuery = fTSSearchView.getFtsEditText().getTotalQuery();
        if (totalQuery == null || (string = wk5.n0.q0(totalQuery).toString()) == null) {
            string = "";
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            return true;
        }
        this.f103450z = 1;
        V6(this, string, null, 2, null);
        com.tencent.mm.plugin.finder.search.j4 j4Var = this.F;
        if (j4Var == null) {
            kotlin.jvm.internal.o.o("historyLogic");
            throw null;
        }
        j4Var.c(string);
        com.tencent.mm.plugin.finder.search.t4 t4Var = this.G;
        if (t4Var == null) {
            kotlin.jvm.internal.o.o("searchSuggestionManager");
            throw null;
        }
        t4Var.b();
        ql3.f.INSTANCE.idkeyStat(1265L, 6L, 1L, false);
        return false;
    }

    @Override // q35.m
    public void R1(boolean z16) {
        if (z16) {
            String str = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya() + ",1";
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSearchReportLogic", "report19184 " + str, null);
            ql3.f.INSTANCE.kvStat(19184, str);
        }
    }

    public final com.tencent.mm.plugin.finder.gallery.d T6() {
        com.tencent.mm.plugin.finder.gallery.d dVar = this.f103442r;
        if (dVar != null) {
            return dVar;
        }
        kotlin.jvm.internal.o.o("galleryConfig");
        throw null;
    }

    public final void U6(int i16, int i17, dm2 dm2Var) {
        ArrayList arrayList = this.f103448x;
        int size = arrayList.size();
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        f0Var.f292775d = arrayList.size();
        boolean z16 = this.f103446v != 0;
        if (i16 == 0 && i17 == 0 && dm2Var != null) {
            ql3.f.INSTANCE.idkeyStat(1265L, 7L, 1L, false);
            LinkedList<FinderObject> list = dm2Var.getList(4);
            kotlin.jvm.internal.o.f(list, "getObjectList(...)");
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
            for (FinderObject finderObject : list) {
                kotlin.jvm.internal.o.d(finderObject);
                FinderItem finderItemA = FinderItem.Companion.a(finderObject, 16);
                com.tencent.mm.plugin.finder.search.k4.f118310d.put(Long.valueOf(finderItemA.getId()), finderItemA);
                arrayList.add(dl2.t.f214868a.p(finderItemA));
                arrayList2.add(oh5.f0.f319900a);
            }
            this.f103445u = dm2Var.getInteger(2);
            this.f103446v = dm2Var.getInteger(3);
            this.f103447w = dm2Var.getByteString(5);
            f0Var.f292775d = arrayList.size();
            com.tencent.mm.sdk.platformtools.m2.j(this.f103441q, "onSceneEnd " + dm2Var.getInteger(2) + ' ' + dm2Var.getInteger(3) + ' ' + arrayList.size(), null);
        } else {
            ql3.f.INSTANCE.idkeyStat(1265L, 8L, 1L, false);
        }
        if (f0Var.f292775d == 0) {
            View view = this.E;
            if (view == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderGallerySearchUI", "onCgiBack", "(IILcom/tencent/mm/protocal/protobuf/FinderSearchResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderGallerySearchUI", "onCgiBack", "(IILcom/tencent/mm/protocal/protobuf/FinderSearchResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = this.D;
            if (textView == null) {
                kotlin.jvm.internal.o.o("noResultView");
                throw null;
            }
            textView.setVisibility(0);
            RefreshLoadMoreLayout refreshLoadMoreLayout = this.B;
            if (refreshLoadMoreLayout == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout.setVisibility(8);
        } else {
            View view2 = this.E;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderGallerySearchUI", "onCgiBack", "(IILcom/tencent/mm/protocal/protobuf/FinderSearchResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/ui/FinderGallerySearchUI", "onCgiBack", "(IILcom/tencent/mm/protocal/protobuf/FinderSearchResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView2 = this.D;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("noResultView");
                throw null;
            }
            textView2.setVisibility(8);
            RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.B;
            if (refreshLoadMoreLayout2 == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout2.setVisibility(0);
        }
        if (size == 0) {
            RecyclerView recyclerView = this.C;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        } else if (size < f0Var.f292775d) {
            RecyclerView recyclerView2 = this.C;
            if (recyclerView2 == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            androidx.recyclerview.widget.c2 adapter2 = recyclerView2.getAdapter();
            if (adapter2 != null) {
                adapter2.notifyItemRangeInserted(size, f0Var.f292775d - size);
            }
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.B;
        if (refreshLoadMoreLayout3 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout3.post(new e4(size, this, f0Var, z16));
    }

    @Override // q35.m
    public void X4(int i16, q35.w wVar) {
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ajl;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        T6().h(this, i16, i17, intent, com.tencent.mm.plugin.finder.gallery.c.f105522e);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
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
        FTSSearchView fTSSearchView = this.f103443s;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView.getFtsEditText().m();
        showVKB();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        this.f103442r = com.tencent.mm.plugin.finder.gallery.d.f105525b.a(getIntent());
        this.A = T6().d();
        FTSSearchView fTSSearchView = new FTSSearchView((Context) this, false);
        this.f103443s = fTSSearchView;
        fTSSearchView.setSearchViewListener(this);
        FTSSearchView fTSSearchView2 = this.f103443s;
        if (fTSSearchView2 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView2.getFtsEditText().setHint(getString(R.string.f46521y8));
        FTSSearchView fTSSearchView3 = this.f103443s;
        if (fTSSearchView3 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView3.getFtsEditText().setFtsEditTextListener(this);
        FTSSearchView fTSSearchView4 = this.f103443s;
        if (fTSSearchView4 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView4.getFtsEditText().setCanDeleteTag(false);
        FTSSearchView fTSSearchView5 = this.f103443s;
        if (fTSSearchView5 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView5.getFtsEditText().g();
        if (this.A) {
            FTSSearchView fTSSearchView6 = this.f103443s;
            if (fTSSearchView6 == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            View viewFindViewById = fTSSearchView6.findViewById(R.id.b5i);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderGallerySearchUI", "initSearchView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderGallerySearchUI", "initSearchView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            FTSSearchView fTSSearchView7 = this.f103443s;
            if (fTSSearchView7 == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            fTSSearchView7.getSearchContainer().setBackground(null);
            int color = getResources().getColor(R.color.f36082u5);
            FTSSearchView fTSSearchView8 = this.f103443s;
            if (fTSSearchView8 == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            fTSSearchView8.getFtsEditText().getEditText().setTextColor(color);
            FTSSearchView fTSSearchView9 = this.f103443s;
            if (fTSSearchView9 == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            fTSSearchView9.getSearchIcon().setIconColor(color);
            FTSSearchView fTSSearchView10 = this.f103443s;
            if (fTSSearchView10 == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            fTSSearchView10.getFtsEditText().getClearBtn().getDrawable().setColorFilter(color, PorterDuff.Mode.SRC_ATOP);
            FTSSearchView fTSSearchView11 = this.f103443s;
            if (fTSSearchView11 == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            fTSSearchView11.setBackgroundColor(getResources().getColor(R.color.f35990rk));
            setActionbarColor(getResources().getColor(R.color.f35990rk));
        }
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            FTSSearchView fTSSearchView12 = this.f103443s;
            if (fTSSearchView12 == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            supportActionBar.y(fTSSearchView12);
        }
        ((y32.o) ((oh5.n) this.I).getValue()).f429268f.setVisibility(8);
        FTSSearchView fTSSearchView13 = this.f103443s;
        if (fTSSearchView13 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        WeImageView weImageView = (WeImageView) fTSSearchView13.findViewById(R.id.aa8);
        if (weImageView != null) {
            weImageView.setVisibility(0);
            if (this.A) {
                weImageView.setIconColor(getResources().getColor(R.color.f36082u5));
            }
            weImageView.setOnClickListener(new b4(this));
        }
        com.tencent.mm.plugin.finder.search.k4.f118310d.clear();
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        this.f103449y = string;
        this.f103444t = "";
        FTSSearchView fTSSearchView14 = this.f103443s;
        if (fTSSearchView14 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView14.getFtsEditText().m();
        FTSSearchView fTSSearchView15 = this.f103443s;
        if (fTSSearchView15 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView15.getFtsEditText().s();
        this.F = new com.tencent.mm.plugin.finder.search.j4(this, this.A, false, new a4(this), null);
        FTSSearchView fTSSearchView16 = this.f103443s;
        if (fTSSearchView16 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        FTSEditTextView ftsEditText = fTSSearchView16.getFtsEditText();
        kotlin.jvm.internal.o.f(ftsEditText, "getFtsEditText(...)");
        com.tencent.mm.plugin.finder.search.t4 t4Var = new com.tencent.mm.plugin.finder.search.t4(this, ftsEditText, 0, 3, this.A, false, new c4(this));
        this.G = t4Var;
        t4Var.f118442n = new d4(this);
        View viewFindViewById2 = getContext().findViewById(R.id.m6e);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) viewFindViewById2;
        this.B = refreshLoadMoreLayout;
        this.C = refreshLoadMoreLayout.getRecyclerView();
        View viewFindViewById3 = getContext().findViewById(R.id.kcj);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.D = (TextView) viewFindViewById3;
        View viewFindViewById4 = getContext().findViewById(R.id.im7);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.E = viewFindViewById4;
        RecyclerView recyclerView = this.C;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        com.tencent.mm.plugin.finder.gallery.d dVarT6 = T6();
        int i16 = this.f103440J;
        recyclerView.setLayoutManager(dVarT6.f(this, i16));
        RecyclerView recyclerView2 = this.C;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView2.N(T6().e(i16));
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(T6().a(i16), this.f103448x, true);
        wxRecyclerAdapter.f20416o = new w3(this);
        wxRecyclerAdapter.E = new x3(this);
        RecyclerView recyclerView3 = this.C;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView3.setAdapter(wxRecyclerAdapter);
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.bs5, (ViewGroup) null);
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.B;
        if (refreshLoadMoreLayout2 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        kotlin.jvm.internal.o.d(viewInflate);
        refreshLoadMoreLayout2.setLoadMoreFooter(viewInflate);
        if (this.A) {
            TextView textView = this.D;
            if (textView == null) {
                kotlin.jvm.internal.o.o("noResultView");
                throw null;
            }
            textView.setTextColor(getResources().getColor(R.color.f36071tt));
            ((y32.p) ((oh5.n) this.H).getValue()).f429279b.setBackgroundColor(getResources().getColor(R.color.f35990rk));
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.ili);
            if (textView2 != null) {
                textView2.setTextColor(getResources().getColor(R.color.BW_100_Alpha_0_3));
            }
        } else {
            TextView textView3 = this.D;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("noResultView");
                throw null;
            }
            textView3.setTextColor(getResources().getColor(R.color.f36062tk));
        }
        RecyclerView recyclerView4 = this.C;
        if (recyclerView4 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView4.setOnTouchListener(new y3(this));
        RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.B;
        if (refreshLoadMoreLayout3 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout3.setEnablePullDownHeader(false);
        RefreshLoadMoreLayout refreshLoadMoreLayout4 = this.B;
        if (refreshLoadMoreLayout4 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout4.setActionCallback(new z3(this));
        String str = this.f103444t;
        if (str != null) {
            com.tencent.mm.plugin.finder.search.t4 t4Var2 = this.G;
            if (t4Var2 == null) {
                kotlin.jvm.internal.o.o("searchSuggestionManager");
                throw null;
            }
            t4Var2.f118440l = str;
            FTSSearchView fTSSearchView17 = this.f103443s;
            if (fTSSearchView17 != null) {
                fTSSearchView17.getFtsEditText().n(str, null);
            } else {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        com.tencent.mm.plugin.finder.search.k4 k4Var = com.tencent.mm.plugin.finder.search.k4.f118307a;
        com.tencent.mm.plugin.finder.search.k4.f118310d.clear();
        com.tencent.mm.plugin.finder.search.j4 j4Var = this.F;
        if (j4Var == null) {
            kotlin.jvm.internal.o.o("historyLogic");
            throw null;
        }
        j4Var.a();
        cl2.o.f24718a.c();
        hideVKB();
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException {
        super.onPause();
        if (this.G != null) {
            return;
        }
        kotlin.jvm.internal.o.o("searchSuggestionManager");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.G != null) {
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
        if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            View view = this.E;
            if (view == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderGallerySearchUI", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderGallerySearchUI", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = this.D;
            if (textView == null) {
                kotlin.jvm.internal.o.o("noResultView");
                throw null;
            }
            textView.setVisibility(8);
            RefreshLoadMoreLayout refreshLoadMoreLayout = this.B;
            if (refreshLoadMoreLayout == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout.setVisibility(8);
        }
        com.tencent.mm.plugin.finder.search.j4 j4Var = this.F;
        if (j4Var != null) {
            j4Var.b(string);
        } else {
            kotlin.jvm.internal.o.o("historyLogic");
            throw null;
        }
    }
}
