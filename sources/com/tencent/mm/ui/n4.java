package com.tencent.mm.ui;

import android.content.res.Resources;
import android.view.View;
import java.util.List;

/* loaded from: classes9.dex */
public class n4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public int f196232d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f196233e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FindMoreFriendsUI f196234f;

    public n4(FindMoreFriendsUI findMoreFriendsUI, View view) {
        this.f196234f = findMoreFriendsUI;
        this.f196233e = view;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException, ClassNotFoundException {
        FindMoreFriendsUI findMoreFriendsUI = this.f196234f;
        if (findMoreFriendsUI.getView() == null) {
            return;
        }
        int iA = nk.a(findMoreFriendsUI.getContext());
        int i16 = nk.i(findMoreFriendsUI.getContext(), -1);
        if (i16 <= 0) {
            if (this.f196232d < 2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "[trySetParentViewPadding] try getStatusHeight again!", null);
                findMoreFriendsUI.getView().post(this);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FindMoreFriendsUI", "[trySetParentViewPadding] try getStatusHeight finally!", null);
            }
            this.f196232d++;
        } else {
            List list = FindMoreFriendsUI.K1;
            int iP0 = findMoreFriendsUI.p0();
            int height = this.f196233e.getHeight();
            if (iP0 != findMoreFriendsUI.getView().getPaddingTop()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "[trySetParentViewPadding] now:%s old:%s", Integer.valueOf(iP0), Integer.valueOf(findMoreFriendsUI.getView().getPaddingTop()));
                if (t3.f196665a.a(findMoreFriendsUI.thisActivity())) {
                    findMoreFriendsUI.getView().setPadding(0, iP0, 0, 0);
                } else {
                    findMoreFriendsUI.getView().setPadding(0, iP0, 0, height);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "[trySetParentViewPadding] has try more once! it's right! statusHeight:%s actionBarHeight:%s tabBarHeight:%d", Integer.valueOf(i16), Integer.valueOf(iA), Integer.valueOf(height));
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "[trySetParentViewPadding] tryCount:%s statusHeight:%s actionBarHeight:%s", Integer.valueOf(this.f196232d), Integer.valueOf(i16), Integer.valueOf(iA));
    }
}
