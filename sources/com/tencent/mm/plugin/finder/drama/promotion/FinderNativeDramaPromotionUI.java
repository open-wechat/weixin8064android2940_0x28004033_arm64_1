package com.tencent.mm.plugin.finder.drama.promotion;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.nfc.j;
import com.tencent.mm.plugin.finder.feed.ji;
import com.tencent.mm.plugin.finder.feed.mi;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.s9;
import com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.ui.MMActivity;
import d05.z;
import d42.g;
import d42.l;
import d42.p;
import fk2.f3;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sf2.j5;
import wq4.s04;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/drama/promotion/FinderNativeDramaPromotionUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/drama/promotion/FinderNativeDramaPromotionFeedLoader;", "Ld42/l;", "Ld42/g;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderNativeDramaPromotionUI extends FinderLoaderFeedUI<FinderNativeDramaPromotionFeedLoader, l, g> {

    /* renamed from: u, reason: collision with root package name */
    public FinderNativeDramaPromotionFeedLoader f99514u;

    /* renamed from: v, reason: collision with root package name */
    public g f99515v;

    /* renamed from: w, reason: collision with root package name */
    public l f99516w;

    /* renamed from: x, reason: collision with root package name */
    public final int f99517x = 2;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return j.CTRL_INDEX;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public BaseFinderFeedLoader U6() {
        FinderNativeDramaPromotionFeedLoader finderNativeDramaPromotionFeedLoader = this.f99514u;
        if (finderNativeDramaPromotionFeedLoader != null) {
            return finderNativeDramaPromotionFeedLoader;
        }
        o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public ji V6() {
        g gVar = this.f99515v;
        if (gVar != null) {
            return gVar;
        }
        o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public mi X6() {
        l lVar = this.f99516w;
        if (lVar != null) {
            return lVar;
        }
        o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public void Y6() {
        s04 s04Var;
        ArrayList<j5> arrayList;
        long longExtra = getIntent().getLongExtra("native_drama_id", 0L);
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("native_drama_lock_episode");
        if (byteArrayExtra != null) {
            f from = new s04().parseFrom(byteArrayExtra);
            o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.LocalFinderNativeDramaLockEpisode");
            s04Var = (s04) from;
        } else {
            s04Var = null;
        }
        long longExtra2 = getIntent().getLongExtra("native_drama_object_id", 0L);
        int intExtra = getIntent().getIntExtra("native_drama_object_position", -1);
        int intExtra2 = getIntent().getIntExtra("native_drama_enter_promotion_comment_scene", 0);
        FinderNativeDramaPromotionFeedLoader finderNativeDramaPromotionFeedLoader = new FinderNativeDramaPromotionFeedLoader(((jz) z.f207384a.a(this).a(jz.class)).J3());
        this.f99514u = finderNativeDramaPromotionFeedLoader;
        finderNativeDramaPromotionFeedLoader.initFromCache(getIntent());
        FinderNativeDramaPromotionFeedLoader finderNativeDramaPromotionFeedLoader2 = this.f99514u;
        if (finderNativeDramaPromotionFeedLoader2 == null) {
            o.o("feedLoader");
            throw null;
        }
        s9 cache = finderNativeDramaPromotionFeedLoader2.getCache();
        if (cache != null && (arrayList = cache.f102466a) != null) {
            for (j5 j5Var : arrayList) {
                o.e(j5Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
                m mVarC = n0.c(f3.class);
                o.f(mVarC, "getService(...)");
                ((f3) mVarC).se(((BaseFinderFeed) j5Var).getFeedObject().getFeedObject(), j.CTRL_INDEX, null);
            }
        }
        FinderNativeDramaPromotionFeedLoader finderNativeDramaPromotionFeedLoader3 = this.f99514u;
        if (finderNativeDramaPromotionFeedLoader3 == null) {
            o.o("feedLoader");
            throw null;
        }
        finderNativeDramaPromotionFeedLoader3.f99511e = longExtra2;
        if (finderNativeDramaPromotionFeedLoader3 == null) {
            o.o("feedLoader");
            throw null;
        }
        finderNativeDramaPromotionFeedLoader3.f99513g = intExtra;
        if (finderNativeDramaPromotionFeedLoader3 == null) {
            o.o("feedLoader");
            throw null;
        }
        finderNativeDramaPromotionFeedLoader3.f99510d = new d42.o(this);
        if (finderNativeDramaPromotionFeedLoader3 == null) {
            o.o("feedLoader");
            throw null;
        }
        finderNativeDramaPromotionFeedLoader3.setInitDone(new p(this));
        g gVar = new g(this, longExtra, longExtra2, intExtra, s04Var, intExtra2);
        this.f99515v = gVar;
        l lVar = new l(this, gVar, this.f99517x, j.CTRL_INDEX);
        this.f99516w = lVar;
        MMActivity mMActivity = lVar.f103030d;
        View viewFindViewById = mMActivity.findViewById(R.id.lbi);
        o.f(viewFindViewById, "findViewById(...)");
        lVar.f208100s = viewFindViewById;
        View viewFindViewById2 = mMActivity.findViewById(R.id.m2d);
        o.f(viewFindViewById2, "findViewById(...)");
        lVar.f208101t = viewFindViewById2;
        l lVar2 = this.f99516w;
        if (lVar2 == null) {
            o.o("viewCallback");
            throw null;
        }
        lVar2.y();
        FinderNativeDramaPromotionFeedLoader finderNativeDramaPromotionFeedLoader4 = this.f99514u;
        if (finderNativeDramaPromotionFeedLoader4 == null) {
            o.o("feedLoader");
            throw null;
        }
        BaseFeedLoader.requestInit$default(finderNativeDramaPromotionFeedLoader4, false, 1, null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        AppCompatActivity context = getContext();
        if (!(context instanceof Activity)) {
            context = null;
        }
        if (context != null) {
            context.overridePendingTransition(R.anim.f34573p, R.anim.f34702dd);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.e6d;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean supportNavigationSwipeBack() {
        return false;
    }
}
