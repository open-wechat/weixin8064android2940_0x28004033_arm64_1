package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.Map;

/* loaded from: classes.dex */
public final class ka implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f98180a;

    public ka(BaseFinderFeed baseFinderFeed) {
        this.f98180a = baseFinderFeed;
    }

    @Override // tq1.a
    public final Map b(String str) {
        return ph5.b1.d(new oh5.l("feed_id", ah0.v.t(this.f98180a.getItemId())));
    }
}
