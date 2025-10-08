package com.tencent.mm.ui;

import android.os.Looper;
import android.os.Message;

/* loaded from: classes9.dex */
public class q4 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FindMoreFriendsUI f196377a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(FindMoreFriendsUI findMoreFriendsUI, Looper looper) {
        super(looper);
        this.f196377a = findMoreFriendsUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message.what != 1) {
            return;
        }
        FindMoreFriendsUI findMoreFriendsUI = this.f196377a;
        if (findMoreFriendsUI.f185066w != null) {
            findMoreFriendsUI.f1(true);
        }
    }
}
