package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.biz.FinderBizProfileLoader;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.List;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/BizProfileTimelineUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/biz/FinderBizProfileLoader;", "Ld32/f0;", "Ld32/e0;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class BizProfileTimelineUI extends FinderLoaderFeedUI<FinderBizProfileLoader, d32.f0, d32.e0> {

    /* renamed from: u */
    public d32.e0 f103328u;

    /* renamed from: v */
    public d32.f0 f103329v;

    /* renamed from: w */
    public FinderBizProfileLoader f103330w;

    /* renamed from: x */
    public Boolean f103331x;

    /* renamed from: y */
    public boolean f103332y;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 120;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public BaseFinderFeedLoader U6() {
        FinderBizProfileLoader finderBizProfileLoader = this.f103330w;
        if (finderBizProfileLoader != null) {
            return finderBizProfileLoader;
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.ji V6() {
        d32.e0 e0Var = this.f103328u;
        if (e0Var != null) {
            return e0Var;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.mi X6() {
        d32.f0 f0Var = this.f103329v;
        if (f0Var != null) {
            return f0Var;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public void Y6() {
        if (getIntent().hasExtra("KEY_REQUEST_BACK_DATA")) {
            this.f103331x = Boolean.valueOf(getIntent().getBooleanExtra("KEY_REQUEST_BACK_DATA", false));
        }
        d32.e0 e0Var = new d32.e0(this);
        this.f103328u = e0Var;
        this.f103329v = new d32.f0(this, e0Var, 2, 120);
        String stringExtra = getIntent().getStringExtra("KEY_BIZ_USERNAME");
        if (stringExtra == null) {
            stringExtra = "";
        }
        FinderBizProfileLoader finderBizProfileLoader = new FinderBizProfileLoader(stringExtra, ((jz) d05.z.f207384a.a(this).a(jz.class)).J3(), true, false, 8, null);
        finderBizProfileLoader.initFromCache(getIntent());
        finderBizProfileLoader.setInitDone(new a(this, finderBizProfileLoader));
        finderBizProfileLoader.f97281h = new b(this);
        this.f103330w = finderBizProfileLoader;
        System.currentTimeMillis();
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.BizProfileTimelineUI);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Rd(this, "BizProfileTimelineUI");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).sd(this, qq1.a.Finder);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this, x61.r0.CTRL_INDEX, 24184);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this, new c(this));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        List dataListJustForAdapter;
        a20 a20Var = a20.f118939a;
        if ((((Number) ((o32.g) ((oh5.n) a20.f119046h1).getValue()).p()).intValue() == 1 && this.f103332y && kotlin.jvm.internal.o.b(this.f103331x, Boolean.TRUE)) ? false : true) {
            d32.e0 e0Var = this.f103328u;
            if (e0Var == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            BaseFeedLoader baseFeedLoader = e0Var.f101244s;
            if (baseFeedLoader != null && (dataListJustForAdapter = baseFeedLoader.getDataListJustForAdapter()) != null) {
                Intent intent = getIntent();
                d32.e0 e0Var2 = this.f103328u;
                if (e0Var2 == null) {
                    kotlin.jvm.internal.o.o("presenter");
                    throw null;
                }
                BaseFeedLoader baseFeedLoader2 = e0Var2.f101244s;
                j42.z.b(intent, 0, dataListJustForAdapter, baseFeedLoader2 != null ? baseFeedLoader2.getLastBuffer() : null, null);
                setResult(-1, getIntent());
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("BizProfileTimelineUI", "can't save loader data,because hasFinish=" + this.f103332y + ",needBackData=" + this.f103331x, null);
        }
        super.finish();
        this.f103332y = true;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.aec;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException {
        super.onPause();
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        System.currentTimeMillis();
    }
}
