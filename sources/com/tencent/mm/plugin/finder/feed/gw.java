package com.tencent.mm.plugin.finder.feed;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.List;

/* loaded from: classes2.dex */
public final class gw implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f100987d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f100988e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f100989f;

    public gw(yx yxVar, BaseFinderFeed baseFinderFeed, c75.s0 s0Var) {
        this.f100987d = yxVar;
        this.f100988e = baseFinderFeed;
        this.f100989f = s0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 99) {
            yx yxVar = this.f100987d;
            List<E> listOfType = yxVar.C.getListOfType(BaseFinderFeed.class);
            BaseFinderFeed baseFinderFeed = this.f100988e;
            int iIndexOf = listOfType.indexOf(baseFinderFeed);
            if (iIndexOf >= 0) {
                c52.q.f19659a.d(yxVar.f105314g, baseFinderFeed.getFeedObject().getId(), baseFinderFeed.getFeedObject().getObjectNonceId(), baseFinderFeed.getFeedObject().isLiveFeed());
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("feed_uninterest_clk", this.f100989f.itemView, null, 24617);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j(yxVar.T, "[not interested] pos error=" + iIndexOf + ", feed=" + baseFinderFeed + ", dataList=" + listOfType, null);
        }
    }
}
