package com.tencent.mm.plugin.finder.feed.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderHotWordFeedLoader;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import org.json.JSONException;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderHotWordFeedUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderHotWordFeedUI extends MMFinderUI {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f103494t = 0;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.ic f103495q;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.jc f103496r;

    /* renamed from: s, reason: collision with root package name */
    public FinderHotWordFeedLoader f103497s;

    static {
        new ConcurrentHashMap();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 115;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 3;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.aki;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        overridePendingTransition(R.anim.f34733ea, R.anim.f34573p);
        setBackBtn(new b6(this));
        setActionbarColor(getResources().getColor(R.color.f35332c));
        ConcurrentHashMap concurrentHashMap = FinderTopicFeedUI.F;
        FinderTopicFeedUI.F.clear();
        int intExtra = getIntent().getIntExtra("key_topic_type", 10);
        int intExtra2 = getIntent().getIntExtra("key_jump_scene", -1);
        String stringExtra = getIntent().getStringExtra("key_hot_word");
        String stringExtra2 = getIntent().getStringExtra("key_pass_by_info");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderHotWordFeedUI", "type:" + intExtra + ", topic:" + stringExtra + "\uff0c passByInfo:" + stringExtra2, null);
        setMMTitle(stringExtra);
        FinderHotWordFeedLoader finderHotWordFeedLoader = new FinderHotWordFeedLoader(intExtra, ((jz) d05.z.f207384a.a(this).a(jz.class)).J3());
        finderHotWordFeedLoader.initFromCache(getIntent());
        finderHotWordFeedLoader.f101600g = intExtra2;
        finderHotWordFeedLoader.f101601h = stringExtra2;
        this.f103497s = finderHotWordFeedLoader;
        this.f103495q = new com.tencent.mm.plugin.finder.feed.ic(this, 2, 115, finderHotWordFeedLoader);
        com.tencent.mm.plugin.finder.feed.jc jcVar = new com.tencent.mm.plugin.finder.feed.jc(this, 2, 115, false, 8, null);
        jcVar.f101191w = intExtra;
        jcVar.f101192x = stringExtra;
        this.f103496r = jcVar;
        com.tencent.mm.plugin.finder.feed.ic icVar = this.f103495q;
        if (icVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        jcVar.N(icVar);
        com.tencent.mm.plugin.finder.feed.ic icVar2 = this.f103495q;
        if (icVar2 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        com.tencent.mm.plugin.finder.feed.jc jcVar2 = this.f103496r;
        if (jcVar2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        icVar2.n(jcVar2);
        int i16 = rz.p.S0;
        rz.o.f350844c = System.currentTimeMillis();
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderHotWordFeedUI);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).sd(this, qq1.a.Finder);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Rd(this, "FinderHotWordFeedUI");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this, x61.r0.CTRL_INDEX, 24184);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this, new c6(this));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        com.tencent.mm.plugin.finder.feed.ic icVar = this.f103495q;
        if (icVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        icVar.onDetach();
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException {
        String string;
        String string2;
        super.onPause();
        rz.p pVar = (rz.p) bv4.n0.c(rz.p.class);
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i16 = rz.p.S0;
        long j16 = jCurrentTimeMillis - rz.o.f350842a;
        long j17 = rz.o.f350842a;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        FinderHotWordFeedLoader finderHotWordFeedLoader = this.f103497s;
        if (finderHotWordFeedLoader == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        al2 contextObj = finderHotWordFeedLoader.getContextObj();
        if (contextObj == null || (string = contextObj.getString(2)) == null) {
            string = "";
        }
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strE = ay1.c.g().e();
        ux1.j[] jVarArr = ux1.j.f376747d;
        FinderHotWordFeedLoader finderHotWordFeedLoader2 = this.f103497s;
        if (finderHotWordFeedLoader2 == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        al2 contextObj2 = finderHotWordFeedLoader2.getContextObj();
        ((qz.k) pVar).aa(new vx1.g(strYa, "FinderHotWordFeedUI", j16, j17, jCurrentTimeMillis2, string, strE, 0, false, rz.m.f350841a, null, (contextObj2 == null || (string2 = contextObj2.getString(1)) == null) ? "" : string2, false, 0, false, 0, 0, null, 259328, null));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        int i16 = rz.p.S0;
        rz.o.f350842a = System.currentTimeMillis();
    }
}
