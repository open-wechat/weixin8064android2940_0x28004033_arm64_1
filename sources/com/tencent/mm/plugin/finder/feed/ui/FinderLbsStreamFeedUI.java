package com.tencent.mm.plugin.finder.feed.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderLbsStreamFeedLoader;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLbsStreamFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderBaseGridFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/lc;", "Lcom/tencent/mm/plugin/finder/feed/kc;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderLbsStreamFeedUI extends FinderBaseGridFeedUI<com.tencent.mm.plugin.finder.feed.lc, com.tencent.mm.plugin.finder.feed.kc> {

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.kc f103506q;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.lc f103507r;

    /* renamed from: s, reason: collision with root package name */
    public BaseFinderFeedLoader f103508s;

    /* renamed from: t, reason: collision with root package name */
    public final int f103509t = 2;

    /* renamed from: u, reason: collision with root package name */
    public String f103510u = "";

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.f119180q1).getValue()).p()).intValue() != 0 ? 43 : 16;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI
    public com.tencent.mm.plugin.finder.feed.t0 T6() {
        com.tencent.mm.plugin.finder.feed.kc kcVar = this.f103506q;
        if (kcVar != null) {
            return kcVar;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI
    public com.tencent.mm.plugin.finder.feed.j1 U6() {
        com.tencent.mm.plugin.finder.feed.lc lcVar = this.f103507r;
        if (lcVar != null) {
            return lcVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI
    public void V6() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI
    public void W6() {
        String stringExtra = getIntent().getStringExtra("KEY_UI_TITLE");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f103510u = stringExtra;
        setMMTitle(stringExtra);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        FinderLbsStreamFeedLoader finderLbsStreamFeedLoader = new FinderLbsStreamFeedLoader(np2.c.e(context), ((jz) d05.z.f207384a.a(this).a(jz.class)).J3());
        finderLbsStreamFeedLoader.initFromCache(getIntent());
        finderLbsStreamFeedLoader.f101612e = new z6(this);
        this.f103508s = finderLbsStreamFeedLoader;
        int a16 = getA();
        BaseFinderFeedLoader baseFinderFeedLoader = this.f103508s;
        if (baseFinderFeedLoader == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        int i16 = this.f103509t;
        this.f103506q = new com.tencent.mm.plugin.finder.feed.kc(this, i16, a16, baseFinderFeedLoader);
        com.tencent.mm.plugin.finder.feed.lc lcVar = new com.tencent.mm.plugin.finder.feed.lc(this, i16, getA(), this.f103510u);
        this.f103507r = lcVar;
        com.tencent.mm.plugin.finder.feed.kc kcVar = this.f103506q;
        if (kcVar != null) {
            lcVar.f101168p = kcVar;
        } else {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.akw;
    }
}
