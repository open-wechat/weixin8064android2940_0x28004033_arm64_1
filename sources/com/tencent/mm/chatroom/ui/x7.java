package com.tencent.mm.chatroom.ui;

/* loaded from: classes.dex */
public class x7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y7 f61619d;

    public x7(y7 y7Var) {
        this.f61619d = y7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        y7 y7Var = this.f61619d;
        RoomUpgradeResultUI roomUpgradeResultUI = y7Var.f61638b;
        String str = y7Var.f61637a;
        int i16 = RoomUpgradeResultUI.f60943p;
        roomUpgradeResultUI.L6(str);
    }
}
