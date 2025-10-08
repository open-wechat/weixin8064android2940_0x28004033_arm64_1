package com.tencent.mm.ui;

import android.content.res.Resources;
import java.util.List;

/* loaded from: classes9.dex */
public class m5 implements ht4.o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FindMoreFriendsUI f195947d;

    public m5(FindMoreFriendsUI findMoreFriendsUI) {
        this.f195947d = findMoreFriendsUI;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) throws Resources.NotFoundException {
        List list = FindMoreFriendsUI.K1;
        FindMoreFriendsUI findMoreFriendsUI = this.f195947d;
        findMoreFriendsUI.c1();
        com.tencent.mm.ui.base.preference.h0 h0Var = findMoreFriendsUI.f185066w;
        if (h0Var != null) {
            h0Var.notifyDataSetChanged();
        }
    }
}
