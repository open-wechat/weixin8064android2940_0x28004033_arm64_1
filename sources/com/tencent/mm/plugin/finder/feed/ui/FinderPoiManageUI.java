package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.regex.Pattern;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderPoiManageUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderPoiManageUI extends MMFinderUI {

    /* renamed from: t */
    public static final /* synthetic */ int f103710t = 0;

    /* renamed from: q */
    public final oh5.g f103711q = oh5.h.a(new zf(this));

    /* renamed from: r */
    public final oh5.g f103712r = oh5.h.a(new bg(this));

    /* renamed from: s */
    public final oh5.g f103713s = oh5.h.a(new ag(this));

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 126;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b58;
    }

    public final void handleIntent(Intent intent) {
        ArrayList<String> poiList = intent != null ? intent.getStringArrayListExtra("extra_poi_list") : null;
        if (poiList == null || poiList.isEmpty()) {
            return;
        }
        com.tencent.mm.plugin.finder.feed.fm fmVar = (com.tencent.mm.plugin.finder.feed.fm) ((oh5.n) this.f103711q).getValue();
        fmVar.getClass();
        kotlin.jvm.internal.o.g(poiList, "poiList");
        rg0.j1.d().g(new g32.z4(fmVar.f100886d, new LinkedList(poiList)));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setBackBtn(new xf(this));
        setMMTitle(getResources().getString(R.string.ett));
        hideActionbarLine();
        addTextOptionMenu(10001, getResources().getString(R.string.etu), getResources().getColor(R.color.BW_0_Alpha_0_9), new yf(this));
        com.tencent.mm.plugin.finder.feed.fm fmVar = (com.tencent.mm.plugin.finder.feed.fm) ((oh5.n) this.f103711q).getValue();
        oh5.g gVar = this.f103712r;
        com.tencent.mm.plugin.finder.feed.pm callback = (com.tencent.mm.plugin.finder.feed.pm) ((oh5.n) gVar).getValue();
        fmVar.getClass();
        kotlin.jvm.internal.o.g(callback, "callback");
        fmVar.f100888f = callback;
        rg0.j1.d().a(6850, fmVar);
        rg0.j1.d().a(6495, fmVar);
        rg0.j1.d().a(4078, fmVar);
        com.tencent.mm.plugin.finder.feed.pm pmVar = (com.tencent.mm.plugin.finder.feed.pm) ((oh5.n) gVar).getValue();
        FinderPoiManageUI finderPoiManageUI = pmVar.f102889d;
        View viewFindViewById = finderPoiManageUI.findViewById(R.id.m6e);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) viewFindViewById;
        pmVar.f102891f = refreshLoadMoreLayout;
        RecyclerView recyclerView = refreshLoadMoreLayout.getRecyclerView();
        recyclerView.setLayoutManager(new LinearLayoutManager(finderPoiManageUI));
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.FinderPoiManageUIContract$PoiManageViewCallback$initView$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == 1) {
                    return new com.tencent.mm.plugin.finder.convert.fq();
                }
                if (type == 2) {
                    return new com.tencent.mm.plugin.finder.convert.eq();
                }
                j42.k.a("Finder.FinderPoiManageUIContract", type);
                return new com.tencent.mm.plugin.finder.convert.l2();
            }
        }, pmVar.f102890e.f100890h, true);
        pmVar.f102893h = wxRecyclerAdapter;
        recyclerView.setAdapter(wxRecyclerAdapter);
        WxRecyclerAdapter wxRecyclerAdapter2 = pmVar.f102893h;
        if (wxRecyclerAdapter2 == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter2.f20416o = new com.tencent.mm.plugin.finder.feed.gm();
        wxRecyclerAdapter2.f20415n = new com.tencent.mm.plugin.finder.feed.hm(pmVar);
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = pmVar.f102891f;
        if (refreshLoadMoreLayout2 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout2.setActionCallback(new com.tencent.mm.plugin.finder.feed.km(pmVar));
        pmVar.f102892g = new o55.r(finderPoiManageUI);
        Pattern pattern = ah0.v.f3296a;
        ah0.v.I(e65.u.d(), new com.tencent.mm.plugin.finder.feed.mm(pmVar));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 12222 && i17 == -1) {
            handleIntent(intent);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        if (getIntent().hasExtra("extra_poi_list")) {
            handleIntent(getIntent());
        }
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderPoiManageUI)).sd(this, qq1.a.Finder);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        ((com.tencent.mm.plugin.finder.feed.fm) ((oh5.n) this.f103711q).getValue()).onDetach();
    }
}
