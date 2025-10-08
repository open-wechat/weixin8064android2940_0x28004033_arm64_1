package com.tencent.mm.plugin.finder.ui;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.b50;
import com.tencent.mm.plugin.finder.storage.g50;
import com.tencent.mm.plugin.finder.storage.id0;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.search.FTSSearchView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderBlockListSearchUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lq35/v;", "Lq35/m;", "Landroid/view/View;", "view", "Loh5/f0;", "onClickCancelBtn", "onClickBackBtn", "onClickClearTextBtn", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderBlockListSearchUI extends MMFinderUI implements q35.v, q35.m {

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f120827w = 0;

    /* renamed from: q, reason: collision with root package name */
    public FTSSearchView f120828q;

    /* renamed from: r, reason: collision with root package name */
    public WxRecyclerAdapter f120829r;

    /* renamed from: u, reason: collision with root package name */
    public id0 f120832u;

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f120830s = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public String f120831t = "";

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f120833v = oh5.h.a(new t1(this));

    @Override // q35.m
    public boolean G0() {
        String string;
        hideVKB();
        FTSSearchView fTSSearchView = this.f120828q;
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
        T6(string);
        return false;
    }

    @Override // q35.m
    public void R1(boolean z16) {
    }

    public final void T6(String str) {
        Cursor cursorU = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().U(null, str, this.f120831t, "", null);
        LinkedList linkedList = new LinkedList();
        while (cursorU.moveToNext()) {
            com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
            d3Var.convertFrom(cursorU);
            FinderContact finderContact = new FinderContact();
            finderContact.setUsername(d3Var.h1());
            linkedList.add(finderContact);
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            arrayList.add(new sf2.i0((FinderContact) it.next()));
        }
        ArrayList arrayList2 = this.f120830s;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        WxRecyclerAdapter wxRecyclerAdapter = this.f120829r;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyDataSetChanged();
        }
        ((y32.e) ((oh5.n) this.f120833v).getValue()).f429129b.setVisibility(0);
    }

    @Override // q35.m
    public void X4(int i16, q35.w wVar) {
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.aee;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        oh5.g gVar = this.f120833v;
        ((y32.e) ((oh5.n) gVar).getValue()).f429129b.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f120829r = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.ui.FinderBlockListSearchUI.initView.1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == sf2.i0.class.getName().hashCode()) {
                    return new com.tencent.mm.plugin.finder.convert.k();
                }
                kotlin.jvm.internal.o.d(null);
                throw new oh5.d();
            }
        }, this.f120830s, true);
        ((y32.e) ((oh5.n) gVar).getValue()).f429129b.setAdapter(this.f120829r);
        WxRecyclerAdapter wxRecyclerAdapter = this.f120829r;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.f20415n = new r1(this);
        }
        if (wxRecyclerAdapter == null) {
            return;
        }
        wxRecyclerAdapter.f20416o = new s1(this);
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
        FTSSearchView fTSSearchView = this.f120828q;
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
        FTSSearchView fTSSearchView = new FTSSearchView((Context) this, false);
        this.f120828q = fTSSearchView;
        fTSSearchView.setSearchViewListener(this);
        FTSSearchView fTSSearchView2 = this.f120828q;
        id0 b50Var = null;
        if (fTSSearchView2 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView2.getFtsEditText().setHint(getString(R.string.f46521y8));
        FTSSearchView fTSSearchView3 = this.f120828q;
        if (fTSSearchView3 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView3.getFtsEditText().setFtsEditTextListener(this);
        FTSSearchView fTSSearchView4 = this.f120828q;
        if (fTSSearchView4 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView4.getFtsEditText().setCanDeleteTag(false);
        FTSSearchView fTSSearchView5 = this.f120828q;
        if (fTSSearchView5 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView5.getFtsEditText().g();
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        kotlin.jvm.internal.o.d(supportActionBar);
        FTSSearchView fTSSearchView6 = this.f120828q;
        if (fTSSearchView6 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        supportActionBar.y(fTSSearchView6);
        FTSSearchView fTSSearchView7 = this.f120828q;
        if (fTSSearchView7 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView7.getFtsEditText().m();
        FTSSearchView fTSSearchView8 = this.f120828q;
        if (fTSSearchView8 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView8.getFtsEditText().s();
        initView();
        String stringExtra = getIntent().getStringExtra("BLOCK_LIST_SEARCH_TYPE");
        kotlin.jvm.internal.o.d(stringExtra);
        this.f120831t = stringExtra;
        if (kotlin.jvm.internal.o.b(stringExtra, "@finder.block.my.liked.android")) {
            b50Var = new g50();
        } else if (kotlin.jvm.internal.o.b(stringExtra, "@finder.block.his.liked.android")) {
            b50Var = new b50();
        }
        this.f120832u = b50Var;
        T6("");
    }

    @Override // q35.l
    public void p2(String str, String str2, List list, q35.n nVar) {
        String string;
        if (str == null || (string = wk5.n0.q0(str).toString()) == null) {
            string = "";
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            T6("");
        }
    }
}
