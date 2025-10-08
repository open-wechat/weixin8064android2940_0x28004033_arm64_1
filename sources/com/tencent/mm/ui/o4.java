package com.tencent.mm.ui;

import com.tencent.mm.ui.FindMoreFriendsUI;
import java.util.List;

/* loaded from: classes9.dex */
public class o4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FindMoreFriendsUI.AnonymousClass17 f196272d;

    public o4(FindMoreFriendsUI.AnonymousClass17 anonymousClass17) {
        this.f196272d = anonymousClass17;
    }

    @Override // java.lang.Runnable
    public void run() {
        FindMoreFriendsUI.AnonymousClass17 anonymousClass17 = this.f196272d;
        if (FindMoreFriendsUI.this.isAdded()) {
            FindMoreFriendsUI findMoreFriendsUI = FindMoreFriendsUI.this;
            List list = FindMoreFriendsUI.K1;
            findMoreFriendsUI.f0();
        }
    }
}
