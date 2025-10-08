package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderFavTopicUpdateEvent;
import com.tencent.mm.plugin.finder.convert.wv;
import com.tencent.mm.plugin.finder.feed.flow.FlowLayoutManager;
import com.tencent.mm.plugin.finder.feed.model.FinderParcelTopicInfo;
import com.tencent.mm.plugin.finder.storage.wc0;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.plugin.finder.view.refreshloader.FinderLoaderMoreFooter;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.search.FTSSearchView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.thumbplayer.api.TPOptionalID;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.vr2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderInteractionSearchUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderInteractionSearchUI extends MMFinderUI {

    /* renamed from: t, reason: collision with root package name */
    public j6 f103501t;

    /* renamed from: u, reason: collision with root package name */
    public y6 f103502u;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f103498q = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    public int f103499r = 2;

    /* renamed from: s, reason: collision with root package name */
    public int f103500s = -1;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f103503v = oh5.h.a(new d6(this));

    /* renamed from: w, reason: collision with root package name */
    public boolean f103504w = true;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return getIntent().getIntExtra("KEY_SCENE", 2) == 2 ? TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS : TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.f34573p, R.anim.f34573p);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.akk;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        jz jzVar;
        h42.n nVarM3;
        super.onCreate(bundle);
        overridePendingTransition(R.anim.f34573p, R.anim.f34573p);
        this.f103499r = getIntent().getIntExtra("KEY_SCENE", 2);
        this.f103500s = getIntent().getIntExtra("KEY_MIX_SEARCH_TAB_TYPE", -1);
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("KEY_TOPIC_LIST");
        if (parcelableArrayListExtra == null) {
            parcelableArrayListExtra = new ArrayList();
        }
        ArrayList arrayList = this.f103498q;
        arrayList.clear();
        Iterator it = parcelableArrayListExtra.iterator();
        while (it.hasNext()) {
            vr2 vr2Var = ((FinderParcelTopicInfo) it.next()).f101671d;
            kotlin.jvm.internal.o.f(vr2Var, "getTopicInfo(...)");
            arrayList.add(new sf2.f5(vr2Var, 2));
        }
        j6 j6Var = new j6(this, arrayList, this.f103499r, this.f103500s);
        this.f103501t = j6Var;
        y32.s sVar = (y32.s) ((oh5.n) this.f103503v).getValue();
        kotlin.jvm.internal.o.f(sVar, "<get-uiBinding>(...)");
        y6 y6Var = new y6(this, j6Var, sVar, this.f103499r);
        this.f103502u = y6Var;
        final j6 j6Var2 = this.f103501t;
        if (j6Var2 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        j6Var2.f104433h = y6Var;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<FinderFavTopicUpdateEvent> iListener = new IListener<FinderFavTopicUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.ui.FinderInteractionSearchUIContract$Presenter$onAttach$1
            {
                this.__eventId = 169359783;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws JSONException {
                FinderFavTopicUpdateEvent event = (FinderFavTopicUpdateEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ArrayList arrayList2 = event.f51621g.f212791a;
                kotlin.jvm.internal.o.e(arrayList2, "null cannot be cast to non-null type java.util.ArrayList<com.tencent.mm.protocal.protobuf.FinderTopicInfo>{ kotlin.collections.TypeAliasesKt.ArrayList<com.tencent.mm.protocal.protobuf.FinderTopicInfo> }");
                j6 j6Var3 = j6Var2;
                j6Var3.f104430e.clear();
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    j6Var3.f104430e.add(new sf2.f5((vr2) it5.next(), 2));
                }
                y6 y6Var2 = j6Var3.f104433h;
                if (y6Var2 != null) {
                    ah0.v.V(new u6(y6Var2));
                    ArrayList arrayList3 = y6Var2.f104913e.f104430e;
                    JSONObject jSONObject = new JSONObject();
                    StringBuilder sb6 = new StringBuilder();
                    Iterator it6 = arrayList3.iterator();
                    while (true) {
                        if (!it6.hasNext()) {
                            break;
                        }
                        String string = ((sf2.f5) it6.next()).f355352d.getString(0);
                        if (string == null) {
                            string = "";
                        }
                        sb6.append(string);
                        sb6.append(";");
                    }
                    if (sb6.length() > 0) {
                        sb6.deleteCharAt(sb6.length() - 1);
                    }
                    jSONObject.put("tag", String.valueOf(sb6));
                    bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    fk2.f3 f3Var = (fk2.f3) mVarC;
                    String string2 = jSONObject.toString();
                    kotlin.jvm.internal.o.f(string2, "toString(...)");
                    MMFragmentActivity context = y6Var2.f104912d;
                    kotlin.jvm.internal.o.g(context, "context");
                    jz jzVar2 = (jz) d05.z.f207384a.a(context).a(jz.class);
                    fk2.f3.Ma(f3Var, 0, "fav_tag", string2, jzVar2 != null ? jzVar2.J3() : null, null, 16, null);
                }
                return true;
            }
        };
        j6Var2.f104442t = iListener;
        iListener.alive();
        y6 y6Var2 = this.f103502u;
        if (y6Var2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        MMFragmentActivity mMFragmentActivity = y6Var2.f104912d;
        FTSSearchView fTSSearchView = new FTSSearchView((Context) mMFragmentActivity, false);
        y6Var2.f104922q = fTSSearchView;
        fTSSearchView.setSearchViewListener(y6Var2);
        FTSSearchView fTSSearchView2 = y6Var2.f104922q;
        if (fTSSearchView2 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView2.getFtsEditText().setHint(mMFragmentActivity.getString(R.string.f47323d10));
        FTSSearchView fTSSearchView3 = y6Var2.f104922q;
        if (fTSSearchView3 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView3.getFtsEditText().setFtsEditTextListener(y6Var2);
        FTSSearchView fTSSearchView4 = y6Var2.f104922q;
        if (fTSSearchView4 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView4.getFtsEditText().setCanDeleteTag(true);
        FTSSearchView fTSSearchView5 = y6Var2.f104922q;
        if (fTSSearchView5 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView5.getFtsEditText().m();
        FTSSearchView fTSSearchView6 = y6Var2.f104922q;
        if (fTSSearchView6 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView6.getFtsEditText().s();
        FTSSearchView fTSSearchView7 = y6Var2.f104922q;
        if (fTSSearchView7 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView7.getFtsEditText().g();
        FTSSearchView fTSSearchView8 = y6Var2.f104922q;
        if (fTSSearchView8 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        TextView textView = (TextView) fTSSearchView8.getFtsEditText().getTagPanel().findViewById(R.id.nvv);
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.rightMargin = mMFragmentActivity.getResources().getDimensionPixelOffset(R.dimen.f36550dv);
        textView.setLayoutParams(marginLayoutParams);
        androidx.appcompat.app.b supportActionBar = mMFragmentActivity.getSupportActionBar();
        kotlin.jvm.internal.o.d(supportActionBar);
        FTSSearchView fTSSearchView9 = y6Var2.f104922q;
        if (fTSSearchView9 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        supportActionBar.y(fTSSearchView9);
        oh5.g gVar = y6Var2.f104916h;
        ((WxRecyclerView) ((oh5.n) gVar).getValue()).N(new e6(mMFragmentActivity, 0, 2, null));
        ((WxRecyclerView) ((oh5.n) gVar).getValue()).setLayoutManager(new FlowLayoutManager());
        c75.s sVar2 = new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.ui.FinderInteractionSearchUIContract$ViewCallback$buildTopicItemConverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return type != 1 ? type != 2 ? new com.tencent.mm.plugin.finder.convert.l2() : new com.tencent.mm.plugin.finder.convert.m2() : new wv();
            }
        };
        j6 j6Var3 = y6Var2.f104913e;
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(sVar2, j6Var3.f104430e, false);
        wxRecyclerAdapter.f20416o = new q6(y6Var2);
        ((WxRecyclerView) ((oh5.n) gVar).getValue()).setAdapter(wxRecyclerAdapter);
        if (y6Var2.f()) {
            y6Var2.e().setVisibility(0);
        } else {
            y6Var2.e().setVisibility(8);
        }
        RecyclerView recyclerView = y6Var2.getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new FinderStaggeredGridLayoutManager(2, 1));
        }
        y6Var2.f104923r = new m6(y6Var2, y6Var2.f104924s.b(null), j6Var3.f104440r);
        RecyclerView recyclerView2 = y6Var2.getRecyclerView();
        if (recyclerView2 != null) {
            recyclerView2.N(new wc0());
        }
        WxRecyclerAdapter wxRecyclerAdapter2 = y6Var2.f104923r;
        if (wxRecyclerAdapter2 == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter2.f20416o = new n6(y6Var2);
        RecyclerView recyclerView3 = y6Var2.getRecyclerView();
        if (recyclerView3 != null) {
            WxRecyclerAdapter wxRecyclerAdapter3 = y6Var2.f104923r;
            if (wxRecyclerAdapter3 == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            recyclerView3.setAdapter(wxRecyclerAdapter3);
        }
        RecyclerView recyclerView4 = y6Var2.getRecyclerView();
        if (recyclerView4 != null) {
            s65.a1.g(recyclerView4, new o6(y6Var2));
        }
        FinderLoaderMoreFooter finderLoaderMoreFooter = new FinderLoaderMoreFooter(mMFragmentActivity, null);
        finderLoaderMoreFooter.j(R.layout.bs5);
        y6Var2.a().D(finderLoaderMoreFooter);
        y6Var2.a().setOnSimpleAction(new p6(y6Var2));
        RecyclerView recyclerView5 = y6Var2.getRecyclerView();
        if (recyclerView5 == null || (jzVar = (jz) d05.z.f207384a.a(mMFragmentActivity).a(jz.class)) == null || (nVarM3 = jzVar.M3(-1)) == null) {
            return;
        }
        nVarM3.d(recyclerView5);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        j6 j6Var = this.f103501t;
        if (j6Var != null) {
            j6Var.onDetach();
        } else {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f103504w) {
            this.f103504w = false;
        } else {
            hideVKB();
        }
    }
}
