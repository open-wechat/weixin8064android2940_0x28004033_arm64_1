package com.tencent.mm.plugin.finder.feed;

import android.os.Bundle;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;

/* loaded from: classes2.dex */
public final class z9 implements com.tencent.mm.plugin.finder.feed.model.internal.q0 {

    /* renamed from: a */
    public final /* synthetic */ FinderHomeTabFragment f105378a;

    /* renamed from: b */
    public final /* synthetic */ BaseFeedLoader f105379b;

    /* renamed from: c */
    public final /* synthetic */ la f105380c;

    /* renamed from: d */
    public final /* synthetic */ int f105381d;

    public z9(FinderHomeTabFragment finderHomeTabFragment, BaseFeedLoader baseFeedLoader, la laVar, int i16) {
        this.f105378a = finderHomeTabFragment;
        this.f105379b = baseFeedLoader;
        this.f105380c = laVar;
        this.f105381d = i16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        Bundle bundle;
        boolean z16 = false;
        FinderHomeTabFragment finderHomeTabFragment = this.f105378a;
        if (finderHomeTabFragment != null && (bundle = finderHomeTabFragment.f121583s) != null && bundle.getInt("RequestScene", -1) == 1) {
            z16 = true;
        }
        BaseFeedLoader baseFeedLoader = this.f105379b;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(baseFeedLoader.getF116508d(), "IInitDone come from hot card.", null);
        } else {
            ah0.v.V(new y9(this.f105380c, baseFeedLoader, this.f105381d));
        }
    }
}
