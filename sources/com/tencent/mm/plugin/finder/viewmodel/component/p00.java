package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import wq4.ns0;
import wq4.w92;

/* loaded from: classes2.dex */
public final class p00 implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f127335d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f127336e;

    public p00(MMActivity mMActivity, BaseFinderFeed baseFinderFeed) {
        this.f127335d = mMActivity;
        this.f127336e = baseFinderFeed;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        w92 req = (w92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "finder_feed_hide_notice " + ret.getInteger(1), null);
        if (ret.getInteger(1) == 0) {
            MMActivity mMActivity = this.f127335d;
            tw4.u7.h(mMActivity, mMActivity.getResources().getString(R.string.m2t));
            this.f127336e.getFeedObject().setLiveNoticeHide();
        }
    }
}
