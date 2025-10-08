package com.tencent.mm.plugin.finder.live.widget;

import android.app.Activity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.ny2;
import wq4.xw2;
import wq4.yw2;
import wq4.zw2;

/* loaded from: classes3.dex */
public final class q1 {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f112881a;

    /* renamed from: b, reason: collision with root package name */
    public final FinderLiveTaskBannerView f112882b;

    public q1(Activity activity, FinderLiveTaskBannerView bannerView) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(bannerView, "bannerView");
        this.f112881a = activity;
        this.f112882b = bannerView;
    }

    public final void a(ny2 gameInfo) {
        kotlin.jvm.internal.o.g(gameInfo, "gameInfo");
        xw2 xw2Var = (xw2) gameInfo.getCustom(4);
        LinkedList list = xw2Var != null ? xw2Var.getList(0) : null;
        StringBuilder sb6 = new StringBuilder("update ");
        Object obj = (xw2) gameInfo.getCustom(4);
        if (obj == null) {
            obj = "";
        }
        sb6.append(ah0.b0.g(obj));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderGameLivePostTaskWidget", sb6.toString(), null);
        FinderLiveTaskBannerView finderLiveTaskBannerView = this.f112882b;
        if (list == null || list.isEmpty()) {
            finderLiveTaskBannerView.setVisibility(4);
            return;
        }
        finderLiveTaskBannerView.setVisibility(0);
        zw2 zw2Var = (zw2) gameInfo.getCustom(1);
        finderLiveTaskBannerView.setGameAppId(zw2Var != null ? zw2Var.getString(0) : null);
        List listT = ph5.n0.T(list);
        ArrayList arrayList = new ArrayList(ph5.d0.q(listT, 10));
        Iterator it = ((ArrayList) listT).iterator();
        while (it.hasNext()) {
            arrayList.add(new ix((yw2) it.next(), ((xw2) gameInfo.getCustom(4)) != null ? r7.getInteger(1) : 0L));
        }
        finderLiveTaskBannerView.setTaskInfoList(arrayList);
        finderLiveTaskBannerView.f111173p = true;
        finderLiveTaskBannerView.d();
    }
}
