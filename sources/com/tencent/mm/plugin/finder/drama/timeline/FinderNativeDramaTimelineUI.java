package com.tencent.mm.plugin.finder.drama.timeline;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ji;
import com.tencent.mm.plugin.finder.feed.mi;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protobuf.f;
import d05.z;
import e42.e;
import e42.i;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wq4.s04;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/drama/timeline/FinderNativeDramaTimelineUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/drama/timeline/FinderNativeDramaTimelineFeedLoader;", "Le42/i;", "Le42/e;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderNativeDramaTimelineUI extends FinderLoaderFeedUI<FinderNativeDramaTimelineFeedLoader, i, e> {

    /* renamed from: u */
    public FinderNativeDramaTimelineFeedLoader f99531u;

    /* renamed from: v */
    public e f99532v;

    /* renamed from: w */
    public i f99533w;

    /* renamed from: x */
    public final int f99534x = 2;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 356;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public BaseFinderFeedLoader U6() {
        FinderNativeDramaTimelineFeedLoader finderNativeDramaTimelineFeedLoader = this.f99531u;
        if (finderNativeDramaTimelineFeedLoader != null) {
            return finderNativeDramaTimelineFeedLoader;
        }
        o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public ji V6() {
        e eVar = this.f99532v;
        if (eVar != null) {
            return eVar;
        }
        o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public mi X6() {
        i iVar = this.f99533w;
        if (iVar != null) {
            return iVar;
        }
        o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public void Y6() {
        s04 s04Var;
        long longExtra = getIntent().getLongExtra("native_drama_id", 0L);
        String stringExtra = getIntent().getStringExtra("native_drama_export_id");
        long longExtra2 = getIntent().getLongExtra("native_drama_object_id", 0L);
        String stringExtra2 = getIntent().getStringExtra("native_drama_export_object_id");
        String stringExtra3 = getIntent().getStringExtra("native_drama_title");
        int intExtra = getIntent().getIntExtra("KEY_JSAPI_SOURCE_TYPE", 0);
        int intExtra2 = getIntent().getIntExtra("native_drama_consumer_mode", 0);
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("native_drama_lock_episode");
        if (byteArrayExtra != null) {
            f from = new s04().parseFrom(byteArrayExtra);
            o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.LocalFinderNativeDramaLockEpisode");
            s04Var = (s04) from;
        } else {
            s04Var = null;
        }
        long longExtra3 = getIntent().getLongExtra("native_drama_enter_object_id", 0L);
        int intExtra3 = getIntent().getIntExtra("native_drama_enter_promotion_comment_scene", -1);
        e eVar = new e(this, longExtra, longExtra2, s04Var, intExtra2);
        this.f99532v = eVar;
        this.f99533w = new i(this, eVar, this.f99534x, 356);
        this.f99531u = new FinderNativeDramaTimelineFeedLoader(((jz) z.f207384a.a(this).a(jz.class)).J3(), longExtra, stringExtra, longExtra2, stringExtra2, intExtra2, longExtra3, intExtra3, intExtra);
        i iVar = this.f99533w;
        if (iVar != null) {
            iVar.x(stringExtra3);
        } else {
            o.o("viewCallback");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.e6e;
    }
}
