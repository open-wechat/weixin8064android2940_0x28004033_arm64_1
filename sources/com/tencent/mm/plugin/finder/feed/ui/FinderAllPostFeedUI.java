package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderAllPostFeedLoader;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderAllPostFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderBaseGridFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/i;", "Lcom/tencent/mm/plugin/finder/feed/h;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes2.dex */
public final class FinderAllPostFeedUI extends FinderBaseGridFeedUI<com.tencent.mm.plugin.finder.feed.i, com.tencent.mm.plugin.finder.feed.h> {

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.h f103351r;

    /* renamed from: s, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.i f103352s;

    /* renamed from: t, reason: collision with root package name */
    public BaseFinderFeedLoader f103353t;

    /* renamed from: u, reason: collision with root package name */
    public int f103354u;

    /* renamed from: v, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f103355v;

    /* renamed from: q, reason: collision with root package name */
    public final int f103350q = 2;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f103356w = oh5.h.a(new h0(this));

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 330;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 3;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI
    public com.tencent.mm.plugin.finder.feed.t0 T6() {
        com.tencent.mm.plugin.finder.feed.h hVar = this.f103351r;
        if (hVar != null) {
            return hVar;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI
    public com.tencent.mm.plugin.finder.feed.j1 U6() {
        com.tencent.mm.plugin.finder.feed.i iVar = this.f103352s;
        if (iVar != null) {
            return iVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI
    public void V6() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI
    public void W6() {
        setMMTitle((String) ((oh5.n) this.f103356w).getValue());
        this.f103354u = getIntent().getIntExtra("KEY_POST_TIPS_SCENE", 0);
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("KEY_POST_TIPS_BY_PASS");
        this.f103355v = byteArrayExtra != null ? new com.tencent.mm.protobuf.g(byteArrayExtra, 0, byteArrayExtra.length) : null;
        FinderAllPostFeedLoader finderAllPostFeedLoader = new FinderAllPostFeedLoader(this.f103354u, this.f103355v, ((jz) d05.z.f207384a.a(this).a(jz.class)).J3());
        finderAllPostFeedLoader.f101525f = new g0(this, finderAllPostFeedLoader);
        this.f103353t = finderAllPostFeedLoader;
        com.tencent.mm.plugin.finder.feed.model.internal.s0 s0Var = com.tencent.mm.plugin.finder.assist.y5.f97202a;
        if (s0Var != null) {
            finderAllPostFeedLoader.setPreload(s0Var);
        }
        BaseFinderFeedLoader baseFinderFeedLoader = this.f103353t;
        if (baseFinderFeedLoader == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        this.f103351r = new com.tencent.mm.plugin.finder.feed.h(this, this.f103350q, 330, baseFinderFeedLoader);
        com.tencent.mm.plugin.finder.feed.i iVar = new com.tencent.mm.plugin.finder.feed.i(this, this.f103350q, 330, this.f103354u, this.f103355v);
        this.f103352s = iVar;
        com.tencent.mm.plugin.finder.feed.h hVar = this.f103351r;
        if (hVar != null) {
            iVar.f101168p = hVar;
        } else {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.akw;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.o1.a(zl2.b.class);
    }
}
