package com.tencent.mm.chatroom.ui;

import wq4.xg5;

/* loaded from: classes4.dex */
public class q3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ManageChatroomUI f61470a;

    public q3(ManageChatroomUI manageChatroomUI) {
        this.f61470a = manageChatroomUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        xg5 xg5Var = (xg5) obj;
        if (xg5Var == null || com.tencent.mm.sdk.platformtools.x8.L0(xg5Var.f414321e)) {
            return null;
        }
        ManageChatroomUI manageChatroomUI = this.f61470a;
        manageChatroomUI.f60857n = xg5Var;
        ManageChatroomUI.M6(manageChatroomUI);
        return null;
    }
}
