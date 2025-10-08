package com.tencent.mm.plugin.finder.profile.uic;

import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class y4 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedLoader f117502d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f117503e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4(FinderProfileFeedLoader finderProfileFeedLoader, FinderProfileFeedUIC finderProfileFeedUIC) {
        super(2);
        this.f117502d = finderProfileFeedLoader;
        this.f117503e = finderProfileFeedUIC;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        int iIntValue = ((Number) obj).intValue();
        ((Number) obj2).longValue();
        com.tencent.mm.sdk.platformtools.m2.j(this.f117502d.getF116508d(), "profileScroll cgiBack", null);
        Fragment fragment = this.f117503e.getFragment();
        kotlin.jvm.internal.o.d(fragment);
        ((g4) d05.z.f207384a.b(fragment).a(g4.class)).C3(iIntValue, R.id.rlc);
        return oh5.f0.f319900a;
    }
}
