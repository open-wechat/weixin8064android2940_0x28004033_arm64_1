package com.tencent.mm.plugin.finder.feed;

import android.os.Bundle;
import com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;

/* loaded from: classes2.dex */
public final class mv implements com.tencent.mm.plugin.finder.feed.model.internal.q0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ yx f102659a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderTimelineFeedLoader f102660b;

    public mv(yx yxVar, FinderTimelineFeedLoader finderTimelineFeedLoader) {
        this.f102659a = yxVar;
        this.f102660b = finderTimelineFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        Bundle bundle;
        yx yxVar = this.f102659a;
        FinderHomeTabFragment finderHomeTabFragment = yxVar.f105315h;
        boolean z16 = false;
        if (finderHomeTabFragment != null && (bundle = finderHomeTabFragment.f121583s) != null && bundle.getInt("RequestScene", -1) == 1) {
            z16 = true;
        }
        FinderTimelineFeedLoader finderTimelineFeedLoader = this.f102660b;
        if (!z16) {
            ah0.v.V(new lv(yxVar, finderTimelineFeedLoader, i16));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(finderTimelineFeedLoader.getF116508d(), "IInitDone come from hot card.", null);
        ym2.b0 b0Var = yxVar.F.f424997n;
        if (b0Var != null) {
            StringBuilder sb6 = new StringBuilder();
            FinderHomeTabFragment finderHomeTabFragment2 = yxVar.f105315h;
            sb6.append(finderHomeTabFragment2 != null ? finderHomeTabFragment2.getClass().getSimpleName() : null);
            sb6.append("#onAttach");
            ym2.b0.M(b0Var, sb6.toString(), false, false, 4, null);
        }
    }
}
