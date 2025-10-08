package com.tencent.mm.plugin.finder.feed;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class lj extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f101435d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zk f101436e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MenuItem f101437f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f101438g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj(BaseFinderFeed baseFinderFeed, zk zkVar, MenuItem menuItem, int i16) {
        super(1);
        this.f101435d = baseFinderFeed;
        this.f101436e = zkVar;
        this.f101437f = menuItem;
        this.f101438g = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        String userName = (String) obj;
        kotlin.jvm.internal.o.g(userName, "userName");
        BaseFinderFeed baseFinderFeed = this.f101435d;
        boolean zIsLiveFeed = baseFinderFeed.getFeedObject().isLiveFeed();
        MenuItem menuItem = this.f101437f;
        zk zkVar = this.f101436e;
        if (zIsLiveFeed) {
            ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).Mc(zkVar.f105435d, userName, (tw4.h4) menuItem, baseFinderFeed.getFeedObject(), new kj(baseFinderFeed));
        } else {
            ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).Jc(zkVar.f105435d, userName, (tw4.h4) menuItem, baseFinderFeed.getFeedObject(), null);
        }
        fk2.n3.f230498a.e(zkVar.f105435d, userName, baseFinderFeed.getItemId(), this.f101438g);
        return oh5.f0.f319900a;
    }
}
