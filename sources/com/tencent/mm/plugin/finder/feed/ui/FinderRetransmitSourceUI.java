package com.tencent.mm.plugin.finder.feed.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.FinderRetransmitSourceContract$Loader;
import com.tencent.mm.plugin.finder.feed.gq;
import com.tencent.mm.plugin.finder.feed.iq;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderRetransmitSourceUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/FinderRetransmitSourceContract$Loader;", "Lcom/tencent/mm/plugin/finder/feed/iq;", "Lcom/tencent/mm/plugin/finder/feed/gq;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderRetransmitSourceUI extends FinderLoaderFeedUI<FinderRetransmitSourceContract$Loader, iq, gq> {
    public String A = "";

    /* renamed from: u, reason: collision with root package name */
    public gq f103765u;

    /* renamed from: v, reason: collision with root package name */
    public iq f103766v;

    /* renamed from: w, reason: collision with root package name */
    public FinderRetransmitSourceContract$Loader f103767w;

    /* renamed from: x, reason: collision with root package name */
    public String f103768x;

    /* renamed from: y, reason: collision with root package name */
    public String f103769y;

    /* renamed from: z, reason: collision with root package name */
    public long f103770z;

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public BaseFinderFeedLoader U6() {
        FinderRetransmitSourceContract$Loader finderRetransmitSourceContract$Loader = this.f103767w;
        if (finderRetransmitSourceContract$Loader != null) {
            return finderRetransmitSourceContract$Loader;
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.ji V6() {
        gq gqVar = this.f103765u;
        if (gqVar != null) {
            return gqVar;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.mi X6() {
        iq iqVar = this.f103766v;
        if (iqVar != null) {
            return iqVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public void Y6() {
        String stringExtra = getIntent().getStringExtra("KEY_TARGET_USERNAME");
        kotlin.jvm.internal.o.d(stringExtra);
        this.f103768x = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("KEY_TARGET_NICKNAME");
        kotlin.jvm.internal.o.d(stringExtra2);
        this.f103769y = stringExtra2;
        this.f103770z = getIntent().getLongExtra("KEY_REF_OBJ_ID", 0L);
        String stringExtra3 = getIntent().getStringExtra("KEY_REF_OBJ_NONCE_ID");
        kotlin.jvm.internal.o.d(stringExtra3);
        this.A = stringExtra3;
        String str = this.f103768x;
        if (str == null) {
            kotlin.jvm.internal.o.o("targetUsername");
            throw null;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || this.f103770z == 0) {
            finish();
        }
        gq gqVar = new gq(this);
        this.f103765u = gqVar;
        this.f103766v = new iq(this, gqVar, 2, 4);
        String str2 = this.f103768x;
        if (str2 == null) {
            kotlin.jvm.internal.o.o("targetUsername");
            throw null;
        }
        this.f103767w = new FinderRetransmitSourceContract$Loader(str2, this.f103770z, this.A, com.tencent.mm.plugin.finder.feed.model.internal.m0.f102166t, ((jz) d05.z.f207384a.a(this).a(jz.class)).J3());
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        AppCompatActivity context = getContext();
        String str3 = this.f103769y;
        if (str3 == null) {
            kotlin.jvm.internal.o.o("targetNickname");
            throw null;
        }
        ((w90.e) xVar).getClass();
        setMMTitle(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str3));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b88;
    }
}
