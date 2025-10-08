package com.tencent.mm.chatroom.ui;

/* loaded from: classes.dex */
public class c8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d8 f61170d;

    public c8(d8 d8Var) {
        this.f61170d = d8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        d8 d8Var = this.f61170d;
        RoomUpgradeUI roomUpgradeUI = d8Var.f61203b;
        String str = d8Var.f61202a;
        int i16 = RoomUpgradeUI.f60952y;
        roomUpgradeUI.M6(str);
    }
}
