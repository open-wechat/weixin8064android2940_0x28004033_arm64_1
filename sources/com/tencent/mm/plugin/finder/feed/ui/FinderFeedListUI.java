package com.tencent.mm.plugin.finder.feed.ui;

import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderColumnFeedListLoader;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderFeedListUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/e9;", "Lcom/tencent/mm/plugin/finder/feed/d9;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFeedListUI extends FinderLoaderFeedUI<BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.e9, com.tencent.mm.plugin.finder.feed.d9> {

    /* renamed from: u */
    public com.tencent.mm.plugin.finder.feed.d9 f103398u;

    /* renamed from: v */
    public com.tencent.mm.plugin.finder.feed.e9 f103399v;

    /* renamed from: w */
    public BaseFinderFeedLoader f103400w;

    /* renamed from: x */
    public final int f103401x = 2;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 355;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public BaseFinderFeedLoader U6() {
        BaseFinderFeedLoader baseFinderFeedLoader = this.f103400w;
        if (baseFinderFeedLoader != null) {
            return baseFinderFeedLoader;
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.ji V6() {
        com.tencent.mm.plugin.finder.feed.d9 d9Var = this.f103398u;
        if (d9Var != null) {
            return d9Var;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.mi X6() {
        com.tencent.mm.plugin.finder.feed.e9 e9Var = this.f103399v;
        if (e9Var != null) {
            return e9Var;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public void Y6() {
        int i16 = this.f103401x;
        com.tencent.mm.plugin.finder.feed.d9 d9Var = new com.tencent.mm.plugin.finder.feed.d9(this, i16);
        this.f103398u = d9Var;
        this.f103399v = new com.tencent.mm.plugin.finder.feed.e9(this, d9Var, i16, 355);
        String stringExtra = getIntent().getStringExtra("KEY_FINDER_FEEDLIST_VM_KEY");
        if (stringExtra == null) {
            return;
        }
        al2 al2VarJ3 = ((jz) d05.z.f207384a.a(this).a(jz.class)).J3();
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        FinderColumnFeedListLoader finderColumnFeedListLoader = new FinderColumnFeedListLoader(context, al2VarJ3, stringExtra);
        finderColumnFeedListLoader.initFromCache(getIntent());
        finderColumnFeedListLoader.setInitDone(new p2(this, finderColumnFeedListLoader));
        finderColumnFeedListLoader.f101530f = new q2(this);
        this.f103400w = finderColumnFeedListLoader;
        ((WeImageView) findViewById(R.id.aa4)).setIconColor(getResources().getColor(R.color.u4));
        getIntent().getIntExtra("KEY_FINDER_FEEDLIST_COLUMN_ID", 0);
        CharSequence charSequenceExtra = getIntent().getCharSequenceExtra("KEY_FINDER_FEEDLIST_TITLE");
        bv4.m mVarC = bv4.n0.c(pp2.w5.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.w5 w5Var = (pp2.w5) mVarC;
        if (charSequenceExtra == null) {
            charSequenceExtra = "";
        }
        CharSequence charSequence = charSequenceExtra;
        oh5.g gVar = this.f103676s;
        ((TextView) ((oh5.n) gVar).getValue()).setText(pp2.w5.u5(w5Var, charSequence, (int) ((TextView) ((oh5.n) gVar).getValue()).getTextSize(), true, null, 0, null, 56, null));
        ((TextView) ((oh5.n) gVar).getValue()).setVisibility(0);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public boolean Z6() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cxd;
    }
}
