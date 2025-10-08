package com.tencent.mm.plugin.finder.activity.poi.ui;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import g32.b6;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import rg0.j1;
import wq4.kw5;
import wq4.pg2;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class FinderGroupBuyUI extends MMFinderUI implements com.tencent.mm.modelbase.u0 {

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f96102w = 0;

    /* renamed from: r, reason: collision with root package name */
    public pg2 f96104r;

    /* renamed from: t, reason: collision with root package name */
    public boolean f96106t;

    /* renamed from: u, reason: collision with root package name */
    public WxRecyclerView f96107u;

    /* renamed from: v, reason: collision with root package name */
    public WxRecyclerAdapter f96108v;

    /* renamed from: q, reason: collision with root package name */
    public final String f96103q = "Finder.FinderGroupBuyUI";

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f96105s = new ArrayList();

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return ITPEventID.RICH_MEDIA_SYNCHRONIZER_RESET;
    }

    public final void T6() {
        kw5 kw5Var;
        String string;
        m2.j(this.f96103q, "request", null);
        this.f96106t = true;
        kw5 kw5Var2 = new kw5();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_location");
        if (byteArrayExtra == null) {
            kw5Var = null;
        } else {
            try {
                kw5Var2.parseFrom(byteArrayExtra);
                kw5Var = kw5Var2;
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        String stringExtra = getIntent().getStringExtra("key_recommend_dishes_detail_by_pass");
        String str = stringExtra == null ? "" : stringExtra;
        if (kw5Var != null) {
            pg2 pg2Var = this.f96104r;
            j1.n().f345592b.g(new b6(kw5Var, str, (pg2Var == null || (string = pg2Var.getString(3)) == null) ? "" : string, 2, null, 0L, 48, null));
            j1.n().f345592b.a(12900, this);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.aq_;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.e2d);
        kq1.a aVar = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderGroupBuyUI);
        aVar.sd(this, qq1.a.Finder);
        aVar.xd(this, 2, 4, false);
        aVar.Rd(this, getClass().getSimpleName());
        aVar.Xd(this, q22.e.f332550a.a(this, getIntent()));
        setBackBtn(new i(this));
        m2.j(this.f96103q, "initViews", null);
        View viewFindViewById = findViewById(R.id.f40819dg3);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById2 = findViewById(R.id.lbi);
        if (viewFindViewById2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById3 = findViewById(R.id.m2g);
        if (viewFindViewById3 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById4 = findViewById(R.id.qw8);
        if (viewFindViewById4 != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        WxRecyclerView wxRecyclerView = (WxRecyclerView) findViewById(R.id.qto);
        this.f96107u = wxRecyclerView;
        if (wxRecyclerView != null) {
            wxRecyclerView.setVisibility(0);
            wxRecyclerView.N(new g());
            this.f96108v = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.activity.poi.ui.FinderGroupBuyUI$buildItemCoverts$1
                @Override // c75.s
                public c75.r getItemConvert(int type) {
                    return new k22.i(this.this$0.getIntent());
                }
            }, this.f96105s, false);
            wxRecyclerView.f(new h(this));
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
            linearLayoutManager.Q(1);
            wxRecyclerView.setLayoutManager(linearLayoutManager);
            wxRecyclerView.setAdapter(this.f96108v);
            wxRecyclerView.setHasFixedSize(true);
            c2 adapter = wxRecyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        }
        T6();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof b6) {
            j1.n().f345592b.s(12900, this);
            if (i16 == 0 && i17 == 0) {
                com.tencent.mm.protobuf.f fVar = ((b6) n1Var).f235380g.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderPoiGroupBuyResponse");
                this.f96104r = (pg2) fVar;
            } else {
                this.f96104r = null;
                m2.e(this.f96103q, "errCode=" + i17 + ", errMsg=" + str, null);
            }
            this.f96106t = false;
            ah0.v.V(new j(this));
        }
    }
}
