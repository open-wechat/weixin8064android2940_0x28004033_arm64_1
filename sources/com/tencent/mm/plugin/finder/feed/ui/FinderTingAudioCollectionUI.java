package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.hz;
import com.tencent.mm.plugin.finder.feed.jz;
import com.tencent.mm.plugin.finder.feed.model.FinderAudioCollectionLoader;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderTingAudioCollectionUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderBaseGridFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/jz;", "Lcom/tencent/mm/plugin/finder/feed/hz;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderTingAudioCollectionUI extends FinderBaseGridFeedUI<jz, hz> {

    /* renamed from: q */
    public hz f103827q;

    /* renamed from: r */
    public jz f103828r;

    /* renamed from: s */
    public FinderAudioCollectionLoader f103829s;

    /* renamed from: t */
    public final oh5.g f103830t = oh5.h.a(new yk(this));

    /* renamed from: u */
    public final oh5.g f103831u = oh5.h.a(new xk(this));

    /* renamed from: v */
    public int f103832v;

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI
    public com.tencent.mm.plugin.finder.feed.t0 T6() {
        hz hzVar = this.f103827q;
        if (hzVar != null) {
            return hzVar;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI
    public com.tencent.mm.plugin.finder.feed.j1 U6() {
        jz jzVar = this.f103828r;
        if (jzVar != null) {
            return jzVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI
    public void W6() {
        setActionbarColor(getContext().getResources().getColor(R.color.aaw));
        this.f103832v = getIntent().getIntExtra("key_audio_collection_count", 0);
        setMMTitle(getResources().getString(R.string.f0b, Integer.valueOf(this.f103832v)));
        String stringExtra = getIntent().getStringExtra("finder_username");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra("key_biz_username");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(this).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        FinderAudioCollectionLoader finderAudioCollectionLoader = new FinderAudioCollectionLoader(stringExtra, al2VarJ3);
        finderAudioCollectionLoader.initFromCache(getIntent());
        finderAudioCollectionLoader.f101527e = new vk(this, finderAudioCollectionLoader);
        this.f103829s = finderAudioCollectionLoader;
        int integer = al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0;
        FinderAudioCollectionLoader finderAudioCollectionLoader2 = this.f103829s;
        if (finderAudioCollectionLoader2 == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        this.f103827q = new hz(this, 2, integer, finderAudioCollectionLoader2, stringExtra2 != null ? new oh5.l(stringExtra2, Integer.valueOf(getIntent().getIntExtra("key_audio_category_type", -1))) : null);
        jz jzVar2 = new jz(this, 2, al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0, false, 0, ((Boolean) ((oh5.n) this.f103831u).getValue()).booleanValue() && ((Boolean) ((oh5.n) this.f103830t).getValue()).booleanValue(), 24, null);
        this.f103828r = jzVar2;
        hz hzVar = this.f103827q;
        if (hzVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        jzVar2.N(hzVar);
        if (stringExtra2 == null || stringExtra2.length() == 0) {
            return;
        }
        lq1.a.e(this, qq1.c.FinderTingAudioCollectionUI);
        lq1.a.g(this, 12, 29426);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this, new wk(stringExtra2));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ae8;
    }
}
