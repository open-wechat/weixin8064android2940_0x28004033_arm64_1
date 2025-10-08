package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.ui.fav.ui.FinderLocalFeedLoader;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.gu;
import com.tencent.mm.plugin.finder.viewmodel.component.j70;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI25;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/ui/oe;", "Lcom/tencent/mm/plugin/finder/feed/ui/ge;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes2.dex */
public final class OccupyFinderUI25 extends FinderLoaderFeedUI<BaseFinderFeedLoader, oe, ge> {
    public BaseFinderFeedLoader A;

    /* renamed from: v, reason: collision with root package name */
    public long f103857v;

    /* renamed from: w, reason: collision with root package name */
    public int f103858w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f103859x;

    /* renamed from: y, reason: collision with root package name */
    public ge f103860y;

    /* renamed from: z, reason: collision with root package name */
    public oe f103861z;

    /* renamed from: u, reason: collision with root package name */
    public List f103856u = new ArrayList();
    public final oh5.g B = oh5.h.a(new fm(this));
    public final oh5.g C = oh5.h.a(new dm(this));
    public final int D = 2;
    public final em E = new em();

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        if (((Boolean) ((oh5.n) this.C).getValue()).booleanValue()) {
            return 189;
        }
        oh5.g gVar = this.B;
        if (((Number) ((oh5.n) gVar).getValue()).intValue() != 0) {
            return ((Number) ((oh5.n) gVar).getValue()).intValue();
        }
        return 0;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return (((Boolean) ((oh5.n) this.C).getValue()).booleanValue() || ((Number) ((oh5.n) this.B).getValue()).intValue() != 0) ? 2 : 0;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public BaseFinderFeedLoader U6() {
        BaseFinderFeedLoader baseFinderFeedLoader = this.A;
        if (baseFinderFeedLoader != null) {
            return baseFinderFeedLoader;
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.ji V6() {
        ge geVar = this.f103860y;
        if (geVar != null) {
            return geVar;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.mi X6() {
        oe oeVar = this.f103861z;
        if (oeVar != null) {
            return oeVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public void Y6() {
        int i16;
        int i17;
        this.f103857v = getIntent().getLongExtra("KEY_CENTER_FEED_ID", 0L);
        this.f103858w = getIntent().getIntExtra("KEY_CENTER_FEED_POS", 0);
        this.f103859x = getIntent().getBooleanExtra("KEY_HAS_MORE", false);
        long[] longArrayExtra = getIntent().getLongArrayExtra("KEY_FEED_ID_LIST");
        if (longArrayExtra == null) {
            longArrayExtra = new long[0];
        }
        ArrayList arrayList = new ArrayList(longArrayExtra.length);
        for (long j16 : longArrayExtra) {
            arrayList.add(Long.valueOf(j16));
        }
        this.f103856u = arrayList;
        int i18 = this.f103858w;
        if (i18 > 10) {
            i17 = i18 - 4;
            i16 = i18 + 5;
        } else {
            i16 = 9;
            i17 = 0;
        }
        if (i17 < 0) {
            i17 = 0;
        }
        int iH = ph5.c0.h(arrayList);
        if (i17 > iH) {
            i17 = iH;
        }
        int i19 = i16 >= 0 ? i16 : 0;
        int iH2 = ph5.c0.h(arrayList);
        if (i19 > iH2) {
            i19 = iH2;
        }
        Integer numValueOf = Integer.valueOf(i17);
        Integer numValueOf2 = Integer.valueOf(i19);
        int iIntValue = numValueOf.intValue();
        int iIntValue2 = numValueOf2.intValue();
        ge geVar = new ge(this, this.D, this.f103856u, iIntValue, iIntValue2, this.f103857v, this.f103859x);
        this.f103860y = geVar;
        this.f103861z = new oe(this, geVar, this.D, getA());
        FinderLocalFeedLoader finderLocalFeedLoader = new FinderLocalFeedLoader(this.f103856u, ((jz) d05.z.f207384a.a(this).a(jz.class)).J3(), iIntValue, iIntValue2, this.f103857v, this.f103859x, ((Boolean) ((oh5.n) this.C).getValue()).booleanValue());
        finderLocalFeedLoader.setInitDone(new bm(this, finderLocalFeedLoader));
        this.A = finderLocalFeedLoader;
        oe oeVar = this.f103861z;
        if (oeVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        oeVar.getRecyclerView().f(this.E);
        ((WeImageView) findViewById(R.id.f40037aa4)).setIconColor(getResources().getColor(R.color.f36081u4));
        kq1.a aVar = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderFavTimelineUI);
        aVar.sd(this, qq1.a.Finder);
        aVar.ae(this, x61.r0.CTRL_INDEX, 24184);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this, new cm(this));
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public boolean Z6() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        Intent intent = new Intent();
        ge geVar = this.f103860y;
        if (geVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        intent.putExtra("DATA_SIZE", geVar.f104329u.size());
        setResult(-1, intent);
        super.finish();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44918ak2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        HashSet hashSetO0 = ph5.n0.O0(super.importUIComponents());
        hashSetO0.add(j70.class);
        hashSetO0.add(xo2.f.class);
        hashSetO0.add(com.tencent.mm.plugin.finder.viewmodel.component.f4.class);
        hashSetO0.add(FinderBulletUIC.class);
        hashSetO0.add(jz.class);
        hashSetO0.add(gu.class);
        return hashSetO0;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        oe oeVar = this.f103861z;
        if (oeVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        oeVar.getRecyclerView().U0(this.E);
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException {
        super.onPause();
        rz.p pVar = (rz.p) bv4.n0.c(rz.p.class);
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i16 = rz.p.S0;
        long j16 = jCurrentTimeMillis - rz.o.f350843b;
        long j17 = rz.o.f350843b;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strE = fx1.b.e();
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strE2 = ay1.c.g().e();
        ux1.j[] jVarArr = ux1.j.f376747d;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        String str = rz.m.f350841a;
        kotlin.jvm.internal.o.d(strC);
        ((qz.k) pVar).aa(new vx1.g(strYa, "FinderGlobalFavLocalTimelineUI", j16, j17, jCurrentTimeMillis2, strE, strE2, 0, false, str, null, strC, false, 0, false, 0, 0, null, 259328, null));
        rz.p pVar2 = (rz.p) bv4.n0.c(rz.p.class);
        String strYa2 = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        long jCurrentTimeMillis3 = System.currentTimeMillis() - rz.o.f350843b;
        long j18 = rz.o.f350843b;
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strE3 = fx1.b.e();
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strE4 = ay1.c.g().e();
        ux1.j[] jVarArr2 = ux1.j.f376747d;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC2 = fx1.b.c();
        String str2 = rz.m.f350841a;
        kotlin.jvm.internal.o.d(strC2);
        ((qz.k) pVar2).aa(new vx1.g(strYa2, "FinderGlobalFavLocalTimelineUI", jCurrentTimeMillis3, j18, jCurrentTimeMillis4, strE3, strE4, 1, false, str2, null, strC2, false, 0, false, 0, 0, null, 259328, null));
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        oe oeVar = this.f103861z;
        if (oeVar != null) {
            pp2.qa.K3(qaVar, oeVar.getRecyclerView(), yc2.u1.f434587g, "21", yc2.w.f434644f, 0, 0L, 0, 112, null);
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        int i16 = rz.p.S0;
        rz.o.f350843b = System.currentTimeMillis();
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        oe oeVar = this.f103861z;
        if (oeVar != null) {
            pp2.qa.K3(qaVar, oeVar.getRecyclerView(), yc2.u1.f434587g, "21", yc2.w.f434643e, 0, 0L, 0, 112, null);
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }
}
