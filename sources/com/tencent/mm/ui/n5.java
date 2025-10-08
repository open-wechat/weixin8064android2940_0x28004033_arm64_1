package com.tencent.mm.ui;

import com.tencent.mm.ui.FindMoreFriendsUI;

/* loaded from: classes7.dex */
public class n5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FindMoreFriendsUI.AnonymousClass4 f196235d;

    public n5(FindMoreFriendsUI.AnonymousClass4 anonymousClass4) {
        this.f196235d = anonymousClass4;
    }

    @Override // java.lang.Runnable
    public void run() {
        nt0.n8.b().q().w(68377, "");
        com.tencent.mm.ui.base.preference.h0 h0Var = FindMoreFriendsUI.this.f185066w;
        if (h0Var != null) {
            h0Var.notifyDataSetChanged();
        }
    }
}
