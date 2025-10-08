package com.tencent.mm.plugin.finder.feed.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderFriendFoldedFeedLoader;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderFriendFoldedTimelineUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/model/FinderFriendFoldedFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/db;", "Lcom/tencent/mm/plugin/finder/feed/cb;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFriendFoldedTimelineUI extends FinderLoaderFeedUI<FinderFriendFoldedFeedLoader, com.tencent.mm.plugin.finder.feed.db, com.tencent.mm.plugin.finder.feed.cb> {
    public long A;

    /* renamed from: u, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.cb f103423u;

    /* renamed from: v, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.db f103424v;

    /* renamed from: w, reason: collision with root package name */
    public FinderFriendFoldedFeedLoader f103425w;

    /* renamed from: y, reason: collision with root package name */
    public String f103427y;

    /* renamed from: z, reason: collision with root package name */
    public String f103428z;

    /* renamed from: x, reason: collision with root package name */
    public final int f103426x = 2;
    public String B = "";

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 14;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public BaseFinderFeedLoader U6() {
        FinderFriendFoldedFeedLoader finderFriendFoldedFeedLoader = this.f103425w;
        if (finderFriendFoldedFeedLoader != null) {
            return finderFriendFoldedFeedLoader;
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.ji V6() {
        com.tencent.mm.plugin.finder.feed.cb cbVar = this.f103423u;
        if (cbVar != null) {
            return cbVar;
        }
        kotlin.jvm.internal.o.o("mPresenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.mi X6() {
        com.tencent.mm.plugin.finder.feed.db dbVar = this.f103424v;
        if (dbVar != null) {
            return dbVar;
        }
        kotlin.jvm.internal.o.o("mViewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public void Y6() {
        String stringExtra = getIntent().getStringExtra("USERNAME");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f103427y = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("NICKNAME");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f103428z = stringExtra2;
        this.A = getIntent().getLongExtra("FEED_ID", 0L);
        String stringExtra3 = getIntent().getStringExtra("FEED_NONCE_ID");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.B = stringExtra3;
        int intExtra = getIntent().getIntExtra("FOLED_TYPE", 1);
        if (intExtra == 1) {
            Object[] objArr = new Object[1];
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            AppCompatActivity context = getContext();
            String str = this.f103428z;
            if (str == null) {
                kotlin.jvm.internal.o.o("nickname");
                throw null;
            }
            ((w90.e) xVar).getClass();
            objArr[0] = com.tencent.mm.pluginsdk.ui.span.a0.i(context, str);
            setMMTitle(getString(R.string.cxc, objArr));
        } else if (intExtra == 2) {
            Object[] objArr2 = new Object[1];
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            AppCompatActivity context2 = getContext();
            String str2 = this.f103428z;
            if (str2 == null) {
                kotlin.jvm.internal.o.o("nickname");
                throw null;
            }
            ((w90.e) xVar2).getClass();
            objArr2[0] = com.tencent.mm.pluginsdk.ui.span.a0.i(context2, str2);
            setMMTitle(getString(R.string.cwa, objArr2));
        } else {
            setMMTitle("");
        }
        long j16 = this.A;
        String str3 = this.f103427y;
        if (str3 == null) {
            kotlin.jvm.internal.o.o(gl.d4.COL_USERNAME);
            throw null;
        }
        com.tencent.mm.plugin.finder.feed.cb cbVar = new com.tencent.mm.plugin.finder.feed.cb(this, j16, str3, this.f103426x);
        this.f103423u = cbVar;
        this.f103424v = new com.tencent.mm.plugin.finder.feed.db(this, cbVar, this.f103426x, 14);
        String str4 = this.f103427y;
        if (str4 == null) {
            kotlin.jvm.internal.o.o(gl.d4.COL_USERNAME);
            throw null;
        }
        FinderFriendFoldedFeedLoader finderFriendFoldedFeedLoader = new FinderFriendFoldedFeedLoader(str4, this.A, this.B, ((jz) d05.z.f207384a.a(this).a(jz.class)).J3());
        finderFriendFoldedFeedLoader.initFromCache(getIntent());
        finderFriendFoldedFeedLoader.setInitDone(new g3(this, finderFriendFoldedFeedLoader));
        finderFriendFoldedFeedLoader.f101592g = new h3(this);
        this.f103425w = finderFriendFoldedFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.aiy;
    }
}
