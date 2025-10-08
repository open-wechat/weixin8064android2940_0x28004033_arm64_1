package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import wq4.ns0;
import wq4.w92;

/* loaded from: classes2.dex */
public final class q00 implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f127460d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f127461e;

    public q00(MMActivity mMActivity, BaseFinderFeed baseFinderFeed) {
        this.f127460d = mMActivity;
        this.f127461e = baseFinderFeed;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        w92 req = (w92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "finder_feed_show_notice " + ret.getInteger(1), null);
        if (ret.getInteger(1) == 0) {
            MMActivity mMActivity = this.f127460d;
            tw4.u7.h(mMActivity, mMActivity.getResources().getString(R.string.m2v));
            this.f127461e.getFeedObject().setLiveNoticeShow();
        }
    }
}
