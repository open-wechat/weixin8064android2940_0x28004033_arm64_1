package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.Set;
import kotlin.Metadata;
import wq4.dc3;
import wq4.jp1;
import wq4.q52;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLiveBizListUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderLiveBizListUI extends MMLiveFinderUI {

    /* renamed from: z */
    public static final /* synthetic */ int f103538z = 0;

    /* renamed from: s */
    public WxRefreshLayout f103539s;

    /* renamed from: t */
    public RecyclerView f103540t;

    /* renamed from: u */
    public View f103541u;

    /* renamed from: v */
    public View f103542v;

    /* renamed from: w */
    public final od2.z1 f103543w = new od2.z1();

    /* renamed from: x */
    public int f103544x;

    /* renamed from: y */
    public String f103545y;

    public final void U6(di5.q qVar) {
        jp1 jp1Var;
        qb2.nc ncVar = qb2.nc.f334681a;
        zd2.d dVar = (zd2.d) ncVar.i(zd2.d.class);
        String str = dVar != null ? dVar.f443677g : null;
        if (str == null || str.length() == 0) {
            zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
            str = v0Var != null ? v0Var.f444159h5 : null;
        }
        zd2.v0 v0Var2 = (zd2.v0) ncVar.i(zd2.v0.class);
        String str2 = v0Var2 != null ? v0Var2.f444185n : null;
        zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
        long j16 = 0;
        long j17 = x0Var != null ? x0Var.f444313m : 0L;
        zd2.x0 x0Var2 = (zd2.x0) ncVar.i(zd2.x0.class);
        if (x0Var2 != null && (jp1Var = x0Var2.f444317q) != null) {
            j16 = jp1Var.getLong(0);
        }
        com.tencent.mm.sdk.platformtools.m2.j("finder_live_biz_list", "username = " + str2 + ", objectId = " + ah0.v.t(j17) + ", liveId = " + j16 + ", biz username = " + str, null);
        q52 q52Var = new q52();
        q52Var.set(2, 1);
        q52Var.set(3, str2);
        q52Var.set(0, Long.valueOf(j17));
        q52Var.set(1, Long.valueOf(j16));
        dc3 dc3Var = new dc3();
        dc3Var.set(0, str);
        dc3Var.set(1, Integer.valueOf(this.f103544x));
        dc3Var.set(3, this.f103545y);
        dc3Var.set(2, 15);
        dc3Var.set(4, 0);
        ma5.g gVarJ = new i62.k0("/cgi-bin/mmbiz-bin/finderlivegetprofilescreencast", 9914, dc3Var, q52Var, null).j();
        gVarJ.K(new d8(this, qVar));
        gVarJ.m(this);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.aom;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return null;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        String string;
        Bundle extras;
        if (i16 == 5 && i17 == -1) {
            if (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("finder_biz_live_article_url")) == null) {
                string = "";
            }
            Intent intent2 = new Intent();
            intent2.putExtra("finder_biz_live_article_url", string);
            setResult(-1, intent2);
            finish();
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewFindViewById = findViewById(R.id.m2d);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f103541u = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.imn);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f103542v = viewFindViewById2;
        View view = this.f103541u;
        if (view == null) {
            kotlin.jvm.internal.o.o("retryView");
            throw null;
        }
        view.setOnClickListener(new h8(this));
        View viewFindViewById3 = findViewById(R.id.akl);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById3;
        this.f103540t = recyclerView;
        recyclerView.setAdapter(this.f103543w);
        RecyclerView recyclerView2 = this.f103540t;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("bizList");
            throw null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(this));
        findViewById(R.id.mdg).setOnClickListener(new i8(this));
        View viewFindViewById4 = findViewById(R.id.lr8);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        WxRefreshLayout wxRefreshLayout = (WxRefreshLayout) viewFindViewById4;
        this.f103539s = wxRefreshLayout;
        g75.a aVar = new g75.a();
        aVar.f236599a = 0.5f;
        aVar.f236600b = 300;
        aVar.f236601c = false;
        aVar.f236603e = true;
        aVar.f236604f = true;
        aVar.f236605g = true;
        aVar.f236606h = true;
        aVar.f236607i = false;
        aVar.f236608j = true;
        aVar.f236609k = true;
        aVar.f236610l = true;
        aVar.f236611m = false;
        aVar.f236612n = false;
        aVar.f236613o = true;
        aVar.f236614p = false;
        aVar.f236615q = false;
        wxRefreshLayout.setCommonConfig(aVar);
        WxRefreshLayout wxRefreshLayout2 = this.f103539s;
        if (wxRefreshLayout2 == null) {
            kotlin.jvm.internal.o.o("refreshLayout");
            throw null;
        }
        wxRefreshLayout2.setOnSimpleAction(new g8(this));
        setMMTitle(R.string.dzc);
        setBackBtn(new e8(this));
        U6(new j8(this));
    }
}
