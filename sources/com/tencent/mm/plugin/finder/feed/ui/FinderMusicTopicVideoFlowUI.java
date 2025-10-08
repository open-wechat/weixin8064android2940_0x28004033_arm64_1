package com.tencent.mm.plugin.finder.feed.ui;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.c00;
import com.tencent.mm.plugin.finder.feed.i00;
import com.tencent.mm.plugin.finder.feed.model.FinderTopicFeedLoader;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderMusicTopicVideoFlowUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderBaseGridFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/i00;", "Lcom/tencent/mm/plugin/finder/feed/c00;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes2.dex */
public final class FinderMusicTopicVideoFlowUI extends FinderBaseGridFeedUI<i00, c00> {

    /* renamed from: q, reason: collision with root package name */
    public c00 f103677q;

    /* renamed from: r, reason: collision with root package name */
    public i00 f103678r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f103679s = oh5.h.a(new ue(this));

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 138;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI
    public com.tencent.mm.plugin.finder.feed.t0 T6() {
        c00 c00Var = this.f103677q;
        if (c00Var != null) {
            return c00Var;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI
    public com.tencent.mm.plugin.finder.feed.j1 U6() {
        i00 i00Var = this.f103678r;
        if (i00Var != null) {
            return i00Var;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseGridFeedUI
    public void W6() throws Resources.NotFoundException {
        setMMTitle(X6() ? R.string.ezd : R.string.eqe);
        if (X6()) {
            int dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.f36491ca);
            findViewById(R.id.oh8).setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
        }
        setActionbarColor(getContext().getResources().getColor(R.color.aaw));
        int intExtra = getIntent().getIntExtra("KEY_INNER_TAB_TYPE", 3);
        final String stringExtra = getIntent().getStringExtra("key_activity_name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        jz jzVar = (jz) d05.z.f207384a.a(this).a(jz.class);
        final al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        final String stringExtra2 = getIntent().getStringExtra("key_by_pass_info");
        FinderTopicFeedLoader finderTopicFeedLoader = new FinderTopicFeedLoader(stringExtra, al2VarJ3, stringExtra2) { // from class: com.tencent.mm.plugin.finder.feed.ui.FinderMusicTopicVideoFlowUI$initOnCreate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(15, stringExtra, al2VarJ3, stringExtra2, 0, 16, null);
                kotlin.jvm.internal.o.d(stringExtra);
            }

            @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
            public boolean interceptPostStart() {
                return true;
            }
        };
        finderTopicFeedLoader.initFromCache(getIntent());
        finderTopicFeedLoader.f101809s = getIntent().getLongExtra("key_activity_id", 0L);
        finderTopicFeedLoader.f101810t = getIntent().getStringExtra("key_encrypted_topic_id");
        finderTopicFeedLoader.f101811u = intExtra;
        finderTopicFeedLoader.f101804n = Long.valueOf(getIntent().getLongExtra("key_feed_ref_id", 0L));
        finderTopicFeedLoader.f101813w = true;
        se seVar = new se(this, 138, finderTopicFeedLoader);
        String stringExtra3 = getIntent().getStringExtra("key_topic_title");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        seVar.f100572o = stringExtra3;
        seVar.f100570m = 15;
        seVar.f100571n = getIntent().getLongExtra("key_activity_id", 0L);
        this.f103677q = seVar;
        te teVar = new te(this, 138);
        String stringExtra4 = getIntent().getStringExtra("key_topic_title");
        teVar.G = stringExtra4 != null ? stringExtra4 : "";
        teVar.f101101J = getIntent().getLongExtra("key_activity_id", 0L);
        teVar.E = 15;
        View viewFindViewById = findViewById(R.id.m6e);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        teVar.f101166n = (RefreshLoadMoreLayout) viewFindViewById;
        teVar.K = intExtra;
        teVar.P = false;
        this.f103678r = teVar;
        c00 c00Var = this.f103677q;
        if (c00Var == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        teVar.f101168p = c00Var;
        i00 i00Var = this.f103678r;
        if (i00Var != null) {
            i00Var.f101166n.setEnableRefresh(false);
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }

    public final boolean X6() {
        return ((Boolean) ((oh5.n) this.f103679s).getValue()).booleanValue();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45108b45;
    }
}
